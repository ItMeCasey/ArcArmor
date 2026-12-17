package com.itmecasey.arcarmor.item;

import com.itmecasey.arcarmor.ArmorNames;
import com.itmecasey.arcarmor.ArmorPiece;
import com.itmecasey.arcarmor.ArmorRules;
import com.itmecasey.arcarmor.ArmorTier;
import com.itmecasey.arcarmor.ModSounds;
import com.itmecasey.arcdriller.item.ArcDrillItem;
import com.itmecasey.arcdriller.item.ArcTool;
import com.itmecasey.barelycore.api.client.tooltip.TooltipLines;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import net.minecraft.core.HolderLookup;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

/**
 * One piece of powered armor. It has no durability: its FE and chips live in Arc Driller's stack data, so the Assembly Table
 * fits it and the Charging Station fills it like any other Arc tool. The default attributes are the powered ones; a piece
 * without power carries its weak ones in its NBT, see {@link #refreshAttributes}.
 */
public class ArcArmorItem extends ArmorItem implements ArcTool {
    private static final String MODIFIERS = "AttributeModifiers";

    private final ArmorTier tier;
    private final ArmorPiece piece;

    public ArcArmorItem(Properties properties, ArmorTier tier, ArmorPiece piece) {
        super(new Material(tier), type(piece), properties);
        this.tier = tier;
        this.piece = piece;
    }

    private static Type type(ArmorPiece piece) {
        return switch (piece) {
            case HELMET -> Type.HELMET;
            case CHESTPLATE -> Type.CHESTPLATE;
            case LEGGINGS -> Type.LEGGINGS;
            case BOOTS -> Type.BOOTS;
        };
    }

    public static EquipmentSlot slot(ArmorPiece piece) {
        return type(piece).getSlot();
    }

    /** The powered defense of a tier; no durability, no enchanting, and the tier's own equip sound. */
    private record Material(ArmorTier tier) implements ArmorMaterial {
        @Override
        public int getDurabilityForType(Type type) {
            return 0;
        }

        @Override
        public int getDefenseForType(Type type) {
            for (ArmorPiece piece : ArmorPiece.values()) {
                if (type(piece) == type) {
                    return (int) ArmorRules.armor(tier, piece, true);
                }
            }
            return 0;
        }

        @Override
        public int getEnchantmentValue() {
            return 0;
        }

        @Override
        public SoundEvent getEquipSound() {
            return ModSounds.get("equip_" + tier.key());
        }

        @Override
        public Ingredient getRepairIngredient() {
            return Ingredient.EMPTY;
        }

        @Override
        public String getName() {
            // vanilla builds the path of its own armor texture from this
            return "arcarmor:" + tier.key();
        }

        @Override
        public float getToughness() {
            return (float) ArmorRules.toughness(tier);
        }

        @Override
        public float getKnockbackResistance() {
            return 0;
        }
    }

    /** A piece without power is weak plain armor: the modifiers in the NBT replace the default ones until it has FE again. */
    public void refreshAttributes(ItemStack stack) {
        boolean weak = stack.getTag() != null && stack.getTag().contains(MODIFIERS);
        boolean powered = ArcDrillItem.energy(stack) > 0;
        if (powered && weak) {
            stack.removeTagKey(MODIFIERS);
        } else if (!powered && !weak) {
            String name = "arcarmor:armor." + piece.name().toLowerCase(Locale.ROOT);
            stack.addAttributeModifier(Attributes.ARMOR, new AttributeModifier(UUID.nameUUIDFromBytes(name.getBytes(StandardCharsets.UTF_8)),
                    name, ArmorRules.armor(tier, piece, false), AttributeModifier.Operation.ADDITION), slot(piece));
        }
    }

    public ArmorTier tier() {
        return tier;
    }

    public ArmorPiece piece() {
        return piece;
    }

    /** The level an augment works at: what is fitted, up to what this tier allows. */
    public int level(ItemStack stack, String augment) {
        if (!augmentSlots().contains(augment)) {
            return 0;
        }
        return Math.min(fittedAugments(stack).getOrDefault(augment, 0), tier.maxChipLevel);
    }

    @Override
    public List<String> augmentSlots() {
        return ArmorNames.slots(tier, piece);
    }

    @Override
    public Map<String, Integer> fittedAugments(ItemStack stack) {
        return com.itmecasey.arcdriller.ModContent.AUGMENTS.getOrDefault(stack, Map.of());
    }

    @Override
    public void applyAugments(ItemStack stack, Map<String, Integer> augments, HolderLookup.Provider registries) {
        if (augments.isEmpty()) {
            com.itmecasey.arcdriller.ModContent.AUGMENTS.remove(stack);
        } else {
            com.itmecasey.arcdriller.ModContent.AUGMENTS.set(stack, Map.copyOf(augments));
        }
    }

    @Override
    public int toolCapacity(ItemStack stack) {
        return ArmorRules.capacity(tier, level(stack, "capacity"));
    }

    @Override
    public float dockScale() {
        return 0.6F;
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltip, TooltipFlag flag) {
        TooltipLines.build(lines -> lines.value(Component.translatable("tooltip.arcarmor.stored"),
                Component.translatable("tooltip.arcarmor.energy", ArcDrillItem.energy(stack), toolCapacity(stack)))).forEach(tooltip::add);
    }

    @Override
    public boolean isBarVisible(ItemStack stack) {
        return true;
    }

    @Override
    public int getBarWidth(ItemStack stack) {
        return Math.min(13, Math.round(13.0F * ArcDrillItem.energy(stack) / toolCapacity(stack)));
    }

    @Override
    public int getBarColor(ItemStack stack) {
        return Mth.hsvToRgb(0.52F, 0.85F, 1.0F);
    }
}
