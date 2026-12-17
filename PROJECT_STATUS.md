# Project Status
<!-- status-format: 1 -->
Updated: 2026-12-16
Summary: Arc Armor builds on NeoForge 26.3 with all 16 pieces rendering in 3D, chips, shield, abilities, HUD and settings; effects, config and sound events are in; Casey's sound picks and playtest, CI and the first beta remain.
Spend: ElevenLabs sound effects, 24 credits

## Foundation
- [x] Design plan and decisions written (w:1)
- [x] NeoForge 26.3 module builds on Barely Core with unit tests and a self test (w:2)
- [x] Local repository, license and readme (w:1)
- [x] GitHub repository (w:1)
- [ ] CI and release workflows (w:2)

## Armor core
- [x] Arc Driller support for worn chip slots (its existing ArcTool API was enough) (w:1)
- [x] 16 armor pieces in four tiers, each assembled from the tier below, chips drop out (w:4)
- [x] Parts and Assembly Table recipes (w:3)
- [x] Charging: station, carried Battery Packs, full-set pooled energy (w:3)
- [x] Energy shield: absorption, FE cost, reserve, damage types (w:5)

## Chips
- [x] Protection chips, Capacity and Efficiency (w:3)
- [x] Helmet chips (w:2)
- [x] Leggings chips, including Magnet (w:3)
- [x] Boots chips (w:3)
- [x] Thorns (w:2)
- [x] Pushback with projectile deflection (w:4)
- [x] Creative flight with slow fall (w:4)
- [x] Last Stand (w:3)
- [x] Lightning immunity on a full Storm set (w:1)

## Art, UI and sound
- [x] Art, effect, UI and sound prompts, art/PROMPTS.md (w:1)
- [x] Item and chip icons (w:3)
- [x] 3D armor models with visible chips (w:5)
- [x] Tintable glow and arc color picker (w:4)
- [x] Shield, thruster and pushback effects from the sprite sheets (w:4)
- [x] Settings screen and HUD (w:4)
- [~] Sound effects: events wired with Arc Effects sounds as defaults, 12 picked by Casey, Last Stand waiting on new takes (w:2)

## Compatibility and tooling
- [~] BEI, JEI, REI and EMI where a 26.3 build exists: all 44 recipes checked in BEI, JEI and REI not opened yet (w:3)
- [ ] SMWTI or Jade info (w:1)
- [x] ModJS global with docs and tests (w:4)
- [~] KubeJS bridge (w:2)

## Config
- [x] Numbers in a config file (w:2)

## Testing and release
- [~] Client check with screenshots (w:3)
- [x] Branding and listing text (w:2)
- [x] Wiki built, including Compatibility and Scripting pages (w:3)
- [x] Wiki live (w:1)
- [ ] Casey plays the NeoForge 26.3 build (w:2)
- [ ] First CurseForge beta (w:2)
