package com.itmecasey.arcarmor.fabric.mixin;

import com.itmecasey.arcarmor.client.ArmorEffects;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** In flight the legs hang straight; the walk cycle is for the ground. */
@Mixin(LivingEntityRenderer.class)
public class FlightPoseMixin {
    @Inject(method = "extractRenderState(Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/client/renderer/entity/state/LivingEntityRenderState;F)V", at = @At("TAIL"))
    private void arcarmor$legs(LivingEntity entity, LivingEntityRenderState state, float partialTick, CallbackInfo info) {
        if (state instanceof AvatarRenderState && ArmorEffects.thrusting(entity.getId())) {
            state.walkAnimationSpeed = 0;
        }
    }
}
