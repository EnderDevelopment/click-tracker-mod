package com.example.cpscounter;

import net.minecraft.client.input.MouseButtonEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Captures every mouse button press (release = 0, press = 1 in GLFW action)
 * before the game handles it, so the HUD counts clicks in any screen as well
 * as in-game.
 */
@Mixin(targets = "net.minecraft.client.MouseHandler")
public class MouseHandlerMixin {
    @Inject(method = "onButton(JLnet/minecraft/client/input/MouseButtonInfo;I)V",
            at = @At("HEAD"))
    private void cpscounter$onButton(long window, MouseButtonEvent event, int action, CallbackInfo ci) {
        if (action != 1) {
            return;
        }
        CpsClickTracker.recordClick(event.button(), event.modifiers());
    }
}
