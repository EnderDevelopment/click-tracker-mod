package com.example.cpscounter;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.DeltaTracker;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElement;

/**
 * Renders the CPS HUD. Placement, size, transparency and which click types
 * to show all come from {@link CpsConfig}.
 */
public final class CpsHud implements HudElement {
    public static final CpsHud INSTANCE = new CpsHud();

    private static final int PADDING = 2;

    private CpsHud() {
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics, DeltaTracker deltaTracker) {
        CpsConfig config = CpsConfig.get();
        if (!config.enabled || !CpsClickTracker.shouldRender()) {
            return;
        }
        Minecraft minecraft = Minecraft.getInstance();
        Font font = minecraft.font;
        if (font == null) {
            return;
        }

        String text = CpsClickTracker.hudText();
        if (text.isEmpty()) {
            return;
        }

        int scale = Math.max(1, config.hudScale);
        int alpha = Math.max(16, config.transparency);
        int textColor = (alpha << 24) | 0xFFFFFF;
        int backColor = (Math.max(8, alpha / 2) << 24); // black backdrop

        int textWidth = font.width(text) * scale;
        int lineHeight = font.lineHeight * scale;

        int x = anchorX(config, textWidth, graphics.guiWidth());
        int y = anchorY(config, lineHeight, graphics.guiHeight());

        if (config.background) {
            graphics.fill(x - PADDING * scale, y - PADDING * scale,
                    x + textWidth + PADDING * scale, y + lineHeight + PADDING * scale, backColor);
        }
        drawScaledText(graphics, font, text, x, y, scale, textColor);
    }

    private void drawScaledText(GuiGraphicsExtractor graphics, Font font, String text,
                                int x, int y, int scale, int color) {
        if (scale == 1) {
            graphics.text(font, text, x, y, color);
            return;
        }
        // Draw per line so a bigger scale stays legible: use the pose matrix scale.
        var pose = graphics.pose();
        pose.pushMatrix();
        pose.scale(scale, scale);
        graphics.text(font, text, x / scale, y / scale, color);
        pose.popMatrix();
    }

    private int anchorX(CpsConfig config, int width, int guiWidth) {
        return switch (config.anchorX) {
            case CENTER -> (guiWidth - width) / 2 + config.offsetX;
            case RIGHT -> guiWidth - width + config.offsetX;
            case LEFT -> config.offsetX;
        };
    }

    private int anchorY(CpsConfig config, int height, int guiHeight) {
        return switch (config.anchorY) {
            case CENTER -> (guiHeight - height) / 2 + config.offsetY;
            case BOTTOM -> guiHeight - height + config.offsetY;
            case TOP -> config.offsetY;
        };
    }
}
