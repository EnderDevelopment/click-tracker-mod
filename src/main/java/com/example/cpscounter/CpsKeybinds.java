package com.example.cpscounter;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.KeyMapping.Category;
import net.minecraft.resources.Identifier;

/**
 * Registers a toggle key (default unbound) for the HUD and a reload key.
 */
public final class CpsKeybinds {
    public static KeyMapping toggleHud;
    public static KeyMapping reloadConfig;

    private CpsKeybinds() {
    }

    public static void init() {
        Category category = new Category(
                Identifier.fromNamespaceAndPath(CpsMod.MOD_ID, "cpscounter"));
        toggleHud = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.cpscounter.toggle_hud",
                InputConstants.Type.KEYBOARD,
                -1,
                category));
        reloadConfig = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.cpscounter.reload_config",
                InputConstants.Type.KEYBOARD,
                -1,
                category));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (toggleHud.consumeClick()) {
                CpsConfig config = CpsConfig.get();
                config.enabled = !config.enabled;
                CpsConfig.save();
            }
            while (reloadConfig.consumeClick()) {
                CpsConfig.reload();
            }
        });
    }
}
