# Arc Armor listing kit: CurseForge

| Field | CurseForge |
|---|---|
| Project ID | 1878753 |
| Name | Arc Armor |
| Slug / URL | `arc-armor` |
| Mod id | `arcarmor` |
| Icon / logo | `icon/icon_512.png` |
| Class | Mods |
| Main category | Armor, Tools, and Weapons (also: Technology, Energy) |
| Loader | NeoForge |
| Game versions | Minecraft 26.3 |
| Environment | Client and Server |
| Required dependencies | Arc Driller (`arc-driller`), Barely Core (`barely-core`) |
| License | MIT |
| Source / Issues | https://github.com/ItMeCasey/ArcArmor and `/issues` |
| Wiki | https://itmecasey.com/wiki/arcarmor/ |

### One-line description

> Powered armor for Arc Driller: an energy shield, enchantments as chips, lightning pushback and creative flight.

### Gallery

| File | Use |
|---|---|
| `branding/banners/shot_armor.png` | In-game: the four sets |
| `branding/banners/shot_effects.png` | In-game: shield, pushback and thrusters |
| `branding/banners/shot_screens.png` | In-game: the screens |
| `branding/banners/gallery.png` | The four tiers |
| `branding/banners/features.png` | Feature card |
| `branding/banners/social.png` | GitHub social preview |
| `branding/banners/banner.png` | Top of the description |
| `branding/banners/h_*.png` | Section headers |

Rebuild: `python branding/source/make_icon.py` (logo and armor pictures, from the models), `python branding/source/make_shots.py`
(from the frames of `python scripts/client_tour.py`), `python branding/source/render_banners.py`.

The description is in [`curseforge/DESCRIPTION.md`](../curseforge/DESCRIPTION.md); paste it with the type set to **Markdown**.
Its images load from GitHub, so `branding/` has to be pushed first.
