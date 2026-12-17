package com.itmecasey.arcarmor.client;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.itmecasey.arcarmor.ArmorPiece;
import com.itmecasey.arcarmor.ArmorTier;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/** The generated armor geometry (scripts/make_assets.py), read once per tier from the mod's own resources. */
public final class ArmorModels {
    public static final List<String> BONES = List.of("head", "body", "arm_r", "arm_l", "leg_r", "leg_l");

    /** A cuboid on one bone. {@code kind}: 0 lit by the world, 1 arc glow (tinted), 2 lit in its own color. */
    public record Box(int bone, int kind, float[] box, int[] uv) {
    }

    public record Piece(List<Box> boxes, Map<String, List<Box>> chips) {
    }

    public record Tier(int size, Map<ArmorPiece, Piece> pieces) {
    }

    private static final Map<ArmorTier, Tier> LOADED = new EnumMap<>(ArmorTier.class);

    private ArmorModels() {
    }

    public static Tier get(ArmorTier tier) {
        return LOADED.computeIfAbsent(tier, ArmorModels::load);
    }

    private static Tier load(ArmorTier tier) {
        String path = "/assets/arcarmor/armor/" + tier.name().toLowerCase(Locale.ROOT) + ".json";
        try (InputStream in = ArmorModels.class.getResourceAsStream(path);
             Reader reader = new InputStreamReader(in, StandardCharsets.UTF_8)) {
            JsonObject root = JsonParser.parseReader(reader).getAsJsonObject();
            Map<ArmorPiece, Piece> pieces = new EnumMap<>(ArmorPiece.class);
            for (ArmorPiece piece : ArmorPiece.values()) {
                JsonObject json = root.getAsJsonObject("pieces").getAsJsonObject(piece.name().toLowerCase(Locale.ROOT));
                Map<String, List<Box>> chips = new HashMap<>();
                for (Map.Entry<String, JsonElement> chip : json.getAsJsonObject("chips").entrySet()) {
                    chips.put(chip.getKey(), boxes(chip.getValue().getAsJsonArray()));
                }
                pieces.put(piece, new Piece(boxes(json.getAsJsonArray("boxes")), chips));
            }
            return new Tier(root.get("size").getAsInt(), pieces);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    private static List<Box> boxes(JsonArray array) {
        List<Box> out = new ArrayList<>();
        for (JsonElement element : array) {
            JsonObject json = element.getAsJsonObject();
            float[] box = new float[6];
            int[] uv = new int[24];
            for (int i = 0; i < 6; i++) {
                box[i] = json.getAsJsonArray("box").get(i).getAsFloat();
            }
            for (int i = 0; i < 24; i++) {
                uv[i] = json.getAsJsonArray("uv").get(i).getAsInt();
            }
            out.add(new Box(BONES.indexOf(json.get("bone").getAsString()), json.get("kind").getAsInt(), box, uv));
        }
        return out;
    }
}
