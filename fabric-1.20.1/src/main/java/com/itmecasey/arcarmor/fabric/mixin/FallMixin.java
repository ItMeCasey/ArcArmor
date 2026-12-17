package com.itmecasey.arcarmor.fabric.mixin;

import com.itmecasey.arcarmor.ChipEffects;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

/** Feather Falling and the Jump chip's safe fall distance; this version has no attribute for either. */
@Mixin(LivingEntity.class)
public class FallMixin {
    @ModifyVariable(method = "causeFallDamage", at = @At("HEAD"), argsOnly = true, ordinal = 0)
    private float arcarmor$distance(float distance) {
        return ChipEffects.fallDistance((LivingEntity) (Object) this, distance);
    }

    @ModifyVariable(method = "causeFallDamage", at = @At("HEAD"), argsOnly = true, ordinal = 1)
    private float arcarmor$multiplier(float multiplier) {
        return ChipEffects.fallMultiplier((LivingEntity) (Object) this, multiplier);
    }
}
