package com.itmecasey.arcarmor;

import com.itmecasey.arcarmor.item.ArcArmorItem;
import com.itmecasey.arcdriller.item.UpgradeChipItem;
import com.mojang.serialization.Codec;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;

/** Every item the mod adds. The chips are Arc Driller's {@link UpgradeChipItem}. */
public final class ModContent {
    public static final String MODID = "arcarmor";

    /** What the player chose on the settings screen, kept on each worn piece: setting name to value. */
    public static final DataComponentType<Map<String, Integer>> SETTINGS = DataComponentType.<Map<String, Integer>>builder()
            .persistent(Codec.unboundedMap(Codec.STRING, Codec.INT))
            .networkSynchronized(ByteBufCodecs.map(HashMap::new, ByteBufCodecs.STRING_UTF8, ByteBufCodecs.VAR_INT)).build();

    private static final Map<String, Item> ITEMS = new LinkedHashMap<>();

    static {
        for (ArmorTier tier : ArmorTier.values()) {
            for (ArmorPiece piece : ArmorPiece.values()) {
                String name = ArmorNames.item(tier, piece);
                ITEMS.put(name, new ArcArmorItem(ArcArmorItem.properties(props(name), tier, piece), tier, piece));
            }
        }
        // a stack of chips is one level a chip
        ArmorNames.OWN_CHIPS.forEach((augment, levels) -> {
            String name = augment + "_upgrade";
            ITEMS.put(name, new UpgradeChipItem(props(name).stacksTo(levels), augment));
        });
        for (String name : ArmorNames.PARTS) {
            ITEMS.put(name, new Item(props(name)));
        }
    }

    private ModContent() {
    }

    private static Item.Properties props(String name) {
        return new Item.Properties().setId(ResourceKey.create(Registries.ITEM, id(name)));
    }

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MODID, path);
    }

    public static Map<String, Item> items() {
        return ITEMS;
    }

    public static Item item(String name) {
        return ITEMS.get(name);
    }
}
