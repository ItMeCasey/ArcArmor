# Arc Armor: design plan

Powered armor for Minecraft, as an addon to Arc Driller. Decided with Casey, 2026-12-15.

- Mod id `arcarmor`, package `com.itmecasey.arcarmor`, license MIT, client and server.
- Requires Arc Driller and Barely Core. Uses Arc Driller's Assembly Table, Charging Station, Arc Generator, Battery Packs
  and chip system (one chip per augment, the stack size is the level).
- First build: NeoForge 26.3. Other versions and loaders after Casey has tried it.
- 3D armor: plating, coils and fitted chips visible on the model.
- No durability. At 0 FE the chips switch off and the piece is weak plain armor.

## Tiers

Each tier is its own item, built on the Assembly Table from the piece of the tier below plus materials, at a rising cost.
Chips fitted to the piece that is used up drop out of the table. All numbers are config.

| Tier | Base armor | Full-set absorption | FE per heart | FE per piece | Max chip level | Built from |
|---|---|---|---|---|---|---|
| I Spark | Iron | 40% | 5,000 | 250,000 | II | Iron, copper |
| II Arc | Diamond | 60% | 4,000 | 750,000 | III | Gold, diamond |
| III Storm | Netherite | 80% | 3,000 | 2,000,000 | IV | Netherite, Cryo Coil |
| IV Singularity | Above netherite | 90% | 2,000 | 5,000,000 | V | Singularity Lens, nether star |

## Shield

- Covered damage hits FE first: mobs, projectiles, explosions, fire, lava, falls, lightning. Drowning, starving, the void
  and `/kill` go through. What is not absorbed goes through armor and the Protection chips, then to health.
- Share of the set's absorption: helmet 15%, chestplate 40%, leggings 30%, boots 15%. Mixed tiers add up.
- A Protection chip makes its damage type 10% cheaper to absorb per level.
- Absorption stops at 10% charge; the reserve is kept for the flight slow fall.
- A hex shield flashes on the side of the hit and cracks with a sound when it runs out.

## Chips

| Piece | Chips |
|---|---|
| Any | Protection, Fire Protection, Blast Protection, Projectile Protection (all combine), Capacity, Efficiency |
| Helmet | Respiration, Aqua Affinity, Night Vision |
| Chestplate | Thorns (an arc zaps the attacker), Pushback, Flight, Last Stand |
| Leggings | Swift Sneak, Speed, Step Assist, Magnet |
| Boots | Feather Falling, Depth Strider, Frost Walker, Soul Speed, Jump |

## Abilities

- **Flight:** Singularity chestplate only. Creative flight, 200 FE a second while airborne. Levels raise speed and lower
  drain. Low power switches to a slow fall. Thrusters under the boots and on the back.
- **Pushback:** Storm and up. Automatic, with a toggle. A lightning ring throws back hostile mobs that enter the radius,
  500 FE a mob, no damage by default. Never affects players, pets or villagers; bosses are immune. Deflects arrows and
  fireballs at IV and above.

| Pushback | I | II | III | IV | V |
|---|---|---|---|---|---|
| Radius, blocks | 2 | 3 | 4 | 5 | 6 |
| Cooldown, seconds | 6 | 5 | 4 | 3 | 2 |

- **Last Stand:** chestplate, Storm and up. A killing blow leaves the player at 4 hearts with a large pushback burst.
  2,000,000 FE, 5 minute cooldown.
- **Magnet:** leggings, 3 to 8 blocks by level, 50 FE per stack pulled.

## Full set

- The four pieces pool their energy.
- Lightning immunity with four pieces of Storm or better.

## Settings and HUD

- One settings screen on a keybind: chip toggles, pushback radius, flight speed, sound volume, arc color.
- One arc color for the set. It tints the glow, shield flash, thrusters and pushback ring. Cyan by default.
- HUD: a shield bar above the hearts and the four charge levels.
- Screens on Barely Core. No hint text.

## Compatibility

First release: BEI, JEI, REI and EMI where they have a 26.3 build (Assembly Table recipes), SMWTI or Jade where armor state
applies, an optional ModJS global, then the KubeJS bridge. Recipes are datapack JSON.

## To check early

- What Arc Driller's tool API needs for worn items: chip slots per armor piece, and charging from Battery Packs while worn.
- How the 3D armor layer and tintable glow are rendered on NeoForge 26.3, and what Barely Core needs added for it.
