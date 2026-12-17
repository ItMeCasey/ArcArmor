package com.itmecasey.arcarmor;

import com.itmecasey.barelycore.api.config.BarelyCoreConfigs;

/** The config file: each tier's shield numbers and what the abilities cost. Synced, so the HUD agrees with the server. */
final class ArmorConfig {
    private ArmorConfig() {
    }

    static void register() {
        var config = BarelyCoreConfigs.builder(ArcArmor.MODID, BarelyCoreConfigs.Side.SYNCED, ArcArmor.MODID + ".toml");
        for (ArmorTier tier : ArmorTier.values()) {
            config.push(tier.key());
            define(config, tier.key(), "absorption", tier.setAbsorption(), 0, 100);
            define(config, tier.key(), "energyPerHeart", tier.energyPerHeart(), 1, 10_000_000);
            define(config, tier.key(), "capacity", tier.capacity(), 1_000, 400_000_000);
            config.pop();
        }
        config.push("abilities");
        define(config, "abilities", "flightFePerSecond", ArmorRules.flightFePerSecond(), 0, 10_000_000);
        define(config, "abilities", "pushbackFePerMob", ArmorRules.pushbackFePerMob(), 0, 10_000_000);
        define(config, "abilities", "magnetFePerStack", ArmorRules.magnetFePerStack(), 0, 10_000_000);
        define(config, "abilities", "lastStandFe", ArmorRules.lastStandFe(), 0, 400_000_000);
        define(config, "abilities", "lastStandCooldownSeconds", ArmorRules.lastStandCooldownTicks() / 20, 0, 86_400);
        config.pop();
        config.register();
    }

    private static void define(BarelyCoreConfigs.Builder config, String section, String name, int value, int min, int max) {
        ArmorNumbers.install(section + "." + name, config.define(name, value, min, max));
    }
}
