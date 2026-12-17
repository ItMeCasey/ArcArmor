package com.itmecasey.arcarmor.neoforge;

import com.itmecasey.arcarmor.ArcArmor;
import com.itmecasey.arcarmor.ArmorSystem;
import com.itmecasey.arcarmor.DevHook;
import com.itmecasey.arcarmor.ModContent;
import com.itmecasey.arcarmor.client.ArcArmorClient;
import com.itmecasey.arcarmor.item.ArcArmorItem;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.Item;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.loading.FMLEnvironment;
// core-bypass: held energy whose capacity follows the chips; BarelyCoreHeld only takes a fixed size
import net.neoforged.neoforge.capabilities.Capabilities;
// core-bypass: held energy whose capacity follows the chips; BarelyCoreHeld only takes a fixed size
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.neoforged.neoforge.common.NeoForge;
// core-bypass: Core has no damage event
import net.neoforged.neoforge.event.entity.living.LivingDeathEvent;
// core-bypass: Core has no damage event
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;
import com.itmecasey.arcdriller.item.ArcDrillItem;
import net.minecraft.world.item.ItemStack;
// core-bypass: held energy whose capacity follows the chips; BarelyCoreHeld only takes a fixed size
import net.neoforged.neoforge.energy.IEnergyStorage;

/** NeoForge entry point: what has no Barely Core counterpart, which is the damage and death events and the armor's energy. */
@Mod(ArcArmor.MODID)
public final class NeoForgeArcArmor {
    public NeoForgeArcArmor(IEventBus modBus) {
        ArcArmor.init(net.neoforged.fml.loading.FMLPaths.GAMEDIR.get());
        modBus.addListener(NeoForgeArcArmor::capabilities);
        // core-bypass: Core has no damage event
        NeoForge.EVENT_BUS.addListener((LivingIncomingDamageEvent event) -> {
            if (event.getEntity() instanceof ServerPlayer player) {
                float left = ArmorSystem.damage(player, event.getSource(), event.getAmount());
                if (left <= 0 && event.getAmount() > 0) {
                    event.setCanceled(true);
                } else {
                    event.setAmount(left);
                }
            }
        });
        // core-bypass: Core has no death event
        NeoForge.EVENT_BUS.addListener((LivingDeathEvent event) -> {
            if (event.getEntity() instanceof ServerPlayer player && ArmorSystem.lastStand(player, event.getSource())) {
                event.setCanceled(true);
            }
        });
        if (FMLEnvironment.dist == Dist.CLIENT) {
            ArcArmorClient.init();
        }
        DevHook.install(FMLEnvironment.dist == Dist.CLIENT);
    }

    // core-bypass: held energy whose capacity follows the chips; BarelyCoreHeld only takes a fixed size
    private static void capabilities(RegisterCapabilitiesEvent event) {
        for (Item item : ModContent.items().values()) {
            if (item instanceof ArcArmorItem armor) {
                event.registerItem(Capabilities.EnergyStorage.ITEM, (stack, context) -> energy(stack, armor), item);
            }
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
