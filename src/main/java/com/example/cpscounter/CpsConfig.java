package com.example.cpscounter;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/**
 * User-editable config at .minecraft/config/cpscounter.json
 * Controls HUD anchor, offsets, scale, transparency, backdrop and the
 * user-defined click types (which physical button, required modifiers,
 * whether it counts as left or right CPS and whether it is visible).
 */
public final class CpsConfig {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path PATH =
            FabricLoader.getInstance().getConfigDir().resolve("cpscounter.json");

    private static CpsConfig instance;

    public boolean enabled = true;
    public boolean background = true;
    /** 0 = LEFT, 1 = CENTER, 2 = RIGHT */
    public AnchorX anchorX = AnchorX.LEFT;
    /** 0 = TOP, 1 = CENTER, 2 = BOTTOM */
    public AnchorY anchorY = AnchorY.TOP;
    public int offsetX = 4;
    public int offsetY = 4;
    /** Text scale, 1 = normal GUI font size. */
    public int hudScale = 1;
    /** 16 (almost invisible) .. 255 (fully opaque) */
    public int transparency = 255;
    /**
     * User-defined click types. button: 0 left, 1 right, 2 middle, 3+ side buttons.
     * requiredModifiers: bitmask of GLFW_MOD_SHIFT=1, CTRL=2, ALT=4, SUPER=8 (0 = any).
     */
    public List<ClickType> clickTypes = defaultClickTypes();

    public enum AnchorX { LEFT, CENTER, RIGHT }

    public enum AnchorY { TOP, CENTER, BOTTOM }

    public static final class ClickType {
        public String label = "LMB";
        public int button = 0;
        public int requiredModifiers = 0;
        public boolean countsAsLeft = true;
        public boolean countsAsRight = false;
        public boolean visible = true;
    }

    private static List<ClickType> defaultClickTypes() {
        List<ClickType> list = new ArrayList<>();
        ClickType left = new ClickType();
        left.label = "LMB";
        left.button = 0;
        left.countsAsLeft = true;
        left.countsAsRight = false;
        list.add(left);

        ClickType right = new ClickType();
        right.label = "RMB";
        right.button = 1;
        right.countsAsLeft = false;
        right.countsAsRight = true;
        list.add(right);
        return list;
    }

    public static CpsConfig get() {
        if (instance == null) {
            instance = load();
        }
        return instance;
    }

    public static void reload() {
        instance = load();
    }

    public static void save() {
        try {
            Files.createDirectories(PATH.getParent());
            try (Writer writer = Files.newBufferedWriter(PATH)) {
                GSON.toJson(get(), writer);
            }
        } catch (IOException e) {
            CpsMod.LOGGER.warn("Could not save cpscounter config", e);
        }
    }

    private static CpsConfig load() {
        if (Files.exists(PATH)) {
            try (Reader reader = Files.newBufferedReader(PATH)) {
                CpsConfig loaded = GSON.fromJson(reader, CpsConfig.class);
                if (loaded != null && loaded.clickTypes != null && !loaded.clickTypes.isEmpty()) {
                    return loaded;
                }
            } catch (Exception e) {
                CpsMod.LOGGER.warn("Could not read cpscounter config, using defaults", e);
            }
        }
        CpsConfig config = new CpsConfig();
        try {
            Files.createDirectories(PATH.getParent());
            try (Writer writer = Files.newBufferedWriter(PATH)) {
                GSON.toJson(config, writer);
            }
        } catch (IOException e) {
            CpsMod.LOGGER.warn("Could not write default cpscounter config", e);
        }
        return config;
    }
}
