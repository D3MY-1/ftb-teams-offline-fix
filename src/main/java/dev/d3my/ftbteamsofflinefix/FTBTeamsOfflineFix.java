package dev.d3my.ftbteamsofflinefix;

import net.minecraftforge.fml.common.Mod;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@Mod("ftbteamsofflinefix")
public class FTBTeamsOfflineFix {
    public static final String MOD_ID = "ftbteamsofflinefix";
    public static final Logger LOGGER = LogManager.getLogger();

    public FTBTeamsOfflineFix() {
        LOGGER.info("FTB Teams Offline Fix loaded - enabling offline server support");
    }
}
