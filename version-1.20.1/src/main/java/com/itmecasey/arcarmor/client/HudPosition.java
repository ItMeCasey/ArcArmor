package com.itmecasey.arcarmor.client;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;
import net.minecraft.client.Minecraft;
import org.slf4j.LoggerFactory;

/**
 * Where the player put the two parts of the HUD. A position is kept as a fraction of the room the part has to move in, so it
 * stays in place when the window or the GUI scale changes.
 */
public final class HudPosition {
    public enum Part {
        PIECES, SHIELD
    }

    private static final double[][] CHOSEN = new double[Part.values().length][];
    private static final boolean[] TURNED = new boolean[Part.values().length];
    private static boolean loaded;

    /** The pieces stack downward and the shield bar lies flat until they are turned. */
    public static boolean horizontal(Part part) {
        load();
        return (part == Part.SHIELD) != TURNED[part.ordinal()];
    }

    public static void turn(Part part) {
        load();
        TURNED[part.ordinal()] = !TURNED[part.ordinal()];
        save();
    }

    private HudPosition() {
    }

    public static int width(Part part, int pieces) {
        if (part == Part.SHIELD) {
            return horizontal(part) ? 81 : 5;
        }
        return horizontal(part) ? Math.max(1, pieces) * 19 - 2 : 23;
    }

    public static int height(Part part, int pieces) {
        if (part == Part.SHIELD) {
            return horizontal(part) ? 5 : 81;
        }
        return horizontal(part) ? 22 : Math.max(1, pieces) * 19 - 2;
    }

    /** The top left corner of a part on a screen of this size. */
    public static int[] at(Part part, int screenWidth, int screenHeight, int pieces) {
        load();
        double[] chosen = CHOSEN[part.ordinal()];
        if (chosen == null) {
            return part == Part.PIECES ? new int[] {3, screenHeight / 2 - 38} : new int[] {screenWidth / 2 - 91, screenHeight - 59};
        }
        return new int[] {(int) Math.round(chosen[0] * Math.max(0, screenWidth - width(part, pieces))),
                (int) Math.round(chosen[1] * Math.max(0, screenHeight - height(part, pieces)))};
    }

    public static void move(Part part, int x, int y, int screenWidth, int screenHeight, int pieces) {
        load();
        int roomX = Math.max(1, screenWidth - width(part, pieces));
        int roomY = Math.max(1, screenHeight - height(part, pieces));
        CHOSEN[part.ordinal()] = new double[] {com.itmecasey.arcarmor.Java17.clamp(x / (double) roomX, 0, 1), com.itmecasey.arcarmor.Java17.clamp(y / (double) roomY, 0, 1)};
    }

    public static void reset() {
        for (int i = 0; i < CHOSEN.length; i++) {
            CHOSEN[i] = null;
            TURNED[i] = false;
        }
        save();
    }

    private static Path file() {
        return Minecraft.getInstance().gameDirectory.toPath().resolve("config").resolve("arcarmor-hud.properties");
    }

    private static void load() {
        if (loaded) {
            return;
        }
        loaded = true;
        Path file = file();
        if (!Files.exists(file)) {
            return;
        }
        Properties saved = new Properties();
        try (Reader in = Files.newBufferedReader(file, StandardCharsets.UTF_8)) {
            saved.load(in);
            for (Part part : Part.values()) {
                TURNED[part.ordinal()] = Boolean.parseBoolean(saved.getProperty(part.name() + ".turned"));
                String value = saved.getProperty(part.name());
                if (value != null) {
                    String[] xy = value.split(",");
                    CHOSEN[part.ordinal()] = new double[] {Double.parseDouble(xy[0]), Double.parseDouble(xy[1])};
                }
            }
        } catch (IOException | RuntimeException e) {
            LoggerFactory.getLogger("ArcArmor").warn("Could not read the HUD position", e);
        }
    }

    public static void save() {
        Properties out = new Properties();
        for (Part part : Part.values()) {
            if (TURNED[part.ordinal()]) {
                out.setProperty(part.name() + ".turned", "true");
            }
            double[] chosen = CHOSEN[part.ordinal()];
            if (chosen != null) {
                out.setProperty(part.name(), chosen[0] + "," + chosen[1]);
            }
        }
        try {
            Files.createDirectories(file().getParent());
            try (Writer writer = Files.newBufferedWriter(file(), StandardCharsets.UTF_8)) {
                out.store(writer, null);
            }
        } catch (IOException e) {
            LoggerFactory.getLogger("ArcArmor").warn("Could not save the HUD position", e);
        }
    }
}
