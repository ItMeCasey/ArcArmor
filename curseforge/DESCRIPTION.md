![Arc Armor](https://raw.githubusercontent.com/ItMeCasey/ArcArmor/main/branding/banners/banner.png)

[![Discord](https://img.shields.io/badge/Discord-Join-5865F2?logo=discord&logoColor=white)](https://discord.gg/vvZw5aB37R)

**Powered armor for Arc Driller: an energy shield that takes the hits, enchantments and abilities as chips, and creative flight at the top.**

Build a Spark set on the Assembly Table, charge it, and work your way up to Singularity. Each tier has its own 3D model, fitted chips show up on the armor, and the arcs glow in whatever color you pick.

![Features](https://raw.githubusercontent.com/ItMeCasey/ArcArmor/main/branding/banners/h_features.png)

- **Energy shield:** part of every hit is paid for in energy (FE) before it reaches your health. A hex shield flashes on the side the damage came from and shatters when it runs dry.
- **Chips:** 22 of them, for enchantments and abilities. A stack of chips in a slot is that chip's level.
- **Pushback:** hostile mobs that get too close are thrown back by a ring of lightning. At higher levels it turns projectiles around too.
- **Creative flight:** fly in the Singularity chestplate, with arc thrusters on your back and boots. Low power turns into a slow fall.
- **Last Stand:** a killing blow leaves you standing at 4 hearts, for a lot of energy and a long cooldown.
- **Pooled power:** a full set shares its energy. A full Storm set or better is immune to lightning.
- **Your colors and your HUD:** pick the arc color, switch each ability on or off, and drag the HUD wherever you want it (F6 by default).

![How it works](https://raw.githubusercontent.com/ItMeCasey/ArcArmor/main/branding/banners/h_how.png)

1. Build the parts and a Spark piece on Arc Driller's Assembly Table.
2. Charge it in the Charging Station, or carry Arc Driller's Battery Packs and it tops itself up.
3. Build chips and fit them on the Assembly Table's Upgrade tab.
4. Assemble the next tier from the piece you have plus materials. Any chips on it drop out, ready to fit again.

Without power a piece is weak plain armor, and its chips switch off. It never breaks.

![Tiers](https://raw.githubusercontent.com/ItMeCasey/ArcArmor/main/branding/banners/h_tiers.png)

| Tier | Full set absorbs | FE per heart absorbed | FE per piece | Highest chip level | New at this tier |
|---|---|---|---|---|---|
| I Spark | 40% | 5,000 | 250,000 | II | The shield and the basic chips |
| II Arc | 60% | 4,000 | 750,000 | III | Stronger armor |
| III Storm | 80% | 3,000 | 2,000,000 | IV | Pushback, Last Stand, lightning immunity |
| IV Singularity | 90% | 2,000 | 5,000,000 | V | Creative flight |

![Chips](https://raw.githubusercontent.com/ItMeCasey/ArcArmor/main/branding/banners/h_chips.png)

| Piece | Chips |
|---|---|
| Any piece | Protection, Fire Protection, Blast Protection, Projectile Protection, Capacity, Efficiency |
| Helmet | Respiration, Aqua Affinity, Night Vision |
| Chestplate | Thorns, Pushback, Last Stand, Flight |
| Leggings | Swift Sneak, Speed, Step Assist, Magnet |
| Boots | Feather Falling, Depth Strider, Frost Walker, Soul Speed, Jump |

![Compatibility](https://raw.githubusercontent.com/ItMeCasey/ArcArmor/main/branding/banners/h_compat.png)

Requires [Arc Driller](https://www.curseforge.com/minecraft/mc-mods/arc-driller) and [Barely Core](https://www.curseforge.com/minecraft/mc-mods/barely-core).

All recipes are datapack JSON. **ModJS** scripts get an `ArcArmor` global with events and reads.

![FAQ](https://raw.githubusercontent.com/ItMeCasey/ArcArmor/main/branding/banners/h_faq.png)

**Where does the power come from?** Arc Driller's Arc Generator, or any mod that makes FE.

**Do I lose my chips when I upgrade?** No. They drop out of the Assembly Table when the old piece is used up.

**Can I still die?** Yes. A full Singularity set absorbs 90%, drowning, starving and the void go straight through, and the shield needs power.

**Does pushback hit pets or villagers?** No. Only hostile mobs, and not bosses.

**Source and issues:** [github.com/ItMeCasey/ArcArmor](https://github.com/ItMeCasey/ArcArmor)
