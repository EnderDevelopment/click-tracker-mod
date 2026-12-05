package com.example.cpscounter;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public final class CpsMod {
    public static final String MOD_ID = "cpscounter";
    public static final Logger LOGGER = LogManager.getLogger("cpscounter");

    public static void onInitialize() {
        LOGGER.info("CPS Counter loaded (client-side HUD)");
    }
}
