# Arc Armor: generation prompts

Copy a whole code block and paste it. Every prompt is self-contained. File names are where the result goes, relative to `art/`.

**Order that gives the most consistent results**

1. Generate the four full-set mockups (1.1) first and pick the ones you like.
2. Attach the winning full-set image as a reference for that tier's piece sheet (1.2), model reference sheets (3) and icons (2.1).
3. Attach `ArcDriller/gallery/items.png` when making chip icons, so they match the Arc Driller chips.

**Notes**

- Image models rarely output a true 16x16. Icon prompts ask for a 16x16 grid drawn large; downscale with nearest neighbor, or use PixelLab at 16x16 with the same prompt.
- The arc color is player-selectable. Mockups, icons and branding use the default cyan. Effects are white/gray so the game can tint them.


## 1. Concept mockups

### 1.1 Full sets


#### I Spark: full set

`mockups/spark_set.png` · 2048x1152

```text
Character concept sheet of a full suit of armor worn by a blocky Minecraft-proportioned player figure (cube head, box torso, box arms and legs, plain gray mannequin skin). Three views of the same suit side by side at the same scale, standing straight, arms slightly out: front, back, three-quarter front. Flat dark navy background #171526, soft studio light.

Tier I Spark, the homemade first generation: riveted brushed-iron plates over a charcoal padded undersuit, exposed copper wire runs and small open copper coils, bolted-on brackets, few glow points (one small cyan cell per piece). Sparse, chunky, workshop-built. Palette: iron gray #9AA0A8, copper #C0673B, charcoal #2B2D33, cyan #4FE3F0.
Helmet: an open-face iron cap with a riveted brow band, a single copper coil on the left temple and one small cyan lamp on the brow. Chestplate: an iron breastplate with a round copper coil set in the sternum around a small cyan cell, leather-like straps, square iron shoulder caps, a flat battery box on the back. Leggings: an iron belt with a copper buckle coil, strapped iron thigh plates and knee caps, copper wire running down the outer seam. Boots: heavy iron work boots with a copper band at the ankle, toe plate and one cyan contact dot on each outer side.
The armor is real 3D geometry that stands off the body: raised plates, protruding coils and housings, not a painted skin.

Style: Minecraft-mod voxel armor, built only from boxes and thin cuboids that could be a Minecraft block model, crisp low-resolution pixel-art texturing (about 2 texels per Minecraft pixel), hand-shaded, hard edges, no smooth curves. Industrial arc-tech look shared with a handheld electric laser drill: dark gunmetal plates, ribbed copper coils, brass or gold trim, rivets, vents, small glass windows, glowing cyan (#4FE3F0) arc elements. Original design only: no Minecraft textures, no existing game or film armor, no logos, no text, no watermark.
```

#### II Arc: full set

`mockups/arc_set.png` · 2048x1152

```text
Character concept sheet of a full suit of armor worn by a blocky Minecraft-proportioned player figure (cube head, box torso, box arms and legs, plain gray mannequin skin). Three views of the same suit side by side at the same scale, standing straight, arms slightly out: front, back, three-quarter front. Flat dark navy background #171526, soft studio light.

Tier II Arc, the engineered generation: dark gunmetal plates with gold trim and pale diamond-blue inserts, enclosed copper coil stacks, clean conduit channels filled with cyan glow. Palette: gunmetal #3B3F48, gold #E8B23A, diamond #8FE9E2, copper #C0673B, cyan #4FE3F0.
Helmet: a closed helmet with a narrow horizontal cyan visor slit, gold brow trim and a ribbed copper coil drum on each ear. Chestplate: a layered gunmetal cuirass with a diamond-glass reactor window in the chest, gold-edged pauldrons, two ribbed copper coil stacks on the back joined by a cyan conduit. Leggings: segmented gunmetal leg armor with gold knee hinges, a coil pack on each hip and a continuous cyan conduit down each outer thigh. Boots: armored gunmetal boots with gold toe caps, a ring coil around each ankle and a cyan strip along each sole.
The armor is real 3D geometry that stands off the body: raised plates, protruding coils and housings, not a painted skin.

Style: Minecraft-mod voxel armor, built only from boxes and thin cuboids that could be a Minecraft block model, crisp low-resolution pixel-art texturing (about 2 texels per Minecraft pixel), hand-shaded, hard edges, no smooth curves. Industrial arc-tech look shared with a handheld electric laser drill: dark gunmetal plates, ribbed copper coils, brass or gold trim, rivets, vents, small glass windows, glowing cyan (#4FE3F0) arc elements. Original design only: no Minecraft textures, no existing game or film armor, no logos, no text, no watermark.
```

#### III Storm: full set

`mockups/storm_set.png` · 2048x1152

```text
Character concept sheet of a full suit of armor worn by a blocky Minecraft-proportioned player figure (cube head, box torso, box arms and legs, plain gray mannequin skin). Three views of the same suit side by side at the same scale, standing straight, arms slightly out: front, back, three-quarter front. Flat dark navy background #171526, soft studio light.

Tier III Storm, the military generation: heavy blackened netherite-dark plates, frosted pale-blue cryo coils with ice buildup at the clamps, angular lightning-rod fins, bronze fasteners, dense cyan conduits. Palette: blackened steel #25232B, dark plum gray #443A45, cryo blue #BFE8FF, bronze #9C7446, cyan #4FE3F0.
Helmet: a full heavy helmet with a V-shaped cyan visor, two short lightning-rod fins swept back from the temples and frosted cryo coils along the jaw. Chestplate: a thick blackened cuirass with an armored reactor behind a slatted cyan window, stepped pauldrons topped with rod fins, two frosted cryo coil cylinders on the back with a capacitor spine between them. Leggings: heavy overlapping leg plates with cryo coil cylinders on the outer thighs, bronze knee bolts and branching cyan conduits. Boots: massive grounded boots with a frosted coil ring at each ankle, copper grounding spikes on the heels and cyan vents on the sides.
The armor is real 3D geometry that stands off the body: raised plates, protruding coils and housings, not a painted skin.

Style: Minecraft-mod voxel armor, built only from boxes and thin cuboids that could be a Minecraft block model, crisp low-resolution pixel-art texturing (about 2 texels per Minecraft pixel), hand-shaded, hard edges, no smooth curves. Industrial arc-tech look shared with a handheld electric laser drill: dark gunmetal plates, ribbed copper coils, brass or gold trim, rivets, vents, small glass windows, glowing cyan (#4FE3F0) arc elements. Original design only: no Minecraft textures, no existing game or film armor, no logos, no text, no watermark.
```

#### IV Singularity: full set

`mockups/singularity_set.png` · 2048x1152

