package com.itmecasey.arcarmor;

import com.itmecasey.arcarmor.item.ArcArmorItem;
import com.itmecasey.arcdriller.item.ArcDrillItem;
import java.util.Map;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;

/** Reads and spends on the Arc Armor an entity is wearing. */
public final class Worn {
    public static final int DEFAULT_COLOR = 0x4FE3F0;

    private Worn() {
    }

    /** The stack of a piece, or empty if the slot holds something else. */
    public static ItemStack stack(LivingEntity entity, ArmorPiece piece) {
        ItemStack stack = entity.getItemBySlot(ArcArmorItem.slot(piece));
        return stack.getItem() instanceof ArcArmorItem armor && armor.piece() == piece ? stack : ItemStack.EMPTY;
    }

    public static boolean powered(ItemStack stack) {
        return !stack.isEmpty() && ArcDrillItem.energy(stack) > 0;
    }

    /** The level a chip works at on the worn piece; 0 without the piece or without power. */
    public static int level(LivingEntity entity, ArmorPiece piece, String augment) {
        ItemStack stack = stack(entity, piece);
        return powered(stack) ? ((ArcArmorItem) stack.getItem()).level(stack, augment) : 0;
    }

    public static boolean fullSet(LivingEntity entity) {
        for (ArmorPiece piece : ArmorPiece.values()) {
            if (stack(entity, piece).isEmpty()) {
                return false;
            }
        }
        return true;
    }

    /** A setting, read from the first worn piece that has it. */
    public static int setting(LivingEntity entity, String name, int fallback) {
        for (ArmorPiece piece : ArmorPiece.values()) {
            ItemStack stack = stack(entity, piece);
            if (!stack.isEmpty()) {
                Integer value = ModContent.SETTINGS.getOrDefault(stack, Map.<String, Integer>of()).get(name);
                if (value != null) {
                    return value;
                }
            }
        }
        return fallback;
    }

    public static boolean on(LivingEntity entity, String name) {
        return setting(entity, name, 1) != 0;
    }

    /** Takes FE from a piece and, on a full set, from the others too. False, and nothing taken, if there is not enough. */
    public static boolean spend(LivingEntity entity, ArmorPiece first, int cost) {
        boolean pooled = fullSet(entity);
        long available = 0;
        for (ArmorPiece piece : ArmorPiece.values()) {
            if (piece == first || pooled) {
                available += ArcDrillItem.energy(stack(entity, piece));
            }
        }
        if (available < cost) {
            return false;
        }
        int left = take(stack(entity, first), cost);
        for (ArmorPiece piece : ArmorPiece.values()) {
            if (left > 0 && pooled && piece != first) {
                left = take(stack(entity, piece), left);
            }
        }
        return true;
    }

    private static int take(ItemStack stack, int cost) {
        if (stack.isEmpty()) {
            return cost;
        }
        int taken = Math.min(cost, ArcDrillItem.energy(stack));
        ArcDrillItem.setEnergy(stack, ArcDrillItem.energy(stack) - taken);
        return cost - taken;
    }
}
