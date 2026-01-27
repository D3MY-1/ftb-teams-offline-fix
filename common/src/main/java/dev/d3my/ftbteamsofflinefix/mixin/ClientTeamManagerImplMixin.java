package dev.d3my.ftbteamsofflinefix.mixin;

import dev.ftb.mods.ftbteams.FTBTeams;
import dev.ftb.mods.ftbteams.api.client.KnownClientPlayer;
import dev.ftb.mods.ftbteams.data.ClientTeam;
import dev.ftb.mods.ftbteams.data.ClientTeamManagerImpl;
import net.minecraft.client.Minecraft;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Map;
import java.util.UUID;

@Mixin(value = ClientTeamManagerImpl.class, remap = false)
public class ClientTeamManagerImplMixin {

    @Shadow
    private Map<UUID, ClientTeam> teamMap;

    @Shadow
    private Map<UUID, KnownClientPlayer> knownPlayers;

    @Shadow
    private ClientTeam selfTeam;

    @Shadow
    private KnownClientPlayer selfKnownPlayer;

    /**
     * Inject into initSelfDetails to add offline mode support.
     * We cancel the original method and replace it with our patched version.
     */
    @Inject(method = "initSelfDetails", at = @At("HEAD"), cancellable = true)
    private void onInitSelfDetails(UUID selfTeamID, CallbackInfo ci) {
        selfTeam = teamMap.get(selfTeamID);
        UUID userId = Minecraft.getInstance().getUser().getGameProfile().getId();

        // Try UUID-based lookup first (online mode)
        if (userId != null) {
            selfKnownPlayer = knownPlayers.get(userId);
        } else {
            selfKnownPlayer = null;
        }

        // If UUID lookup failed or UUID was null, fall back to username lookup
        // This handles: 1) null UUID (offline account), 2) UUID mismatch (valid account on offline server)
        if (selfKnownPlayer == null) {
            String userName = Minecraft.getInstance().getUser().getGameProfile().getName();
            selfKnownPlayer = getKnownPlayerByName(userName);
            
            if (selfKnownPlayer == null) {
                FTBTeams.LOGGER.error(
                        "Local player '{}' (UUID: {}) was not found in the known players list [{}]! FTB Teams will not be able to function correctly!",
                        userName, userId, String.join(",", knownPlayers.keySet().stream().map(UUID::toString).toList()));
            } else {
                FTBTeams.LOGGER.info("Found player '{}' using username lookup (offline mode or UUID mismatch)", userName);
            }
        }

        // Cancel the original method execution since we've replaced it
        ci.cancel();
    }

    /**
     * Helper method to find a known player by username (for offline mode support).
     * This is used when UUID is null in offline mode.
     *
     * @param userName the username to search for
     * @return the KnownClientPlayer if found, null otherwise
     */
    @Nullable
    private KnownClientPlayer getKnownPlayerByName(String userName) {
        for (KnownClientPlayer player : knownPlayers.values()) {
            if (player.name().equals(userName)) {
                return player;
            }
        }
        return null;
    }
}
