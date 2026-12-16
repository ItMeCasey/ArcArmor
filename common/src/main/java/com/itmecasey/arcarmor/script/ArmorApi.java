package com.itmecasey.arcarmor.script;

import com.itmecasey.arcarmor.ArmorNames;
import com.itmecasey.arcarmor.ArmorPiece;
import com.itmecasey.arcarmor.ArmorRules;
import com.itmecasey.arcarmor.ArmorTier;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.function.Consumer;

/**
 * What scripts see as {@code ArcArmor}: events and read-only values. Recipes are datapack JSON, so scripts add and remove
 * them with their own recipe events.
 */
public final class ArmorApi {
    /** Reads the running world; the game code installs it while a server runs. */
    public interface Reader {
        Map<String, Object> worn(String player);
    }

    private static volatile Reader reader;

    /** Which scripts this object was handed to; their listeners are dropped together on reload. */
    private final String owner;

    ArmorApi(String owner) {
        this.owner = owner;
    }

    public static void read(Reader r) {
        reader = r;
    }

    public void on(String event, Consumer<ScriptEvents.Event> listener) {
        ScriptEvents.on(owner, event, listener);
    }

    /** Drops the listeners these scripts registered. */
    public void clearListeners() {
        ScriptEvents.clear(owner);
    }

    /** The augments a piece takes, in slot order: {@code slots('storm', 'chestplate')}. */
    public List<String> slots(String tier, String piece) {
        return ArmorNames.slots(tier(tier), ArmorPiece.valueOf(piece.toUpperCase(Locale.ROOT)));
    }

    /** A tier's numbers: absorption (percent for a full set), energyPerHeart, capacity, maxChipLevel. */
    public Map<String, Object> tierStats(String name) {
        ArmorTier tier = tier(name);
        Map<String, Object> out = new LinkedHashMap<>();
        out.put("absorption", tier.setAbsorption());
        out.put("energyPerHeart", tier.energyPerHeart());
        out.put("capacity", tier.capacity());
        out.put("maxChipLevel", tier.maxChipLevel);
        return out;
    }

    /** FE a piece of a tier holds with a Capacity level. */
    public int capacity(String tier, int capacityLevel) {
        return ArmorRules.capacity(tier(tier), Math.min(capacityLevel, tier(tier).maxChipLevel));
    }

    /**
     * What a player wears: a map from piece name to item, energy, capacity and augments. Pieces that are not Arc Armor are
     * left out. Null when the player is not online.
     */
    public Map<String, Object> worn(String player) {
        Reader r = reader;
        return r == null ? null : r.worn(player);
    }

    private static ArmorTier tier(String name) {
        return ArmorTier.valueOf(name.toUpperCase(Locale.ROOT));
    }
}