```text
Character concept sheet of a full suit of armor worn by a blocky Minecraft-proportioned player figure (cube head, box torso, box arms and legs, plain gray mannequin skin). Three views of the same suit side by side at the same scale, standing straight, arms slightly out: front, back, three-quarter front. Flat dark navy background #171526, soft studio light.

Tier IV Singularity, the endgame generation above netherite: near-black violet-tinted plates with pearl-white star-metal edges, faceted purple singularity lenses in gold bezels, floating-looking shard segments on short mounts, the densest cyan arc glow of all tiers. Palette: void black #15111F, violet #5B3A8C, star white #F1EEDC, gold #E8B23A, cyan #4FE3F0.
Helmet: a sleek faceted helmet with a wraparound cyan visor, a purple singularity lens set in the forehead and a broken halo of three star-white shards behind the crown. Chestplate: a faceted void-black cuirass with a large purple singularity lens in the chest held by a gold bezel and ringed by cyan arc, shard pauldrons, two folded arc-thruster nozzles on the back. Leggings: close-fitting faceted leg armor with a small singularity lens on each knee, star-white edge lines and cyan arc channels spiraling down to the calf. Boots: faceted void-black boots with gold ankle bezels, a purple lens on each instep and a round arc-thruster nozzle built into each heel and sole.
The armor is real 3D geometry that stands off the body: raised plates, protruding coils and housings, not a painted skin.

Style: Minecraft-mod voxel armor, built only from boxes and thin cuboids that could be a Minecraft block model, crisp low-resolution pixel-art texturing (about 2 texels per Minecraft pixel), hand-shaded, hard edges, no smooth curves. Industrial arc-tech look shared with a handheld electric laser drill: dark gunmetal plates, ribbed copper coils, brass or gold trim, rivets, vents, small glass windows, glowing cyan (#4FE3F0) arc elements. Original design only: no Minecraft textures, no existing game or film armor, no logos, no text, no watermark.
```

### 1.2 Piece sheets

One sheet per tier with all four pieces. If the generator has a transparent background option, turn it on.


#### I Spark: all four pieces

`mockups/spark_pieces.png` · 2048x2048, transparent PNG

Attach: `mockups/spark_set.png`

```text
Concept sheet of the four separate pieces of one armor set on a fully transparent background (PNG with alpha). No character, no floor, no shadows, no backdrop, no panels, no borders, no text. Four rows, one piece per row from top to bottom: helmet, chestplate, leggings, boots. Each row shows that piece three times at the same scale: front, back, three-quarter. Columns line up, with clear empty space between every render so each one can be cropped out on its own.

Helmet: an open-face iron cap with a riveted brow band, a single copper coil on the left temple and one small cyan lamp on the brow.
Chestplate: an iron breastplate with a round copper coil set in the sternum around a small cyan cell, leather-like straps, square iron shoulder caps, a flat battery box on the back.
Leggings: an iron belt with a copper buckle coil, strapped iron thigh plates and knee caps, copper wire running down the outer seam.
Boots: heavy iron work boots with a copper band at the ankle, toe plate and one cyan contact dot on each outer side.
Tier I Spark, the homemade first generation: riveted brushed-iron plates over a charcoal padded undersuit, exposed copper wire runs and small open copper coils, bolted-on brackets, few glow points (one small cyan cell per piece). Sparse, chunky, workshop-built. Palette: iron gray #9AA0A8, copper #C0673B, charcoal #2B2D33, cyan #4FE3F0.
Every piece has one or two small empty square chip sockets with metal pin contacts, built into the plating where upgrade microchips plug in. Glow stays on the armor itself, with no halo spilling into the transparent area.

Style: Minecraft-mod voxel armor, built only from boxes and thin cuboids that could be a Minecraft block model, crisp low-resolution pixel-art texturing (about 2 texels per Minecraft pixel), hand-shaded, hard edges, no smooth curves. Industrial arc-tech look shared with a handheld electric laser drill: dark gunmetal plates, ribbed copper coils, brass or gold trim, rivets, vents, small glass windows, glowing cyan (#4FE3F0) arc elements. Original design only: no Minecraft textures, no existing game or film armor, no logos, no text, no watermark.
```

#### II Arc: all four pieces

`mockups/arc_pieces.png` · 2048x2048, transparent PNG

Attach: `mockups/arc_set.png`

```text
Concept sheet of the four separate pieces of one armor set on a fully transparent background (PNG with alpha). No character, no floor, no shadows, no backdrop, no panels, no borders, no text. Four rows, one piece per row from top to bottom: helmet, chestplate, leggings, boots. Each row shows that piece three times at the same scale: front, back, three-quarter. Columns line up, with clear empty space between every render so each one can be cropped out on its own.

Helmet: a closed helmet with a narrow horizontal cyan visor slit, gold brow trim and a ribbed copper coil drum on each ear.
Chestplate: a layered gunmetal cuirass with a diamond-glass reactor window in the chest, gold-edged pauldrons, two ribbed copper coil stacks on the back joined by a cyan conduit.
Leggings: segmented gunmetal leg armor with gold knee hinges, a coil pack on each hip and a continuous cyan conduit down each outer thigh.
Boots: armored gunmetal boots with gold toe caps, a ring coil around each ankle and a cyan strip along each sole.
Tier II Arc, the engineered generation: dark gunmetal plates with gold trim and pale diamond-blue inserts, enclosed copper coil stacks, clean conduit channels filled with cyan glow. Palette: gunmetal #3B3F48, gold #E8B23A, diamond #8FE9E2, copper #C0673B, cyan #4FE3F0.
Every piece has one or two small empty square chip sockets with metal pin contacts, built into the plating where upgrade microchips plug in. Glow stays on the armor itself, with no halo spilling into the transparent area.

Style: Minecraft-mod voxel armor, built only from boxes and thin cuboids that could be a Minecraft block model, crisp low-resolution pixel-art texturing (about 2 texels per Minecraft pixel), hand-shaded, hard edges, no smooth curves. Industrial arc-tech look shared with a handheld electric laser drill: dark gunmetal plates, ribbed copper coils, brass or gold trim, rivets, vents, small glass windows, glowing cyan (#4FE3F0) arc elements. Original design only: no Minecraft textures, no existing game or film armor, no logos, no text, no watermark.
```

#### III Storm: all four pieces

`mockups/storm_pieces.png` · 2048x2048, transparent PNG

Attach: `mockups/storm_set.png`

```text
Concept sheet of the four separate pieces of one armor set on a fully transparent background (PNG with alpha). No character, no floor, no shadows, no backdrop, no panels, no borders, no text. Four rows, one piece per row from top to bottom: helmet, chestplate, leggings, boots. Each row shows that piece three times at the same scale: front, back, three-quarter. Columns line up, with clear empty space between every render so each one can be cropped out on its own.

Helmet: a full heavy helmet with a V-shaped cyan visor, two short lightning-rod fins swept back from the temples and frosted cryo coils along the jaw.
Chestplate: a thick blackened cuirass with an armored reactor behind a slatted cyan window, stepped pauldrons topped with rod fins, two frosted cryo coil cylinders on the back with a capacitor spine between them.
Leggings: heavy overlapping leg plates with cryo coil cylinders on the outer thighs, bronze knee bolts and branching cyan conduits.
Boots: massive grounded boots with a frosted coil ring at each ankle, copper grounding spikes on the heels and cyan vents on the sides.
Tier III Storm, the military generation: heavy blackened netherite-dark plates, frosted pale-blue cryo coils with ice buildup at the clamps, angular lightning-rod fins, bronze fasteners, dense cyan conduits. Palette: blackened steel #25232B, dark plum gray #443A45, cryo blue #BFE8FF, bronze #9C7446, cyan #4FE3F0.
Every piece has one or two small empty square chip sockets with metal pin contacts, built into the plating where upgrade microchips plug in. Glow stays on the armor itself, with no halo spilling into the transparent area.

Style: Minecraft-mod voxel armor, built only from boxes and thin cuboids that could be a Minecraft block model, crisp low-resolution pixel-art texturing (about 2 texels per Minecraft pixel), hand-shaded, hard edges, no smooth curves. Industrial arc-tech look shared with a handheld electric laser drill: dark gunmetal plates, ribbed copper coils, brass or gold trim, rivets, vents, small glass windows, glowing cyan (#4FE3F0) arc elements. Original design only: no Minecraft textures, no existing game or film armor, no logos, no text, no watermark.
```

