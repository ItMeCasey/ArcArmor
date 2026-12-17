package com.itmecasey.arcarmor.forge;

import com.itmecasey.arcarmor.ArmorPiece;
import com.itmecasey.arcarmor.ArmorTier;
import com.itmecasey.arcarmor.ChipEffects;
import com.itmecasey.arcarmor.item.ArcArmorItem;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;

/** An armor piece on Forge: its chips answer as enchantment levels, and vanilla's own armor layer draws nothing for it. */
public final class ForgeArcArmorItem extends ArcArmorItem {
    public ForgeArcArmorItem(Properties properties, ArmorTier tier, ArmorPiece piece) {
        super(properties, tier, piece);
    }

    @Override
    public int getEnchantmentLevel(ItemStack stack, Enchantment enchantment) {
        return Math.max(super.getEnchantmentLevel(stack, enchantment), ChipEffects.enchantment(stack, enchantment));
    }

    /** The armor is drawn by ArmorLayer. */
    @Override
    public String getArmorTexture(ItemStack stack, Entity entity, EquipmentSlot slot, String type) {
        return "arcarmor:textures/armor/none.png";
    }
}
