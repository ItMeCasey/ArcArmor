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
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.ByteBufCodecs;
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

        List<Entry<DataComponentType<?>>> components = new ArrayList<>();
        components.add(new Entry<>(MODID, "settings", id -> ModContent.SETTINGS));
        BarelyCoreRegistrations.registerAll(Registries.DATA_COMPONENT_TYPE, components);

        Menus.SETTINGS = BarelyCoreMenu.register(MODID, "armor_settings", ByteBufCodecs.BOOL,
                (id, inventory, open) -> new ArmorSettingsMenu(id, inventory));

        ArmorNames.OWN_CHIPS.keySet().forEach(augment -> Augments.register(augment, () -> ModContent.item(augment + "_upgrade")));

        BarelyCoreTabs.register(MODID, "main", Component.translatable("itemGroup.arcarmor"),
                () -> ModContent.item("singularity_chestplate"), output -> ModContent.items().values().forEach(output::accept));

        com.itmecasey.arcarmor.net.OpenSettingsPayload.register();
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
