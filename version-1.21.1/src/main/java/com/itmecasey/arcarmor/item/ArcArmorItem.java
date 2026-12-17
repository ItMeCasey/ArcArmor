package com.itmecasey.arcarmor.item;

import com.itmecasey.arcarmor.ArmorNames;
import com.itmecasey.arcarmor.ArmorPiece;
import com.itmecasey.arcarmor.ArmorRules;
import com.itmecasey.arcarmor.ArmorTier;
import com.itmecasey.arcarmor.ModContent;
import com.itmecasey.arcdriller.item.ArcDrillItem;
import com.itmecasey.arcdriller.item.ArcTool;
import com.itmecasey.barelycore.api.client.tooltip.TooltipLines;
import java.util.List;
import java.util.Map;
import net.minecraft.core.HolderLookup;
import java.util.EnumMap;
import net.minecraft.core.Holder;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.ItemAttributeModifiers;

/**
 * One piece of powered armor. It has no durability: its FE and chips live in Arc Driller's components, so the Assembly Table
 * fits it and the Charging Station fills it like any other Arc tool.
 */
public class ArcArmorItem extends ArmorItem implements ArcTool {
    private final ArmorTier tier;
    private final ArmorPiece piece;

    public ArcArmorItem(Properties properties, ArmorTier tier, ArmorPiece piece) {
        super(material(tier), type(piece), properties);
        this.tier = tier;
        this.piece = piece;
    }

    public static Properties properties(Properties properties, ArmorTier tier, ArmorPiece piece) {
        return properties.stacksTo(1).attributes(attributes(tier, piece, true));
    }

    /**
     * The material has no layers, so vanilla draws nothing itself (the mod's own layer does), and being an ArmorItem keeps a
     * helmet from being drawn as an item on the head. The armor values come from {@link #attributes}.
     */
    private static Holder<ArmorMaterial> material(ArmorTier tier) {
        Map<Type, Integer> defense = new EnumMap<>(Type.class);
        for (Type type : Type.values()) {
            defense.put(type, 0);
        }
        return Holder.direct(new ArmorMaterial(defense, 0,
                Holder.direct(com.itmecasey.arcarmor.ModSounds.get("equip_" + tier.key())), () -> Ingredient.EMPTY, List.of(), 0.0F, 0.0F));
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
        return switch (piece) {
            case HELMET -> EquipmentSlot.HEAD;
            case CHESTPLATE -> EquipmentSlot.CHEST;
            case LEGGINGS -> EquipmentSlot.LEGS;
            case BOOTS -> EquipmentSlot.FEET;
        };
    }

    /** What the piece gives while it has power, or the weak plain armor it is without. */
    public static ItemAttributeModifiers attributes(ArmorTier tier, ArmorPiece piece, boolean powered) {
        EquipmentSlotGroup group = EquipmentSlotGroup.bySlot(slot(piece));
        var id = ModContent.id("armor." + piece.name().toLowerCase(java.util.Locale.ROOT));
        var builder = ItemAttributeModifiers.builder();
        builder.add(Attributes.ARMOR, new AttributeModifier(id, ArmorRules.armor(tier, piece, powered), AttributeModifier.Operation.ADD_VALUE), group);
        double toughness = powered ? ArmorRules.toughness(tier) : 0;
        if (toughness > 0) {
            builder.add(Attributes.ARMOR_TOUGHNESS, new AttributeModifier(id, toughness, AttributeModifier.Operation.ADD_VALUE), group);
        }
        return builder.build();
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
        return stack.getOrDefault(com.itmecasey.arcdriller.ModContent.AUGMENTS, Map.of());
    }

    @Override
    public void applyAugments(ItemStack stack, Map<String, Integer> augments, HolderLookup.Provider registries) {
        if (augments.isEmpty()) {
            stack.remove(com.itmecasey.arcdriller.ModContent.AUGMENTS);
        } else {
            stack.set(com.itmecasey.arcdriller.ModContent.AUGMENTS, Map.copyOf(augments));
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
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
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
