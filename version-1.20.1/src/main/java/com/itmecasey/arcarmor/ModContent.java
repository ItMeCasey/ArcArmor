package com.itmecasey.arcarmor;

import com.itmecasey.arcdriller.StackData;
import com.itmecasey.arcdriller.item.UpgradeChipItem;
import com.mojang.serialization.Codec;
import java.util.LinkedHashMap;
import java.util.Map;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;

/** Every item the mod adds. The chips are Arc Driller's {@link UpgradeChipItem}. */
public final class ModContent {
    public static final String MODID = "arcarmor";

    /** What the player chose on the settings screen, kept in the NBT of each worn piece: setting name to value. */
    public static final StackData<Map<String, Integer>> SETTINGS = new StackData<>("arcarmor_settings",
            Codec.unboundedMap(Codec.STRING, Codec.INT));

    private static final Map<String, Item> ITEMS = new LinkedHashMap<>();

    static {
        for (ArmorTier tier : ArmorTier.values()) {
            for (ArmorPiece piece : ArmorPiece.values()) {
                ITEMS.put(ArmorNames.item(tier, piece), LoaderHooks.armorFactory.create(new Item.Properties(), tier, piece));
            }
        }
        // a stack of chips is one level a chip
        ArmorNames.OWN_CHIPS.forEach((augment, levels) ->
                ITEMS.put(augment + "_upgrade", new UpgradeChipItem(new Item.Properties().stacksTo(levels), augment)));
        for (String name : ArmorNames.PARTS) {
            ITEMS.put(name, new Item(new Item.Properties()));
        }
    }

    private ModContent() {
    }

    public static ResourceLocation id(String path) {
        return new ResourceLocation(MODID, path);
    }

    public static Map<String, Item> items() {
        return ITEMS;
    }

    public static Item item(String name) {
        return ITEMS.get(name);
    }
}
