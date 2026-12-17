package com.itmecasey.arcarmor;

import com.itmecasey.barelycore.api.registration.BarelyCoreRegistrations;
import com.itmecasey.barelycore.api.registration.BarelyCoreRegistrations.Entry;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.core.registries.Registries;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;

/** The mod's sound events. Which file each one plays is in sounds.json. */
public final class ModSounds {
    private static final Map<String, SoundEvent> SOUNDS = new LinkedHashMap<>();

    static {
        for (String name : List.of("shield_hit", "shield_break", "pushback", "flight_start", "flight_loop", "flight_stop", "low_power", "last_stand", "equip_spark", "equip_arc", "equip_storm", "equip_singularity", "thorns_zap")) {
            SOUNDS.put(name, SoundEvent.createVariableRangeEvent(net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(ArcArmor.MODID, name)));
        }
    }

    private ModSounds() {
    }

    static void register() {
        List<Entry<SoundEvent>> entries = new ArrayList<>();
        for (String name : List.of("shield_hit", "shield_break", "pushback", "flight_start", "flight_loop", "flight_stop", "low_power", "last_stand", "equip_spark", "equip_arc", "equip_storm", "equip_singularity", "thorns_zap")) {
            entries.add(new Entry<>(ArcArmor.MODID, name, id -> get(name)));
        }
        BarelyCoreRegistrations.registerAll(Registries.SOUND_EVENT, entries);
    }

    public static SoundEvent get(String name) {
        return SOUNDS.get(name);
    }

    static void play(Entity at, String name, float volume) {
        at.level().playSound(null, at.blockPosition(), get(name), SoundSource.PLAYERS, volume, 1.0F);
    }
}