#### IV Singularity: all four pieces

`mockups/singularity_pieces.png` · 2048x2048, transparent PNG

Attach: `mockups/singularity_set.png`

```text
Concept sheet of the four separate pieces of one armor set on a fully transparent background (PNG with alpha). No character, no floor, no shadows, no backdrop, no panels, no borders, no text. Four rows, one piece per row from top to bottom: helmet, chestplate, leggings, boots. Each row shows that piece three times at the same scale: front, back, three-quarter. Columns line up, with clear empty space between every render so each one can be cropped out on its own.

Helmet: a sleek faceted helmet with a wraparound cyan visor, a purple singularity lens set in the forehead and a broken halo of three star-white shards behind the crown.
Chestplate: a faceted void-black cuirass with a large purple singularity lens in the chest held by a gold bezel and ringed by cyan arc, shard pauldrons, two folded arc-thruster nozzles on the back.
Leggings: close-fitting faceted leg armor with a small singularity lens on each knee, star-white edge lines and cyan arc channels spiraling down to the calf.
Boots: faceted void-black boots with gold ankle bezels, a purple lens on each instep and a round arc-thruster nozzle built into each heel and sole.
Tier IV Singularity, the endgame generation above netherite: near-black violet-tinted plates with pearl-white star-metal edges, faceted purple singularity lenses in gold bezels, floating-looking shard segments on short mounts, the densest cyan arc glow of all tiers. Palette: void black #15111F, violet #5B3A8C, star white #F1EEDC, gold #E8B23A, cyan #4FE3F0.
Every piece has one or two small empty square chip sockets with metal pin contacts, built into the plating where upgrade microchips plug in. Glow stays on the armor itself, with no halo spilling into the transparent area.

Style: Minecraft-mod voxel armor, built only from boxes and thin cuboids that could be a Minecraft block model, crisp low-resolution pixel-art texturing (about 2 texels per Minecraft pixel), hand-shaded, hard edges, no smooth curves. Industrial arc-tech look shared with a handheld electric laser drill: dark gunmetal plates, ribbed copper coils, brass or gold trim, rivets, vents, small glass windows, glowing cyan (#4FE3F0) arc elements. Original design only: no Minecraft textures, no existing game or film armor, no logos, no text, no watermark.
```

### 1.3 How fitted chips show on the model


#### Chip sockets: helmet

`mockups/chips_on_helmet.png` · 2048x1024

```text
Game concept sheet with three panels of the same a helmet of dark gunmetal and gold arc-tech armor, identical camera angle in each panel: left with all chip sockets empty (dark recesses with tiny pin contacts), middle with half the sockets filled, right with all sockets filled. A fitted chip is a small square black microchip with metal pins seated flush in its socket, its face glowing with a simple colored symbol, and a thin cyan arc line lighting up from the chip to the nearest power conduit. Layout: three sockets: one on the brow and one on each temple. Flat dark navy background #171526.

Style: Minecraft-mod voxel armor, built only from boxes and thin cuboids that could be a Minecraft block model, crisp low-resolution pixel-art texturing (about 2 texels per Minecraft pixel), hand-shaded, hard edges, no smooth curves. Industrial arc-tech look shared with a handheld electric laser drill: dark gunmetal plates, ribbed copper coils, brass or gold trim, rivets, vents, small glass windows, glowing cyan (#4FE3F0) arc elements. Original design only: no Minecraft textures, no existing game or film armor, no logos, no text, no watermark.
```

#### Chip sockets: chestplate

`mockups/chips_on_chestplate.png` · 2048x1024

```text
Game concept sheet with three panels of the same a chestplate of dark gunmetal and gold arc-tech armor, identical camera angle in each panel: left with all chip sockets empty (dark recesses with tiny pin contacts), middle with half the sockets filled, right with all sockets filled. A fitted chip is a small square black microchip with metal pins seated flush in its socket, its face glowing with a simple colored symbol, and a thin cyan arc line lighting up from the chip to the nearest power conduit. Layout: six sockets: two columns of three flanking the chest reactor. Flat dark navy background #171526.

Style: Minecraft-mod voxel armor, built only from boxes and thin cuboids that could be a Minecraft block model, crisp low-resolution pixel-art texturing (about 2 texels per Minecraft pixel), hand-shaded, hard edges, no smooth curves. Industrial arc-tech look shared with a handheld electric laser drill: dark gunmetal plates, ribbed copper coils, brass or gold trim, rivets, vents, small glass windows, glowing cyan (#4FE3F0) arc elements. Original design only: no Minecraft textures, no existing game or film armor, no logos, no text, no watermark.
```

#### Chip sockets: leggings

`mockups/chips_on_leggings.png` · 2048x1024

```text
Game concept sheet with three panels of the same a pair of leggings of dark gunmetal and gold arc-tech armor, identical camera angle in each panel: left with all chip sockets empty (dark recesses with tiny pin contacts), middle with half the sockets filled, right with all sockets filled. A fitted chip is a small square black microchip with metal pins seated flush in its socket, its face glowing with a simple colored symbol, and a thin cyan arc line lighting up from the chip to the nearest power conduit. Layout: four sockets: two on each hip and outer thigh. Flat dark navy background #171526.

Style: Minecraft-mod voxel armor, built only from boxes and thin cuboids that could be a Minecraft block model, crisp low-resolution pixel-art texturing (about 2 texels per Minecraft pixel), hand-shaded, hard edges, no smooth curves. Industrial arc-tech look shared with a handheld electric laser drill: dark gunmetal plates, ribbed copper coils, brass or gold trim, rivets, vents, small glass windows, glowing cyan (#4FE3F0) arc elements. Original design only: no Minecraft textures, no existing game or film armor, no logos, no text, no watermark.
```

#### Chip sockets: boots

`mockups/chips_on_boots.png` · 2048x1024

```text
Game concept sheet with three panels of the same a pair of boots of dark gunmetal and gold arc-tech armor, identical camera angle in each panel: left with all chip sockets empty (dark recesses with tiny pin contacts), middle with half the sockets filled, right with all sockets filled. A fitted chip is a small square black microchip with metal pins seated flush in its socket, its face glowing with a simple colored symbol, and a thin cyan arc line lighting up from the chip to the nearest power conduit. Layout: four sockets: two on the outer side of each ankle. Flat dark navy background #171526.

Style: Minecraft-mod voxel armor, built only from boxes and thin cuboids that could be a Minecraft block model, crisp low-resolution pixel-art texturing (about 2 texels per Minecraft pixel), hand-shaded, hard edges, no smooth curves. Industrial arc-tech look shared with a handheld electric laser drill: dark gunmetal plates, ribbed copper coils, brass or gold trim, rivets, vents, small glass windows, glowing cyan (#4FE3F0) arc elements. Original design only: no Minecraft textures, no existing game or film armor, no logos, no text, no watermark.
```

#### Chip level close-up

`mockups/chip_levels.png` · 2048x768

```text
Close-up concept strip of one chip socket on dark gunmetal arc-tech armor plating, shown five times in a row for upgrade levels 1 to 5. The seated square microchip is the same each time; the level is shown by small cyan light pips along the bottom edge of the socket bezel: 1 lit, then 2, 3, 4, and 5 lit. No numbers. Flat dark navy background #171526.

Style: Minecraft-mod voxel armor, built only from boxes and thin cuboids that could be a Minecraft block model, crisp low-resolution pixel-art texturing (about 2 texels per Minecraft pixel), hand-shaded, hard edges, no smooth curves. Industrial arc-tech look shared with a handheld electric laser drill: dark gunmetal plates, ribbed copper coils, brass or gold trim, rivets, vents, small glass windows, glowing cyan (#4FE3F0) arc elements. Original design only: no Minecraft textures, no existing game or film armor, no logos, no text, no watermark.
```

