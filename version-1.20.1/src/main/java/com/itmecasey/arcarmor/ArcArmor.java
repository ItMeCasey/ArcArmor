package com.itmecasey.arcarmor;

import com.itmecasey.arcdriller.Augments;
import com.itmecasey.arcarmor.script.ArmorApi;
import com.itmecasey.arcarmor.script.KubeJsBridge;
import com.itmecasey.arcarmor.script.ModJsBridge;
import com.itmecasey.barelycore.api.compat.BarelyCoreMods;
import com.itmecasey.barelycore.api.event.BarelyCoreEvents;
import com.itmecasey.barelycore.api.menu.BarelyCoreMenu;
import com.itmecasey.barelycore.api.registration.BarelyCoreRegistrations;
import com.itmecasey.barelycore.api.registration.BarelyCoreRegistrations.Entry;
import com.itmecasey.barelycore.api.registration.BarelyCoreTabs;
import com.itmecasey.arcarmor.menu.ArmorSettingsMenu;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import com.itmecasey.barelycore.api.network.PayloadCodec;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.item.Item;

/**
 * Everything the mod registers and wires up, through Barely Core. A loader's entry point calls {@link #init}. Nothing here
 * may touch {@link ModContent} while it runs: items can only be built once the game opens its registries.
 */
public final class ArcArmor {
    public static final String MODID = "arcarmor";

    private ArcArmor() {
    }

    public static void init(java.nio.file.Path gameDir) {
        ArmorConfig.register();
        ModSounds.register();

        List<Entry<Item>> items = new ArrayList<>();
        for (String name : ArmorNames.items()) {
            items.add(new Entry<>(MODID, name, id -> ModContent.item(name)));
        }
        BarelyCoreRegistrations.registerAll(Registries.ITEM, items);

        Menus.SETTINGS = BarelyCoreMenu.register(MODID, "armor_settings", PayloadCodec.of(FriendlyByteBuf::writeBoolean, FriendlyByteBuf::readBoolean),
                (id, inventory, open) -> new ArmorSettingsMenu(id, inventory));

        ArmorNames.OWN_CHIPS.keySet().forEach(augment -> Augments.register(augment, () -> ModContent.item(augment + "_upgrade")));

        BarelyCoreTabs.register(MODID, "main", Component.translatable("itemGroup.arcarmor"),
                () -> ModContent.item("singularity_chestplate"), output -> ModContent.items().values().forEach(output::accept));

        com.itmecasey.arcarmor.net.OpenSettingsPayload.register();
        com.itmecasey.arcarmor.net.SettingPayload.register();
        com.itmecasey.arcarmor.net.EffectPayload.register();
        BarelyCoreEvents.serverTick(ArmorSystem::tick);
        BarelyCoreEvents.serverStarted(server -> ArmorApi.read(new ScriptReads(server)));
        BarelyCoreEvents.serverStopping(server -> ArmorApi.read(null));

        // optional scripting: the ArcArmor global for ModJS, and a helper script for KubeJS
        if (BarelyCoreMods.isLoaded("modjs")) {
            ModJsBridge.install();
        }
        if (BarelyCoreMods.isLoaded("kubejs")) {
            KubeJsBridge.install(gameDir);
        }
    }
}
