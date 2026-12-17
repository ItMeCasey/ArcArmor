package com.itmecasey.arcarmor.fabric.mixin;

import com.itmecasey.arcarmor.ChipEffects;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** The chips that are enchantments on this version answer as their enchantment's level. */
@Mixin(EnchantmentHelper.class)
public class EnchantmentLevelMixin {
    @Inject(method = "getItemEnchantmentLevel", at = @At("RETURN"), cancellable = true)
    private static void arcarmor$chips(Enchantment enchantment, ItemStack stack, CallbackInfoReturnable<Integer> info) {
        int level = ChipEffects.enchantment(stack, enchantment);
        if (level > info.getReturnValueI()) {
            info.setReturnValue(level);
        }
    }
}
