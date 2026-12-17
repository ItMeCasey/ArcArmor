package com.itmecasey.arcarmor.fabric;

import com.itmecasey.arcarmor.ArcArmor;
import com.itmecasey.arcarmor.ArmorSystem;
import com.itmecasey.arcarmor.DevHook;
import com.itmecasey.arcarmor.ModContent;
import com.itmecasey.arcarmor.item.ArcArmorItem;
import com.itmecasey.arcdriller.item.ArcDrillItem;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.ModInitializer;
// core-bypass: Core has no death event
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
// core-bypass: held energy whose capacity follows the chips; BarelyCoreHeld only takes a fixed size
import net.fabricmc.fabric.api.transfer.v1.context.ContainerItemContext;
// core-bypass: held energy whose capacity follows the chips; BarelyCoreHeld only takes a fixed size
import net.fabricmc.fabric.api.transfer.v1.item.ItemVariant;
// core-bypass: held energy whose capacity follows the chips; BarelyCoreHeld only takes a fixed size
import net.fabricmc.fabric.api.transfer.v1.transaction.TransactionContext;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
// core-bypass: held energy whose capacity follows the chips; BarelyCoreHeld only takes a fixed size
import team.reborn.energy.api.EnergyStorage;

/** Fabric entry point: what has no Barely Core counterpart, which is Last Stand and the armor's energy. The rest is mixins. */
public final class FabricArcArmor implements ModInitializer {
    @Override
    public void onInitialize() {
        ArcArmor.init(FabricLoader.getInstance().getGameDir());
        for (Item item : ModContent.items().values()) {
            if (item instanceof ArcArmorItem armor) {
                // core-bypass: held energy whose capacity follows the chips; BarelyCoreHeld only takes a fixed size
                EnergyStorage.ITEM.registerForItems((stack, context) -> new ArmorEnergy(context, armor), item);
            }
        }
        ServerLivingEntityEvents.ALLOW_DEATH.register((entity, source, amount) ->
                !(entity instanceof ServerPlayer player && ArmorSystem.lastStand(player, source)));
        DevHook.install(FabricLoader.getInstance().getEnvironmentType() == EnvType.CLIENT);
    }

    /** A piece's charge, changed through the item context so a cancelled transfer undoes it. */
    // core-bypass: held energy whose capacity follows the chips; BarelyCoreHeld only takes a fixed size
    private record ArmorEnergy(ContainerItemContext context, ArcArmorItem armor) implements EnergyStorage {
        private boolean valid() {
            return context.getItemVariant().isOf(armor);
        }

        private ItemStack stack() {
            return context.getItemVariant().toStack(1);
        }

        @Override
        public long insert(long wanted, TransactionContext transaction) {
            if (!valid() || wanted <= 0) {
                return 0;
            }
            ItemStack stack = stack();
            int stored = ArcDrillItem.energy(stack);
            int accepted = (int) Math.max(0, Math.min(wanted, Math.min(100_000, armor.toolCapacity(stack) - stored)));
            if (accepted <= 0) {
                return 0;
            }
            ArcDrillItem.setEnergy(stack, stored + accepted);
            // core-bypass: held energy whose capacity follows the chips; BarelyCoreHeld only takes a fixed size
            return context.exchange(ItemVariant.of(stack), 1, transaction) == 1 ? accepted : 0;
        }

        @Override
        public long extract(long wanted, TransactionContext transaction) {
            return 0;
        }

        @Override
        public boolean supportsExtraction() {
            return false;
        }

        @Override
        public long getAmount() {
            return valid() ? ArcDrillItem.energy(stack()) * context.getAmount() : 0;
        }

        @Override
        public long getCapacity() {
            return valid() ? armor.toolCapacity(stack()) * context.getAmount() : 0;
        }
    }
}
