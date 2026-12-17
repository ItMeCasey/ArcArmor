package com.itmecasey.arcarmor.forge;

import com.itmecasey.arcarmor.ArcArmor;
import com.itmecasey.arcarmor.ArmorSystem;
import com.itmecasey.arcarmor.ChipEffects;
import com.itmecasey.arcarmor.DevHook;
import com.itmecasey.arcarmor.LoaderHooks;
import com.itmecasey.arcarmor.item.ArcArmorItem;
import com.itmecasey.arcdriller.item.ArcDrillItem;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.api.distmarker.Dist;
// core-bypass: Core has no damage, death, fall or jump events; they are listened to on Forge's bus
import net.minecraftforge.common.MinecraftForge;
// core-bypass: held energy whose capacity follows the chips; BarelyCoreHeld only takes a fixed size
import net.minecraftforge.common.capabilities.Capability;
// core-bypass: held energy whose capacity follows the chips; BarelyCoreHeld only takes a fixed size
import net.minecraftforge.common.capabilities.ForgeCapabilities;
// core-bypass: held energy whose capacity follows the chips; BarelyCoreHeld only takes a fixed size
import net.minecraftforge.common.capabilities.ICapabilityProvider;
// core-bypass: held energy whose capacity follows the chips; BarelyCoreHeld only takes a fixed size
import net.minecraftforge.common.util.LazyOptional;
// core-bypass: held energy whose capacity follows the chips; BarelyCoreHeld only takes a fixed size
import net.minecraftforge.energy.IEnergyStorage;
// core-bypass: held energy whose capacity follows the chips; BarelyCoreHeld only takes a fixed size
import net.minecraftforge.event.AttachCapabilitiesEvent;
// core-bypass: Core has no death event
import net.minecraftforge.event.entity.living.LivingDeathEvent;
// core-bypass: Core has no jump event
import net.minecraftforge.event.entity.living.LivingEvent;
// core-bypass: Core has no fall event
import net.minecraftforge.event.entity.living.LivingFallEvent;
// core-bypass: Core has no damage event
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.loading.FMLEnvironment;
import net.minecraftforge.fml.loading.FMLPaths;

/** Forge entry point: what has no Barely Core counterpart, which is the living entity events and the armor's energy. */
@Mod(ArcArmor.MODID)
public final class ForgeArcArmor {
    public ForgeArcArmor() {
        LoaderHooks.armorFactory = ForgeArcArmorItem::new;
        ArcArmor.init(FMLPaths.GAMEDIR.get());
        var bus = MinecraftForge.EVENT_BUS;
        bus.addGenericListener(ItemStack.class, ForgeArcArmor::attach);
        bus.addListener(ForgeArcArmor::hurt);
        bus.addListener(ForgeArcArmor::death);
        bus.addListener(ForgeArcArmor::fall);
        bus.addListener((LivingEvent.LivingJumpEvent event) -> ChipEffects.jumped(event.getEntity()));
        if (FMLEnvironment.dist == Dist.CLIENT) {
            ForgeArmorClient.init();
        }
        DevHook.install(FMLEnvironment.dist == Dist.CLIENT);
    }

    private static void hurt(LivingHurtEvent event) {
        if (event.getEntity() instanceof ServerPlayer player) {
            float left = ArmorSystem.damage(player, event.getSource(), event.getAmount());
            if (left <= 0 && event.getAmount() > 0) {
                event.setCanceled(true);
            } else {
                event.setAmount(left);
            }
        }
    }

    private static void death(LivingDeathEvent event) {
        if (event.getEntity() instanceof ServerPlayer player && ArmorSystem.lastStand(player, event.getSource())) {
            event.setCanceled(true);
        }
    }

    private static void fall(LivingFallEvent event) {
        event.setDistance(ChipEffects.fallDistance(event.getEntity(), event.getDistance()));
        event.setDamageMultiplier(ChipEffects.fallMultiplier(event.getEntity(), event.getDamageMultiplier()));
    }

    private static void attach(AttachCapabilitiesEvent<ItemStack> event) {
        ItemStack stack = event.getObject();
        if (stack.getItem() instanceof ArcArmorItem armor) {
            // core-bypass: held energy whose capacity follows the chips; BarelyCoreHeld only takes a fixed size
            LazyOptional<IEnergyStorage> value = LazyOptional.of(() -> energy(stack, armor));
            event.addCapability(new ResourceLocation(ArcArmor.MODID, "energy"), new ICapabilityProvider() {
                @Override
                // core-bypass: held energy whose capacity follows the chips; BarelyCoreHeld only takes a fixed size
                public <T> LazyOptional<T> getCapability(Capability<T> capability, Direction side) {
                    return ForgeCapabilities.ENERGY.orEmpty(capability, value);
                }
            });
        }
    }

    // core-bypass: held energy whose capacity follows the chips; BarelyCoreHeld only takes a fixed size
    private static IEnergyStorage energy(ItemStack stack, ArcArmorItem armor) {
        // core-bypass: held energy whose capacity follows the chips; BarelyCoreHeld only takes a fixed size
        return new IEnergyStorage() {
            @Override
            public int receiveEnergy(int amount, boolean simulate) {
                int stored = ArcDrillItem.energy(stack);
                int taken = Math.max(0, Math.min(amount, Math.min(100_000, getMaxEnergyStored() - stored)));
                if (taken > 0 && !simulate) {
                    ArcDrillItem.setEnergy(stack, stored + taken);
                }
                return taken;
            }

            @Override
            public int extractEnergy(int amount, boolean simulate) {
                return 0;
            }

            @Override
            public int getEnergyStored() {
                return ArcDrillItem.energy(stack);
            }

            @Override
            public int getMaxEnergyStored() {
                return armor.toolCapacity(stack);
            }

            @Override
            public boolean canExtract() {
                return false;
            }

            @Override
            public boolean canReceive() {
                return true;
            }
        };
    }
}
