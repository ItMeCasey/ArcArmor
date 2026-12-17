package com.itmecasey.arcarmor;

import com.itmecasey.arcarmor.item.ArcArmorItem;

/**
 * What a loader has to hand over before the items are built. It is its own class so that setting a hook does not build
 * {@link ModContent}.
 */
public final class LoaderHooks {
    /** Builds one armor piece; Forge puts its own subclass here, for the enchantment and armor texture hooks. */
    public interface ArmorFactory {
        ArcArmorItem create(net.minecraft.world.item.Item.Properties properties, ArmorTier tier, ArmorPiece piece);
    }

    public static ArmorFactory armorFactory = ArcArmorItem::new;

    private LoaderHooks() {
    }
}