## 2. Item icons (16x16, transparent)

### 2.1 Armor pieces (16)


#### All 16 armor icons on one sheet

`icons/armor_sheet.png` · 1024x1024, transparent PNG (4x4 grid of 256 px cells, each a 16x16 icon at 16x scale)

Attach: the four `mockups/<tier>_set.png` images and `ArcDriller/gallery/items.png`.

```text
Sprite sheet of 16 Minecraft-style inventory icons of armor, pixel art, on a fully transparent background (PNG with alpha). Grid of 4 columns and 4 rows, equal square cells, one armor piece centered in each cell in front three-quarter view, filling about 14x14 pixels. Columns from left to right: helmet, chestplate, leggings, boots. Rows from top to bottom: four armor tiers, each more advanced than the last, with the same materials across a row. No grid lines, no borders, no labels, no numbers, no text.

Row 1, I Spark (brushed iron gray plates, copper coil accents, one cyan glow pixel cluster): 1. helmet: an open-face iron cap with a riveted brow band, a single copper coil on the left temple and one small cyan lamp on the brow; 2. chestplate: an iron breastplate with a round copper coil set in the sternum around a small cyan cell, leather-like straps, square iron shoulder caps, a flat battery box on the back; 3. leggings: an iron belt with a copper buckle coil, strapped iron thigh plates and knee caps, copper wire running down the outer seam; 4. boots: heavy iron work boots with a copper band at the ankle, toe plate and one cyan contact dot on each outer side.
Row 2, II Arc (dark gunmetal plates, gold trim, ribbed copper coil, cyan conduit pixels): 1. helmet: a closed helmet with a narrow horizontal cyan visor slit, gold brow trim and a ribbed copper coil drum on each ear; 2. chestplate: a layered gunmetal cuirass with a diamond-glass reactor window in the chest, gold-edged pauldrons, two ribbed copper coil stacks on the back joined by a cyan conduit; 3. leggings: segmented gunmetal leg armor with gold knee hinges, a coil pack on each hip and a continuous cyan conduit down each outer thigh; 4. boots: armored gunmetal boots with gold toe caps, a ring coil around each ankle and a cyan strip along each sole.
Row 3, III Storm (blackened steel plates, frosted pale-blue cryo coils, bronze bolts, cyan conduit pixels): 1. helmet: a full heavy helmet with a V-shaped cyan visor, two short lightning-rod fins swept back from the temples and frosted cryo coils along the jaw; 2. chestplate: a thick blackened cuirass with an armored reactor behind a slatted cyan window, stepped pauldrons topped with rod fins, two frosted cryo coil cylinders on the back with a capacitor spine between them; 3. leggings: heavy overlapping leg plates with cryo coil cylinders on the outer thighs, bronze knee bolts and branching cyan conduits; 4. boots: massive grounded boots with a frosted coil ring at each ankle, copper grounding spikes on the heels and cyan vents on the sides.
Row 4, IV Singularity (void-black violet plates, star-white edges, purple lens with gold bezel, bright cyan arc pixels): 1. helmet: a sleek faceted helmet with a wraparound cyan visor, a purple singularity lens set in the forehead and a broken halo of three star-white shards behind the crown; 2. chestplate: a faceted void-black cuirass with a large purple singularity lens in the chest held by a gold bezel and ringed by cyan arc, shard pauldrons, two folded arc-thruster nozzles on the back; 3. leggings: close-fitting faceted leg armor with a small singularity lens on each knee, star-white edge lines and cyan arc channels spiraling down to the calf; 4. boots: faceted void-black boots with gold ankle bezels, a purple lens on each instep and a round arc-thruster nozzle built into each heel and sole.

Each icon is drawn on an exact 16x16 pixel grid, scaled up with no smoothing. Keep silhouettes readable and drop any detail that will not survive 16 pixels. 1 px dark outline, top-left light, 3 to 4 shades per material, at most 16 colors per icon, no antialiasing, no gradients. Original pixel art, no Minecraft textures.
```

### 2.2 Chips (22)

Speed, Capacity and Efficiency already have chip icons in Arc Driller. Ignore those three cells if the armor reuses the same items.


#### All 22 chips on one sheet

`icons/chips_sheet.png` · 1536x1280, transparent PNG (6x5 grid of 256 px cells, each a 16x16 icon at 16x scale)

Attach: `ArcDriller/gallery/items.png` so the chips match the Arc Driller ones.

```text
Sprite sheet of 22 Minecraft-style inventory icons, pixel art, on a fully transparent background (PNG with alpha). Grid of 6 columns and 5 rows, equal square cells, one icon centered in each cell, filled left to right. Cells left over at the end of a row stay empty. No grid lines, no borders, no labels, no numbers, no text.

Every icon is the same square upgrade microchip seen straight on: charcoal chip body about 10x10 pixels, pins sticking out 2 pixels from all four sides, a darker inset face in the middle. Pins are light steel gray, except chips marked (gold pins), which have gold pins and a thin gold border. Only the symbol on the face changes, drawn in about 6x6 pixels with strong contrast.

Row 1, any piece (6 chips): 1. protection: a steel-blue heater shield; 2. fire protection: a small shield with an orange flame on it; 3. blast protection: a small shield with a red and yellow explosion burst on it; 4. projectile protection: a small shield with an arrow bouncing off it; 5. capacity: a blue battery with charge bars; 6. efficiency: a green leaf.
Row 2, helmet (3 chips): 1. respiration: three rising light-blue air bubbles; 2. aqua affinity: a deep blue water drop with a small white pickaxe head inside; 3. night vision: an open eye with a lime-green iris.
Row 3, chestplate (4 chips): 1. thorns: a cyan lightning bolt splitting into three outward spikes (gold pins); 2. pushback: a cyan ring with four small arrows pointing outward (gold pins); 3. flight: a pair of white wings over a cyan thruster flame (gold pins); 4. last stand: a red heart cracked by a cyan lightning bolt (gold pins).
Row 4, leggings (4 chips): 1. swift sneak: a dark teal crouching footprint with two motion lines; 2. speed: a gold double chevron pointing right (gold pins); 3. step assist: three ascending stair steps with a cyan up arrow; 4. magnet: a red horseshoe magnet with steel tips.
Row 5, boots (5 chips): 1. feather falling: a white feather drifting with a small down arrow; 2. depth strider: a boot print over two blue waves; 3. frost walker: a pale ice-blue snowflake; 4. soul speed: a teal wisp flame trailing sideways (gold pins); 5. jump: a lime coiled spring with an up arrow.

Each icon is drawn on an exact 16x16 pixel grid, scaled up with no smoothing. 1 px dark outline, top-left light, 3 to 4 shades per material, no antialiasing, no gradients. Original pixel art, no Minecraft textures.
```

### 2.3 Assembly Table parts (PROPOSALS)

None of these are decided. Copper Coil, Cryo Coil, Singularity Lens, Control Board, Power Conduit, Capacitor Bank Cell and Insulated Casing already exist in Arc Driller and need no new art.


#### All 9 parts on one sheet (proposals)

