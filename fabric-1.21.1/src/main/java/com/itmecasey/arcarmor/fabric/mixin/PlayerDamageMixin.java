package com.itmecasey.arcarmor.fabric.mixin;

import com.itmecasey.arcarmor.ArmorSystem;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

/** The shield takes its share before armor does. Fabric has no event that changes damage. */
@Mixin(Player.class)
public class PlayerDamageMixin {
    @ModifyVariable(method = "actuallyHurt", at = @At("HEAD"), argsOnly = true)
    private float arcarmor$shield(float amount, DamageSource source) {
        // this method is also entered for damage the player is immune to, which must not cost FE
        return (Object) this instanceof ServerPlayer player && !player.isInvulnerableTo(source)
                ? ArmorSystem.damage(player, source, amount) : amount;
    }
}
