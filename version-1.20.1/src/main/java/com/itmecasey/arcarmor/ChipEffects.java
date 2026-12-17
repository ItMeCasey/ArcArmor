package com.itmecasey.arcarmor;

import com.itmecasey.arcarmor.item.ArcArmorItem;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.phys.Vec3;

/**
 * The chips this Minecraft version has no attribute for. Respiration, Aqua Affinity, Depth Strider, Swift Sneak and the
 * soul sand footing are the vanilla enchantments, reported for the worn piece; falls, jumps and step height are applied
 * directly. Each loader calls these from its hooks.
 */
public final class ChipEffects {
    private ChipEffects() {
    }

    /** The level of an enchantment that a powered piece's chips stand for. */
    public static int enchantment(ItemStack stack, Enchantment enchantment) {
        if (!(stack.getItem() instanceof ArcArmorItem armor)) {
            return 0;
        }
        String chip;
        if (enchantment == Enchantments.RESPIRATION) {
            chip = "respiration";
        } else if (enchantment == Enchantments.AQUA_AFFINITY) {
            chip = "aqua_affinity";
        } else if (enchantment == Enchantments.DEPTH_STRIDER) {
            chip = "depth_strider";
        } else if (enchantment == Enchantments.SWIFT_SNEAK) {
            chip = "swift_sneak";
        } else if (enchantment == Enchantments.SOUL_SPEED) {
            chip = "soul_speed";
        } else {
            return 0;
        }
        return Worn.powered(stack) ? armor.level(stack, chip) : 0;
    }

    /** How far a fall counts as: each Jump level is one more safe block. */
    public static float fallDistance(LivingEntity entity, float distance) {
        return entity instanceof Player ? distance - Worn.level(entity, ArmorPiece.BOOTS, "jump") : distance;
    }

    /** Feather Falling takes 15% off fall damage a level. */
    public static float fallMultiplier(LivingEntity entity, float multiplier) {
        if (!(entity instanceof Player)) {
            return multiplier;
        }
        return multiplier * Math.max(0.0F, 1.0F - 0.15F * Worn.level(entity, ArmorPiece.BOOTS, "feather_falling"));
    }

    /** Called right after a jump left the ground. */
    public static void jumped(LivingEntity entity) {
        if (entity instanceof Player) {
            int jump = Worn.level(entity, ArmorPiece.BOOTS, "jump");
            if (jump > 0) {
                Vec3 motion = entity.getDeltaMovement();
                entity.setDeltaMovement(motion.x, motion.y + 0.06 * jump, motion.z);
            }
        }
    }

    /** Step Assist. Run on both sides: the client moves the player and the server checks the move. */
    public static void step(Player player) {
        int level = Worn.on(player, "step_assist") && !player.isShiftKeyDown()
                ? Worn.level(player, ArmorPiece.LEGGINGS, "step_assist") : 0;
        float current = player.maxUpStep();
        if (level > 0) {
            float wanted = 0.6F + 0.5F * level;
            if (current != wanted) {
                player.setMaxUpStep(wanted);
            }
        } else if (current == 1.1F || current == 1.6F) {
            player.setMaxUpStep(0.6F);
        }
    }
}