`icons/parts_sheet.png` · 768x768, transparent PNG (3x3 grid of 256 px cells, each a 16x16 icon at 16x scale)

Attach: `ArcDriller/gallery/items.png` so the parts match the Arc Driller items.

```text
Sprite sheet of 9 Minecraft-style inventory icons of crafting parts, pixel art, on a fully transparent background (PNG with alpha). Grid of 3 columns and 3 rows, equal square cells, one object centered in each cell in three-quarter view, filling about 14x14 pixels. No grid lines, no borders, no labels, no numbers, no text.

Row 1, column 1, Spark Plating: a small stack of two riveted brushed-iron armor plates with a copper wire looped across them.
Row 1, column 2, Arc Plating: a small stack of two dark gunmetal armor plates with gold edges and a diamond-blue inlay.
Row 1, column 3, Storm Plating: a small stack of two blackened steel armor plates with bronze bolts and frost on the corners.
Row 2, column 1, Singularity Plating: a small stack of two faceted void-black violet armor plates with star-white edges and a cyan seam.
Row 2, column 2, Insulated Liner: a folded square of charcoal quilted padding with a copper thread grid.
Row 2, column 3, Shield Emitter: a flat hexagonal emitter puck in gunmetal with a glowing cyan hex lens in the center.
Row 3, column 1, Servo Joint: a compact armor hinge: two gunmetal brackets joined by a brass gear with a copper coil.
Row 3, column 2, Visor Glass: a narrow curved-looking strip of cyan glass in a dark metal frame.
Row 3, column 3, Thruster Nozzle: a short gunmetal rocket nozzle with a gold collar and a cyan glow inside the mouth.

Each icon is drawn on an exact 16x16 pixel grid, scaled up with no smoothing. 1 px dark outline, top-left light, 3 to 4 shades per material, at most 16 colors per icon, no antialiasing, no gradients. Original pixel art, no Minecraft textures.
```

## 3. Model reference sheets

The armor models are built in code like the drill, blocks and rifle (`scripts/detail_models.py`: cuboids with painted materials, `glows=True` on the lit boxes). These sheets are the reference for writing those boxes, one sheet per tier. Glow areas are flat mid-gray; the tintable emissive layer is painted by the script, so no glow mask images are needed.


#### I Spark: all four pieces, orthographic

`models/spark_pieces_ortho.png` · 2048x2048, transparent PNG

Attach: `mockups/spark_pieces.png`

```text
Orthographic modeling reference sheet of the four separate pieces of one armor set on a fully transparent background (PNG with alpha). No character, no floor, no shadows, no backdrop, no grid, no borders, no text, no labels. Four rows, one piece per row from top to bottom: helmet, chestplate, leggings, boots. Four columns, the same view in each column: front, back, left side, top. True orthographic projection, no perspective, all renders of a piece at identical scale and aligned, with clear empty space between them so each can be cropped out on its own.

Helmet: an open-face iron cap with a riveted brow band, a single copper coil on the left temple and one small cyan lamp on the brow.
Chestplate: an iron breastplate with a round copper coil set in the sternum around a small cyan cell, leather-like straps, square iron shoulder caps, a flat battery box on the back.
Leggings: an iron belt with a copper buckle coil, strapped iron thigh plates and knee caps, copper wire running down the outer seam.
Boots: heavy iron work boots with a copper band at the ankle, toe plate and one cyan contact dot on each outer side.
Tier I Spark, the homemade first generation: riveted brushed-iron plates over a charcoal padded undersuit, exposed copper wire runs and small open copper coils, bolted-on brackets, few glow points (one small cyan cell per piece). Sparse, chunky, workshop-built. Palette: iron gray #9AA0A8, copper #C0673B, charcoal #2B2D33, cyan #4FE3F0.
Build each piece only from axis-aligned cuboids, roughly 8 to 25 boxes, each box clearly separable, sized for Minecraft player parts (head 8x8x8, torso 8x12x4, arm 4x12x4, leg 4x12x4), with pixel-art texture at 4 texels per Minecraft pixel. Every part that would glow (visor, conduits, cells, arc channels, lens rings) is painted flat unlit mid-gray #808080: no cyan, no glow, no bloom anywhere in the image. Include the empty square chip sockets. No watermark, no Minecraft textures.
```

#### II Arc: all four pieces, orthographic

`models/arc_pieces_ortho.png` · 2048x2048, transparent PNG

Attach: `mockups/arc_pieces.png`

```text
Orthographic modeling reference sheet of the four separate pieces of one armor set on a fully transparent background (PNG with alpha). No character, no floor, no shadows, no backdrop, no grid, no borders, no text, no labels. Four rows, one piece per row from top to bottom: helmet, chestplate, leggings, boots. Four columns, the same view in each column: front, back, left side, top. True orthographic projection, no perspective, all renders of a piece at identical scale and aligned, with clear empty space between them so each can be cropped out on its own.

Helmet: a closed helmet with a narrow horizontal cyan visor slit, gold brow trim and a ribbed copper coil drum on each ear.
Chestplate: a layered gunmetal cuirass with a diamond-glass reactor window in the chest, gold-edged pauldrons, two ribbed copper coil stacks on the back joined by a cyan conduit.
Leggings: segmented gunmetal leg armor with gold knee hinges, a coil pack on each hip and a continuous cyan conduit down each outer thigh.
Boots: armored gunmetal boots with gold toe caps, a ring coil around each ankle and a cyan strip along each sole.
Tier II Arc, the engineered generation: dark gunmetal plates with gold trim and pale diamond-blue inserts, enclosed copper coil stacks, clean conduit channels filled with cyan glow. Palette: gunmetal #3B3F48, gold #E8B23A, diamond #8FE9E2, copper #C0673B, cyan #4FE3F0.
Build each piece only from axis-aligned cuboids, roughly 8 to 25 boxes, each box clearly separable, sized for Minecraft player parts (head 8x8x8, torso 8x12x4, arm 4x12x4, leg 4x12x4), with pixel-art texture at 4 texels per Minecraft pixel. Every part that would glow (visor, conduits, cells, arc channels, lens rings) is painted flat unlit mid-gray #808080: no cyan, no glow, no bloom anywhere in the image. Include the empty square chip sockets. No watermark, no Minecraft textures.
```

#### III Storm: all four pieces, orthographic

`models/storm_pieces_ortho.png` · 2048x2048, transparent PNG

Attach: `mockups/storm_pieces.png`

```text
Orthographic modeling reference sheet of the four separate pieces of one armor set on a fully transparent background (PNG with alpha). No character, no floor, no shadows, no backdrop, no grid, no borders, no text, no labels. Four rows, one piece per row from top to bottom: helmet, chestplate, leggings, boots. Four columns, the same view in each column: front, back, left side, top. True orthographic projection, no perspective, all renders of a piece at identical scale and aligned, with clear empty space between them so each can be cropped out on its own.

Helmet: a full heavy helmet with a V-shaped cyan visor, two short lightning-rod fins swept back from the temples and frosted cryo coils along the jaw.
Chestplate: a thick blackened cuirass with an armored reactor behind a slatted cyan window, stepped pauldrons topped with rod fins, two frosted cryo coil cylinders on the back with a capacitor spine between them.
Leggings: heavy overlapping leg plates with cryo coil cylinders on the outer thighs, bronze knee bolts and branching cyan conduits.
Boots: massive grounded boots with a frosted coil ring at each ankle, copper grounding spikes on the heels and cyan vents on the sides.
Tier III Storm, the military generation: heavy blackened netherite-dark plates, frosted pale-blue cryo coils with ice buildup at the clamps, angular lightning-rod fins, bronze fasteners, dense cyan conduits. Palette: blackened steel #25232B, dark plum gray #443A45, cryo blue #BFE8FF, bronze #9C7446, cyan #4FE3F0.
Build each piece only from axis-aligned cuboids, roughly 8 to 25 boxes, each box clearly separable, sized for Minecraft player parts (head 8x8x8, torso 8x12x4, arm 4x12x4, leg 4x12x4), with pixel-art texture at 4 texels per Minecraft pixel. Every part that would glow (visor, conduits, cells, arc channels, lens rings) is painted flat unlit mid-gray #808080: no cyan, no glow, no bloom anywhere in the image. Include the empty square chip sockets. No watermark, no Minecraft textures.
```

