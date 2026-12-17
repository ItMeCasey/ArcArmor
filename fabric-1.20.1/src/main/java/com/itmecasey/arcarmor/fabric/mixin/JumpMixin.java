package com.itmecasey.arcarmor.fabric.mixin;

import com.itmecasey.arcarmor.ChipEffects;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** The Jump chip; this version has no jump strength attribute for players. */
@Mixin(LivingEntity.class)
public class JumpMixin {
    @Inject(method = "jumpFromGround", at = @At("TAIL"))
    private void arcarmor$jump(CallbackInfo info) {
        ChipEffects.jumped((LivingEntity) (Object) this);
    }
}
