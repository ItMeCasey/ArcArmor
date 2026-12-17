package com.itmecasey.arcarmor.fabric.mixin;

import com.itmecasey.arcarmor.client.ArmorEffects;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** A hit can land between ticks, so the flinch is cleared as the health change arrives. */
@Mixin(LocalPlayer.class)
public class SteadyMixin {
    @Inject(method = "hurtTo", at = @At("TAIL"))
    private void arcarmor$steady(float health, CallbackInfo info) {
        ArmorEffects.steady(Minecraft.getInstance());
    }
}