#### IV Singularity: all four pieces, orthographic

`models/singularity_pieces_ortho.png` · 2048x2048, transparent PNG

Attach: `mockups/singularity_pieces.png`

```text
Orthographic modeling reference sheet of the four separate pieces of one armor set on a fully transparent background (PNG with alpha). No character, no floor, no shadows, no backdrop, no grid, no borders, no text, no labels. Four rows, one piece per row from top to bottom: helmet, chestplate, leggings, boots. Four columns, the same view in each column: front, back, left side, top. True orthographic projection, no perspective, all renders of a piece at identical scale and aligned, with clear empty space between them so each can be cropped out on its own.

Helmet: a sleek faceted helmet with a wraparound cyan visor, a purple singularity lens set in the forehead and a broken halo of three star-white shards behind the crown.
Chestplate: a faceted void-black cuirass with a large purple singularity lens in the chest held by a gold bezel and ringed by cyan arc, shard pauldrons, two folded arc-thruster nozzles on the back.
Leggings: close-fitting faceted leg armor with a small singularity lens on each knee, star-white edge lines and cyan arc channels spiraling down to the calf.
Boots: faceted void-black boots with gold ankle bezels, a purple lens on each instep and a round arc-thruster nozzle built into each heel and sole.
Tier IV Singularity, the endgame generation above netherite: near-black violet-tinted plates with pearl-white star-metal edges, faceted purple singularity lenses in gold bezels, floating-looking shard segments on short mounts, the densest cyan arc glow of all tiers. Palette: void black #15111F, violet #5B3A8C, star white #F1EEDC, gold #E8B23A, cyan #4FE3F0.
Build each piece only from axis-aligned cuboids, roughly 8 to 25 boxes, each box clearly separable, sized for Minecraft player parts (head 8x8x8, torso 8x12x4, arm 4x12x4, leg 4x12x4), with pixel-art texture at 4 texels per Minecraft pixel. Every part that would glow (visor, conduits, cells, arc channels, lens rings) is painted flat unlit mid-gray #808080: no cyan, no glow, no bloom anywhere in the image. Include the empty square chip sockets. No watermark, no Minecraft textures.
```

## 4. Effects

All grayscale on black, for additive blending and tinting to the player's arc color.


#### Hex shield hit flash

`effects/shield_hit.png` · 512x64, 8 frames of 64x64 in one row

```text
Sprite sheet of an energy shield impact, 8 equal square frames in a single horizontal row. A patch of honeycomb hexagon cells lights up from a bright impact point in the center, the lit cells ripple outward ring by ring, then break apart and fade to nothing by frame 8.
Grayscale only (white core, gray falloff) on pure black #000000, no color at all, because the game tints it. Crisp pixel art, no smooth gradients, no text, no frame borders or numbers.
```

#### Shield crack

`effects/shield_crack.png` · 384x64, 6 frames of 64x64 in one row

```text
Sprite sheet of an energy shield failing when its power runs out, 6 equal square frames in a single horizontal row. A faint honeycomb hexagon patch develops jagged fracture lines from the center, the cracks spread, cells shatter into angular shards and the shards scatter and vanish.
Grayscale only (white core, gray falloff) on pure black #000000, no color at all, because the game tints it. Crisp pixel art, no smooth gradients, no text, no frame borders or numbers.
```

#### Flight thrusters: boots

`effects/thruster_boots.png` · 256x64, 8 frames of 32x64 in one row

```text
Looping sprite sheet of a small electric arc thruster jet firing straight down from a boot sole, 8 equal tall frames of 32x64 in a single row. A compact white-hot core at the top, a tapering plasma plume below, thin forked lightning flickering around it. Frame 8 flows seamlessly back into frame 1.
Grayscale only (white core, gray falloff) on pure black #000000, no color at all, because the game tints it. Crisp pixel art, no smooth gradients, no text, no frame borders or numbers.
```

#### Flight thrusters: back

`effects/thruster_back.png` · 512x96, 8 frames of 64x96 in one row

```text
Looping sprite sheet of twin electric arc thruster jets firing downward side by side from a backpack, 8 equal frames of 64x96 in a single row. Two plasma plumes with white-hot cores, and lightning arcs jumping between the two plumes at different heights each frame. Frame 8 flows seamlessly back into frame 1.
Grayscale only (white core, gray falloff) on pure black #000000, no color at all, because the game tints it. Crisp pixel art, no smooth gradients, no text, no frame borders or numbers.
```

#### Pushback lightning ring

`effects/pushback_ring.png` · 1280x128, 10 frames of 128x128 in one row

```text
Sprite sheet of a lightning shockwave ring seen from directly above, 10 equal square frames in a single row. It starts as a tight bright ring of jagged electricity at the center, expands to the edge of the frame as a broken ring of forked bolts, thins, and dissolves into stray sparks by frame 10. The center stays empty.
Grayscale only (white core, gray falloff) on pure black #000000, no color at all, because the game tints it. Crisp pixel art, no smooth gradients, no text, no frame borders or numbers.
```

#### Last Stand burst

`effects/last_stand.png` · 1536x128, 12 frames of 128x128 in one row

```text
Sprite sheet of a large electrical last-stand explosion, 12 equal square frames in a single row. Frames 1 to 3: lightning is sucked inward to a brightening point. Frame 4: a full white flash. Frames 5 to 12: a spherical burst of thick branching lightning and hexagon shield fragments blasts outward, thins and fades to scattered sparks.
Grayscale only (white core, gray falloff) on pure black #000000, no color at all, because the game tints it. Crisp pixel art, no smooth gradients, no text, no frame borders or numbers.
```

#### Thorns zap

`effects/thorns_zap.png` · 384x32, 6 frames of 64x32 in one row

```text
Sprite sheet of a single electric zap traveling horizontally from the left edge to the right edge of the frame, 6 equal frames of 64x32 in a single row. A forked bolt extends, connects with a small spark burst at the right edge, then breaks up and fades.
Grayscale only (white core, gray falloff) on pure black #000000, no color at all, because the game tints it. Crisp pixel art, no smooth gradients, no text, no frame borders or numbers.
```

## 5. UI

Check of Barely Core's glyph list (`BarelyCore-worktrees/core-v2-neoforge-26.3/docs/GLYPHS.md`):

| Need | Glyph |
|---|---|
| Settings | `Glyph.SETTINGS` |
| Reset color | `Glyph.ACTION_RESET` |
| Energy / charge | `Glyph.ENERGY` |
| Toggle ability on/off | `Glyph.POWER` |
| Show/hide HUD | `Glyph.EYE`, `Glyph.EYE_OFF` |
| Low power | `Glyph.WARNING` |
| Helmet indicator | `Glyph.HELMET` |
| Chestplate indicator | `Glyph.SHIRT` |
| Leggings indicator | **missing**: add to Core's atlas (prompt below) |
| Boots indicator | **missing**: add to Core's atlas (prompt below) |

