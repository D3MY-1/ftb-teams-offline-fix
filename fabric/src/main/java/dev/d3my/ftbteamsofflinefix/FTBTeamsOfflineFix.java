package dev.d3my.ftbteamsofflinefix;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class FTBTeamsOfflineFix implements ModInitializer {
    public static final String MOD_ID = "ftbteamsofflinefix";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info("FTB Teams Offline Fix loaded for Fabric!");
    }
}
