# Project Status
<!-- status-format: 1 -->
Updated: 2026-12-16
Summary: Arc Armor builds on NeoForge 26.3 with all 16 pieces rendering in 3D, chips, shield, abilities, HUD and settings; effects, config and sound events are in; Casey's playtest, CI and the first beta remain.
Spend: ElevenLabs sound effects, 24 credits

## Foundation
- [x] Design plan and decisions written (w:1)
- [x] NeoForge 26.3 module builds on Barely Core with unit tests and a self test (w:2)
- [x] Local repository, license and readme (w:1)
- [x] GitHub repository (w:1)
- [~] CI and release workflows: written on the shared mod-ci, waiting for repository secrets and a first run (w:2)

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
- [x] Sound effects, all 13 picked by Casey (w:2)

## Compatibility and tooling
- [x] BEI, JEI and REI show all 44 recipes on 26.3 (w:3)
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
- [x] Showcase world for trying every feature, scripts/showcase.sh (w:1)
- [x] Casey plays the NeoForge 26.3 build (w:2)
- [x] Ports: all 17 builds (NeoForge, Forge and Fabric on 26.4, 26.3, 26.2, 26.1.2 and 1.21.1; Forge and Fabric on 1.20.1), checked in game locally (w:5)
- [ ] Arc Driller 2026.12.12 released (addon support on every version), then CI green on all 17 (w:2)
- [ ] First CurseForge beta (w:2)