Everything else needs no icon art. The mockups below are layout references; the screens are drawn in code with Core.


#### Leggings glyph (for Core's atlas)

`ui/glyph_leggings.png` · 32x32

```text
Single UI glyph: a pair of armor leggings seen from the front (waistband and two legs). Pure white silhouette on a transparent background, 32x32 pixel grid scaled up to 512x512, about 3 px safe margin, simple bold shape matching a flat monochrome icon set that already has a helmet and a shirt. No shading, no color, no outline box, no text.
```

#### Boots glyph (for Core's atlas)

`ui/glyph_boots.png` · 32x32

```text
Single UI glyph: a pair of armor boots seen from the side, one slightly behind the other. Pure white silhouette on a transparent background, 32x32 pixel grid scaled up to 512x512, about 3 px safe margin, simple bold shape matching a flat monochrome icon set that already has a helmet and a shirt. No shading, no color, no outline box, no text.
```

#### Settings screen with arc color picker

`ui/settings_mockup.png` · 1600x900

```text
UI mockup of a Minecraft mod settings screen over a darkened cave background. One compact panel on the right: light gray #E6E6EE, square corners, thin amber #C8801E line along the top edge, pixel font, flat controls with amber slider handles and toggles.
Contents, top to bottom: title "Armor Settings"; a row "Arc Color" with a square preview swatch and a hex field "#4FE3F0"; a square saturation/brightness picker with a vertical hue slider beside it; a row of eight preset color swatches; a small reset icon button; toggles labeled "Shield", "Night Vision", "Pushback", "Flight", "Magnet", "Step Assist", "HUD"; a slider labeled "Volume" with value 100.
To the left of the panel, a blocky player wearing dark gold-trimmed arc-tech armor with cyan glow, as a live preview.
Names and values only: no descriptions, no help text, no hints, no tips, no other text.
```

#### Color picker, tint comparison

`ui/settings_tints.png` · 2048x768

```text
The same blocky player wearing the same void-black and gold arc-tech armor, five times in a row, identical pose and lighting. Only the color of the glowing parts (visor, conduits, chest lens ring) changes: cyan #4FE3F0, magenta #E04FF0, lime #8CF04F, amber #F0A52E, red #F0453B. All non-glowing material is pixel-identical across the five. Voxel Minecraft-mod style, flat dark navy background, no text.
```

#### HUD shield bar

`ui/hud_shield.png` · 1920x1080

```text
In-game HUD mockup for a Minecraft mod, first-person view in a dim cave. Vanilla-like layout with original art: hotbar at the bottom center, and directly above the health row a slim segmented energy shield bar made of small hexagon cells in a dark metal frame, cyan when charged, with a small lightning-bolt icon at its left end. Show three states as three stacked close-up insets on the right side of the image: full, about one third left, and empty with cracked dark hex cells. Pixel art, no words, no percentages, no tooltips, no hint text.
```

#### HUD four charge indicators

`ui/hud_charges.png` · 1024x1024

```text
HUD widget mockup for a Minecraft mod on a flat dark background: four small square slots stacked vertically, each with a white pixel icon (helmet, chestplate, leggings, boots from top to bottom) in a dark gunmetal frame and a thin vertical charge meter on its right edge filled cyan. Show four columns side by side for four states: all full, mixed levels, low (meters short and amber), empty (meters dark, icons dimmed). Crisp pixel art, no words, no numbers, no hint text.
```

## 6. Sound effects (ElevenLabs)

Paste into ElevenLabs Sound Effects and set the duration shown. Prompt influence around 0.5 to 0.7. Export, then convert to mono `.ogg` (Minecraft only positions mono sounds).


#### Shield hit

`sounds/shield_hit.ogg` · 0.6 s

```text
Short sci-fi energy shield impact: a tight electric zap on a glassy force field, bright crystalline ping with a low thump, fast decay. Dry, punchy, no music, no voice.
```

#### Shield break

`sounds/shield_break.ogg` · 1.4 s

```text
Sci-fi force field shattering: sharp electric crack, glass-like energy shards breaking apart, then a descending power-down whine and a few dying sparks. Dry, no music, no voice.
```

#### Pushback

`sounds/pushback.ogg` · 1.2 s

```text
Electric shockwave bursting outward from armor: quick capacitor snap, deep whoomp, crackling lightning spreading away in a ring, short sizzling tail. No music, no voice.
```

#### Flight start

`sounds/flight_start.ogg` · 1.3 s

```text
Electric jet thrusters igniting: two quick arcing clicks, a rising turbine-like electrical whine, then a firm plasma whoosh as they catch. No music, no voice.
```

#### Flight loop

`sounds/flight_loop.ogg` · 4 s, Loop on

```text
Steady hum of small electric plasma thrusters in flight: soft airy jet noise, low electrical drone, light constant crackle. Even volume, no changes in pitch, no start or end, seamless loop. No music, no voice.
```

#### Flight stop

`sounds/flight_stop.ogg` · 1.0 s

```text
Electric plasma thrusters shutting down: jet noise falls away, descending electrical whine, two soft spark ticks at the end. No music, no voice.
```

#### Low power

`sounds/low_power.ogg` · 0.9 s

```text
Low battery warning from powered armor: two soft descending electronic tones with a faint capacitor sputter. Subtle, not alarming, not harsh. No music, no voice.
```

#### Last Stand

`sounds/last_stand.ogg` · 3 s

```text
Powered armor emergency overload: half a second of rising electrical charge sucking inward, then a huge thunderclap blast with branching lightning and a deep sub boom, long crackling tail. Heroic and heavy. No music, no voice.
```

#### Equip: Spark

`sounds/equip_spark.ogg` · 0.8 s

```text
Putting on light iron powered armor: riveted metal plates clanking into place, a buckle snap and a small electric tick as it powers on. Close, dry, no music, no voice.
```

#### Equip: Arc

`sounds/equip_arc.ogg` · 0.9 s

```text
Putting on engineered powered armor: clean metal latch clicks, a short servo whir and a bright electric power-on chirp. Close, dry, no music, no voice.
```

#### Equip: Storm

`sounds/equip_storm.ogg` · 1.1 s

```text
Putting on heavy military powered armor: deep metal locks slamming shut, hydraulic hiss, icy crackle from cooling coils and a low electric power-on hum. No music, no voice.
```

#### Equip: Singularity

`sounds/equip_singularity.ogg` · 1.4 s

```text
Putting on advanced energy armor: magnetic plates snapping together in quick sequence, a rising resonant hum with a shimmering otherworldly tone and a final clean arc snap. No music, no voice.
```

#### Thorns zap

`sounds/thorns_zap.ogg` · 0.5 s

```text
One short sharp electric zap arcing from armor to a nearby creature, a snap and a brief sizzle. Dry, no music, no voice.
```

## 7. Branding


#### Mod icon

`branding/icon_1024.png` · 1024x1024

```text
Square app-style icon for a Minecraft mod: the helmet and chestplate of void-black and gold powered arc-tech armor, three-quarter view, a purple lens in the chest ringed with cyan electricity, cyan visor glowing, two small lightning arcs crawling over the shoulders. The armor fills about 80% of the frame, centered, readable at 64x64. Inside a thin indigo #3A3258 square frame with notched pixel corners. No text.
Look: deep navy-black background #171526 with a faint square grid, subtle glow, Minecraft-mod voxel render with crisp pixel-art texturing, matching a sibling mod whose art is a gunmetal and copper electric laser drill. Original art only, no Minecraft textures or logos, no watermark.
```

