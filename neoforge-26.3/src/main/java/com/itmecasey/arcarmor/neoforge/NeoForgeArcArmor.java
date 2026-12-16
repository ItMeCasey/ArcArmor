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
import net.neoforged.neoforge.transfer.energy.ItemAccessEnergyHandler;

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
        if (FMLEnvironment.getDist() == Dist.CLIENT) {
            ArcArmorClient.init();
        }
        DevHook.install(FMLEnvironment.getDist() == Dist.CLIENT);
    }

    // core-bypass: held energy whose capacity follows the chips; BarelyCoreHeld only takes a fixed size
    private static void capabilities(RegisterCapabilitiesEvent event) {
        for (Item item : ModContent.items().values()) {
            if (item instanceof ArcArmorItem armor) {
                event.registerItem(Capabilities.Energy.ITEM,
                        (stack, access) -> new ItemAccessEnergyHandler(access, com.itmecasey.arcdriller.ModContent.ENERGY,
                                armor.toolCapacity(access.getResource().toStack()), 100_000, 0), item);
            }
        }
    }
}
