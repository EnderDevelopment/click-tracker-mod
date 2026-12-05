package com.example.cpscounter;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.resources.Identifier;

public final class CpsClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        CpsKeybinds.init();
        CpsClickTracker.init();
        HudElementRegistry.addLast(
                Identifier.fromNamespaceAndPath(CpsMod.MOD_ID, "cps_hud"),
                CpsHud.INSTANCE);
        CpsMod.LOGGER.info("CPS Counter client initialized");
    }
}