#### CurseForge banner

`branding/banner.png` · 1600x300

```text
Wide banner for a Minecraft mod, 16:3. Left: a square framed icon of powered arc-tech armor. Middle: the title "ARC ARMOR" in big chunky pixel capitals with a cyan-to-ice gradient and a hard dark drop shadow, and under it in a clean light sans-serif: "Powered armor with an energy shield. Charge it, upgrade it." Right: four blocky figures in a tight row wearing four tiers of the armor, from riveted iron and copper, to gunmetal and gold, to blackened steel with frosted coils, to void-black with purple lenses, all with cyan glow. Spell the text exactly. No other text.
Look: deep navy-black background #171526 with a faint square grid, subtle glow, Minecraft-mod voxel render with crisp pixel-art texturing, matching a sibling mod whose art is a gunmetal and copper electric laser drill. Original art only, no Minecraft textures or logos, no watermark.
```

#### GitHub social preview

`branding/social.png` · 1280x640

```text
Social preview image for a Minecraft mod: the title "ARC ARMOR" in big chunky cyan pixel capitals on the left, and on the right one blocky player in void-black and gold powered armor hovering on cyan arc thrusters. Spell the title exactly. No other text.
Look: deep navy-black background #171526 with a faint square grid, subtle glow, Minecraft-mod voxel render with crisp pixel-art texturing, matching a sibling mod whose art is a gunmetal and copper electric laser drill. Original art only, no Minecraft textures or logos, no watermark.
```

#### Gallery card: Four tiers

`branding/card_tiers.png` · 1600x900

Concept version. For the CurseForge gallery itself, in-game shots through Diorama will match the Arc Driller gallery better.

```text
Gallery card for a Minecraft mod, 16:9. Scene: four blocky players standing in a row on a dark stone platform, each wearing a full set of one tier: riveted iron and copper; gunmetal, gold and copper coils; blackened steel with frosted cryo coils; void-black with purple lenses and star-white shards. All glow cyan. A header strip along the top holds the title "FOUR TIERS" in chunky cyan pixel capitals; the scene fills the rest inside a thin indigo border. Spell the title exactly. No other text.
Look: deep navy-black background #171526 with a faint square grid, subtle glow, Minecraft-mod voxel render with crisp pixel-art texturing, matching a sibling mod whose art is a gunmetal and copper electric laser drill. Original art only, no Minecraft textures or logos, no watermark.
```

#### Gallery card: Energy shield

`branding/card_shield.png` · 1600x900

Concept version. For the CurseForge gallery itself, in-game shots through Diorama will match the Arc Driller gallery better.

```text
Gallery card for a Minecraft mod, 16:9. Scene: a player in gunmetal and gold powered armor in a cave being hit by an arrow, a patch of glowing cyan hexagon shield cells flashing on the side of the impact. A header strip along the top holds the title "ENERGY SHIELD" in chunky cyan pixel capitals; the scene fills the rest inside a thin indigo border. Spell the title exactly. No other text.
Look: deep navy-black background #171526 with a faint square grid, subtle glow, Minecraft-mod voxel render with crisp pixel-art texturing, matching a sibling mod whose art is a gunmetal and copper electric laser drill. Original art only, no Minecraft textures or logos, no watermark.
```

#### Gallery card: Chips

`branding/card_chips.png` · 1600x900

Concept version. For the CurseForge gallery itself, in-game shots through Diorama will match the Arc Driller gallery better.

```text
Gallery card for a Minecraft mod, 16:9. Scene: close view of a powered chestplate on a workbench with glowing microchips seated in its sockets and several more chips with colored symbols laid out beside it. A header strip along the top holds the title "UPGRADE CHIPS" in chunky cyan pixel capitals; the scene fills the rest inside a thin indigo border. Spell the title exactly. No other text.
Look: deep navy-black background #171526 with a faint square grid, subtle glow, Minecraft-mod voxel render with crisp pixel-art texturing, matching a sibling mod whose art is a gunmetal and copper electric laser drill. Original art only, no Minecraft textures or logos, no watermark.
```

#### Gallery card: Flight

`branding/card_flight.png` · 1600x900

Concept version. For the CurseForge gallery itself, in-game shots through Diorama will match the Arc Driller gallery better.

```text
Gallery card for a Minecraft mod, 16:9. Scene: a player in void-black Singularity armor flying over a mountain range at dusk, cyan arc thrusters firing from the boots and back. A header strip along the top holds the title "FLIGHT" in chunky cyan pixel capitals; the scene fills the rest inside a thin indigo border. Spell the title exactly. No other text.
Look: deep navy-black background #171526 with a faint square grid, subtle glow, Minecraft-mod voxel render with crisp pixel-art texturing, matching a sibling mod whose art is a gunmetal and copper electric laser drill. Original art only, no Minecraft textures or logos, no watermark.
```

#### Gallery card: Pushback

`branding/card_pushback.png` · 1600x900

Concept version. For the CurseForge gallery itself, in-game shots through Diorama will match the Arc Driller gallery better.

```text
Gallery card for a Minecraft mod, 16:9. Scene: a player in blackened storm armor at night surrounded by blocky hostile mobs of original design, an expanding ring of cyan lightning knocking them off their feet. A header strip along the top holds the title "PUSHBACK" in chunky cyan pixel capitals; the scene fills the rest inside a thin indigo border. Spell the title exactly. No other text.
Look: deep navy-black background #171526 with a faint square grid, subtle glow, Minecraft-mod voxel render with crisp pixel-art texturing, matching a sibling mod whose art is a gunmetal and copper electric laser drill. Original art only, no Minecraft textures or logos, no watermark.
```

#### Gallery card: Last Stand

`branding/card_last_stand.png` · 1600x900

Concept version. For the CurseForge gallery itself, in-game shots through Diorama will match the Arc Driller gallery better.

```text
Gallery card for a Minecraft mod, 16:9. Scene: a kneeling player in blackened storm armor at the center of a huge spherical burst of cyan lightning and shattering hexagon fragments. A header strip along the top holds the title "LAST STAND" in chunky cyan pixel capitals; the scene fills the rest inside a thin indigo border. Spell the title exactly. No other text.
Look: deep navy-black background #171526 with a faint square grid, subtle glow, Minecraft-mod voxel render with crisp pixel-art texturing, matching a sibling mod whose art is a gunmetal and copper electric laser drill. Original art only, no Minecraft textures or logos, no watermark.
```

#### Gallery card: Arc colors

`branding/card_colors.png` · 1600x900

Concept version. For the CurseForge gallery itself, in-game shots through Diorama will match the Arc Driller gallery better.

```text
Gallery card for a Minecraft mod, 16:9. Scene: five players in the same void-black armor in a row, identical except for the color of the glow: cyan, magenta, lime, amber and red. A header strip along the top holds the title "YOUR COLOR" in chunky cyan pixel capitals; the scene fills the rest inside a thin indigo border. Spell the title exactly. No other text.
Look: deep navy-black background #171526 with a faint square grid, subtle glow, Minecraft-mod voxel render with crisp pixel-art texturing, matching a sibling mod whose art is a gunmetal and copper electric laser drill. Original art only, no Minecraft textures or logos, no watermark.
```
