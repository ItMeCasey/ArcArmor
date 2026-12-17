package com.itmecasey.arcarmor.fabric.mixin;

import com.itmecasey.arcarmor.client.ArmorEffects;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GameRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** A hit can land between ticks, so the flinch is cleared right before the camera would tilt for it. */
@Mixin(GameRenderer.class)
public class SteadyMixin {
    @Inject(method = "bobHurt", at = @At("HEAD"))
    private void arcarmor$steady(PoseStack poseStack, float partialTick, CallbackInfo info) {
        ArmorEffects.steady(Minecraft.getInstance());
    }
}
