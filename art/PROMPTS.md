# Arc Armor: generation prompts

Copy a whole code block and paste it. Every prompt is self-contained. File names are where the result goes, relative to `art/`.

**Order that gives the most consistent results**

1. Generate the four full-set mockups (1.1) first and pick the ones you like.
2. Attach the winning full-set image as a reference for that tier's piece mockups (1.2), model reference sheets (3) and icons (2.1).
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

### 1.2 Individual pieces


#### I Spark: helmet

`mockups/spark_helmet.png` · 1536x1024

```text
Product concept render of a single piece of armor, helmet only, no character wearing it, nothing else in frame. Three views of the same piece side by side at the same scale: front, back, three-quarter. Flat dark navy background #171526, soft studio light.

The piece: an open-face iron cap with a riveted brow band, a single copper coil on the left temple and one small cyan lamp on the brow.
Tier I Spark, the homemade first generation: riveted brushed-iron plates over a charcoal padded undersuit, exposed copper wire runs and small open copper coils, bolted-on brackets, few glow points (one small cyan cell per piece). Sparse, chunky, workshop-built. Palette: iron gray #9AA0A8, copper #C0673B, charcoal #2B2D33, cyan #4FE3F0.
Include one or two small empty square chip sockets with metal pin contacts, built into the plating where upgrade microchips plug in.

Style: Minecraft-mod voxel armor, built only from boxes and thin cuboids that could be a Minecraft block model, crisp low-resolution pixel-art texturing (about 2 texels per Minecraft pixel), hand-shaded, hard edges, no smooth curves. Industrial arc-tech look shared with a handheld electric laser drill: dark gunmetal plates, ribbed copper coils, brass or gold trim, rivets, vents, small glass windows, glowing cyan (#4FE3F0) arc elements. Original design only: no Minecraft textures, no existing game or film armor, no logos, no text, no watermark.
```

#### I Spark: chestplate

`mockups/spark_chestplate.png` · 1536x1024

```text
Product concept render of a single piece of armor, chestplate only, no character wearing it, nothing else in frame. Three views of the same piece side by side at the same scale: front, back, three-quarter. Flat dark navy background #171526, soft studio light.

The piece: an iron breastplate with a round copper coil set in the sternum around a small cyan cell, leather-like straps, square iron shoulder caps, a flat battery box on the back.
Tier I Spark, the homemade first generation: riveted brushed-iron plates over a charcoal padded undersuit, exposed copper wire runs and small open copper coils, bolted-on brackets, few glow points (one small cyan cell per piece). Sparse, chunky, workshop-built. Palette: iron gray #9AA0A8, copper #C0673B, charcoal #2B2D33, cyan #4FE3F0.
Include one or two small empty square chip sockets with metal pin contacts, built into the plating where upgrade microchips plug in.

Style: Minecraft-mod voxel armor, built only from boxes and thin cuboids that could be a Minecraft block model, crisp low-resolution pixel-art texturing (about 2 texels per Minecraft pixel), hand-shaded, hard edges, no smooth curves. Industrial arc-tech look shared with a handheld electric laser drill: dark gunmetal plates, ribbed copper coils, brass or gold trim, rivets, vents, small glass windows, glowing cyan (#4FE3F0) arc elements. Original design only: no Minecraft textures, no existing game or film armor, no logos, no text, no watermark.
```

#### I Spark: leggings

`mockups/spark_leggings.png` · 1536x1024

```text
Product concept render of a single piece of armor, leggings only, no character wearing it, nothing else in frame. Three views of the same piece side by side at the same scale: front, back, three-quarter. Flat dark navy background #171526, soft studio light.

The piece: an iron belt with a copper buckle coil, strapped iron thigh plates and knee caps, copper wire running down the outer seam.
Tier I Spark, the homemade first generation: riveted brushed-iron plates over a charcoal padded undersuit, exposed copper wire runs and small open copper coils, bolted-on brackets, few glow points (one small cyan cell per piece). Sparse, chunky, workshop-built. Palette: iron gray #9AA0A8, copper #C0673B, charcoal #2B2D33, cyan #4FE3F0.
Include one or two small empty square chip sockets with metal pin contacts, built into the plating where upgrade microchips plug in.

Style: Minecraft-mod voxel armor, built only from boxes and thin cuboids that could be a Minecraft block model, crisp low-resolution pixel-art texturing (about 2 texels per Minecraft pixel), hand-shaded, hard edges, no smooth curves. Industrial arc-tech look shared with a handheld electric laser drill: dark gunmetal plates, ribbed copper coils, brass or gold trim, rivets, vents, small glass windows, glowing cyan (#4FE3F0) arc elements. Original design only: no Minecraft textures, no existing game or film armor, no logos, no text, no watermark.
```

#### I Spark: boots

`mockups/spark_boots.png` · 1536x1024

```text
Product concept render of a single piece of armor, boots only, no character wearing it, nothing else in frame. Three views of the same piece side by side at the same scale: front, back, three-quarter. Flat dark navy background #171526, soft studio light.

The piece: heavy iron work boots with a copper band at the ankle, toe plate and one cyan contact dot on each outer side.
Tier I Spark, the homemade first generation: riveted brushed-iron plates over a charcoal padded undersuit, exposed copper wire runs and small open copper coils, bolted-on brackets, few glow points (one small cyan cell per piece). Sparse, chunky, workshop-built. Palette: iron gray #9AA0A8, copper #C0673B, charcoal #2B2D33, cyan #4FE3F0.
Include one or two small empty square chip sockets with metal pin contacts, built into the plating where upgrade microchips plug in.

Style: Minecraft-mod voxel armor, built only from boxes and thin cuboids that could be a Minecraft block model, crisp low-resolution pixel-art texturing (about 2 texels per Minecraft pixel), hand-shaded, hard edges, no smooth curves. Industrial arc-tech look shared with a handheld electric laser drill: dark gunmetal plates, ribbed copper coils, brass or gold trim, rivets, vents, small glass windows, glowing cyan (#4FE3F0) arc elements. Original design only: no Minecraft textures, no existing game or film armor, no logos, no text, no watermark.
```

#### II Arc: helmet

`mockups/arc_helmet.png` · 1536x1024

```text
Product concept render of a single piece of armor, helmet only, no character wearing it, nothing else in frame. Three views of the same piece side by side at the same scale: front, back, three-quarter. Flat dark navy background #171526, soft studio light.

The piece: a closed helmet with a narrow horizontal cyan visor slit, gold brow trim and a ribbed copper coil drum on each ear.
Tier II Arc, the engineered generation: dark gunmetal plates with gold trim and pale diamond-blue inserts, enclosed copper coil stacks, clean conduit channels filled with cyan glow. Palette: gunmetal #3B3F48, gold #E8B23A, diamond #8FE9E2, copper #C0673B, cyan #4FE3F0.
Include one or two small empty square chip sockets with metal pin contacts, built into the plating where upgrade microchips plug in.

Style: Minecraft-mod voxel armor, built only from boxes and thin cuboids that could be a Minecraft block model, crisp low-resolution pixel-art texturing (about 2 texels per Minecraft pixel), hand-shaded, hard edges, no smooth curves. Industrial arc-tech look shared with a handheld electric laser drill: dark gunmetal plates, ribbed copper coils, brass or gold trim, rivets, vents, small glass windows, glowing cyan (#4FE3F0) arc elements. Original design only: no Minecraft textures, no existing game or film armor, no logos, no text, no watermark.
```

#### II Arc: chestplate

`mockups/arc_chestplate.png` · 1536x1024

```text
Product concept render of a single piece of armor, chestplate only, no character wearing it, nothing else in frame. Three views of the same piece side by side at the same scale: front, back, three-quarter. Flat dark navy background #171526, soft studio light.

The piece: a layered gunmetal cuirass with a diamond-glass reactor window in the chest, gold-edged pauldrons, two ribbed copper coil stacks on the back joined by a cyan conduit.
Tier II Arc, the engineered generation: dark gunmetal plates with gold trim and pale diamond-blue inserts, enclosed copper coil stacks, clean conduit channels filled with cyan glow. Palette: gunmetal #3B3F48, gold #E8B23A, diamond #8FE9E2, copper #C0673B, cyan #4FE3F0.
Include one or two small empty square chip sockets with metal pin contacts, built into the plating where upgrade microchips plug in.

Style: Minecraft-mod voxel armor, built only from boxes and thin cuboids that could be a Minecraft block model, crisp low-resolution pixel-art texturing (about 2 texels per Minecraft pixel), hand-shaded, hard edges, no smooth curves. Industrial arc-tech look shared with a handheld electric laser drill: dark gunmetal plates, ribbed copper coils, brass or gold trim, rivets, vents, small glass windows, glowing cyan (#4FE3F0) arc elements. Original design only: no Minecraft textures, no existing game or film armor, no logos, no text, no watermark.
```

#### II Arc: leggings

`mockups/arc_leggings.png` · 1536x1024

```text
Product concept render of a single piece of armor, leggings only, no character wearing it, nothing else in frame. Three views of the same piece side by side at the same scale: front, back, three-quarter. Flat dark navy background #171526, soft studio light.

The piece: segmented gunmetal leg armor with gold knee hinges, a coil pack on each hip and a continuous cyan conduit down each outer thigh.
Tier II Arc, the engineered generation: dark gunmetal plates with gold trim and pale diamond-blue inserts, enclosed copper coil stacks, clean conduit channels filled with cyan glow. Palette: gunmetal #3B3F48, gold #E8B23A, diamond #8FE9E2, copper #C0673B, cyan #4FE3F0.
Include one or two small empty square chip sockets with metal pin contacts, built into the plating where upgrade microchips plug in.

Style: Minecraft-mod voxel armor, built only from boxes and thin cuboids that could be a Minecraft block model, crisp low-resolution pixel-art texturing (about 2 texels per Minecraft pixel), hand-shaded, hard edges, no smooth curves. Industrial arc-tech look shared with a handheld electric laser drill: dark gunmetal plates, ribbed copper coils, brass or gold trim, rivets, vents, small glass windows, glowing cyan (#4FE3F0) arc elements. Original design only: no Minecraft textures, no existing game or film armor, no logos, no text, no watermark.
```

#### II Arc: boots

`mockups/arc_boots.png` · 1536x1024

```text
Product concept render of a single piece of armor, boots only, no character wearing it, nothing else in frame. Three views of the same piece side by side at the same scale: front, back, three-quarter. Flat dark navy background #171526, soft studio light.

The piece: armored gunmetal boots with gold toe caps, a ring coil around each ankle and a cyan strip along each sole.
Tier II Arc, the engineered generation: dark gunmetal plates with gold trim and pale diamond-blue inserts, enclosed copper coil stacks, clean conduit channels filled with cyan glow. Palette: gunmetal #3B3F48, gold #E8B23A, diamond #8FE9E2, copper #C0673B, cyan #4FE3F0.
Include one or two small empty square chip sockets with metal pin contacts, built into the plating where upgrade microchips plug in.

Style: Minecraft-mod voxel armor, built only from boxes and thin cuboids that could be a Minecraft block model, crisp low-resolution pixel-art texturing (about 2 texels per Minecraft pixel), hand-shaded, hard edges, no smooth curves. Industrial arc-tech look shared with a handheld electric laser drill: dark gunmetal plates, ribbed copper coils, brass or gold trim, rivets, vents, small glass windows, glowing cyan (#4FE3F0) arc elements. Original design only: no Minecraft textures, no existing game or film armor, no logos, no text, no watermark.
```

#### III Storm: helmet

`mockups/storm_helmet.png` · 1536x1024

```text
Product concept render of a single piece of armor, helmet only, no character wearing it, nothing else in frame. Three views of the same piece side by side at the same scale: front, back, three-quarter. Flat dark navy background #171526, soft studio light.

The piece: a full heavy helmet with a V-shaped cyan visor, two short lightning-rod fins swept back from the temples and frosted cryo coils along the jaw.
Tier III Storm, the military generation: heavy blackened netherite-dark plates, frosted pale-blue cryo coils with ice buildup at the clamps, angular lightning-rod fins, bronze fasteners, dense cyan conduits. Palette: blackened steel #25232B, dark plum gray #443A45, cryo blue #BFE8FF, bronze #9C7446, cyan #4FE3F0.
Include one or two small empty square chip sockets with metal pin contacts, built into the plating where upgrade microchips plug in.

Style: Minecraft-mod voxel armor, built only from boxes and thin cuboids that could be a Minecraft block model, crisp low-resolution pixel-art texturing (about 2 texels per Minecraft pixel), hand-shaded, hard edges, no smooth curves. Industrial arc-tech look shared with a handheld electric laser drill: dark gunmetal plates, ribbed copper coils, brass or gold trim, rivets, vents, small glass windows, glowing cyan (#4FE3F0) arc elements. Original design only: no Minecraft textures, no existing game or film armor, no logos, no text, no watermark.
```

#### III Storm: chestplate

`mockups/storm_chestplate.png` · 1536x1024

```text
Product concept render of a single piece of armor, chestplate only, no character wearing it, nothing else in frame. Three views of the same piece side by side at the same scale: front, back, three-quarter. Flat dark navy background #171526, soft studio light.

The piece: a thick blackened cuirass with an armored reactor behind a slatted cyan window, stepped pauldrons topped with rod fins, two frosted cryo coil cylinders on the back with a capacitor spine between them.
Tier III Storm, the military generation: heavy blackened netherite-dark plates, frosted pale-blue cryo coils with ice buildup at the clamps, angular lightning-rod fins, bronze fasteners, dense cyan conduits. Palette: blackened steel #25232B, dark plum gray #443A45, cryo blue #BFE8FF, bronze #9C7446, cyan #4FE3F0.
Include one or two small empty square chip sockets with metal pin contacts, built into the plating where upgrade microchips plug in.

Style: Minecraft-mod voxel armor, built only from boxes and thin cuboids that could be a Minecraft block model, crisp low-resolution pixel-art texturing (about 2 texels per Minecraft pixel), hand-shaded, hard edges, no smooth curves. Industrial arc-tech look shared with a handheld electric laser drill: dark gunmetal plates, ribbed copper coils, brass or gold trim, rivets, vents, small glass windows, glowing cyan (#4FE3F0) arc elements. Original design only: no Minecraft textures, no existing game or film armor, no logos, no text, no watermark.
```

#### III Storm: leggings

`mockups/storm_leggings.png` · 1536x1024

```text
Product concept render of a single piece of armor, leggings only, no character wearing it, nothing else in frame. Three views of the same piece side by side at the same scale: front, back, three-quarter. Flat dark navy background #171526, soft studio light.

The piece: heavy overlapping leg plates with cryo coil cylinders on the outer thighs, bronze knee bolts and branching cyan conduits.
Tier III Storm, the military generation: heavy blackened netherite-dark plates, frosted pale-blue cryo coils with ice buildup at the clamps, angular lightning-rod fins, bronze fasteners, dense cyan conduits. Palette: blackened steel #25232B, dark plum gray #443A45, cryo blue #BFE8FF, bronze #9C7446, cyan #4FE3F0.
Include one or two small empty square chip sockets with metal pin contacts, built into the plating where upgrade microchips plug in.

Style: Minecraft-mod voxel armor, built only from boxes and thin cuboids that could be a Minecraft block model, crisp low-resolution pixel-art texturing (about 2 texels per Minecraft pixel), hand-shaded, hard edges, no smooth curves. Industrial arc-tech look shared with a handheld electric laser drill: dark gunmetal plates, ribbed copper coils, brass or gold trim, rivets, vents, small glass windows, glowing cyan (#4FE3F0) arc elements. Original design only: no Minecraft textures, no existing game or film armor, no logos, no text, no watermark.
```

#### III Storm: boots

`mockups/storm_boots.png` · 1536x1024

```text
Product concept render of a single piece of armor, boots only, no character wearing it, nothing else in frame. Three views of the same piece side by side at the same scale: front, back, three-quarter. Flat dark navy background #171526, soft studio light.

The piece: massive grounded boots with a frosted coil ring at each ankle, copper grounding spikes on the heels and cyan vents on the sides.
Tier III Storm, the military generation: heavy blackened netherite-dark plates, frosted pale-blue cryo coils with ice buildup at the clamps, angular lightning-rod fins, bronze fasteners, dense cyan conduits. Palette: blackened steel #25232B, dark plum gray #443A45, cryo blue #BFE8FF, bronze #9C7446, cyan #4FE3F0.
Include one or two small empty square chip sockets with metal pin contacts, built into the plating where upgrade microchips plug in.

Style: Minecraft-mod voxel armor, built only from boxes and thin cuboids that could be a Minecraft block model, crisp low-resolution pixel-art texturing (about 2 texels per Minecraft pixel), hand-shaded, hard edges, no smooth curves. Industrial arc-tech look shared with a handheld electric laser drill: dark gunmetal plates, ribbed copper coils, brass or gold trim, rivets, vents, small glass windows, glowing cyan (#4FE3F0) arc elements. Original design only: no Minecraft textures, no existing game or film armor, no logos, no text, no watermark.
```

#### IV Singularity: helmet

`mockups/singularity_helmet.png` · 1536x1024

```text
Product concept render of a single piece of armor, helmet only, no character wearing it, nothing else in frame. Three views of the same piece side by side at the same scale: front, back, three-quarter. Flat dark navy background #171526, soft studio light.

The piece: a sleek faceted helmet with a wraparound cyan visor, a purple singularity lens set in the forehead and a broken halo of three star-white shards behind the crown.
Tier IV Singularity, the endgame generation above netherite: near-black violet-tinted plates with pearl-white star-metal edges, faceted purple singularity lenses in gold bezels, floating-looking shard segments on short mounts, the densest cyan arc glow of all tiers. Palette: void black #15111F, violet #5B3A8C, star white #F1EEDC, gold #E8B23A, cyan #4FE3F0.
Include one or two small empty square chip sockets with metal pin contacts, built into the plating where upgrade microchips plug in.

Style: Minecraft-mod voxel armor, built only from boxes and thin cuboids that could be a Minecraft block model, crisp low-resolution pixel-art texturing (about 2 texels per Minecraft pixel), hand-shaded, hard edges, no smooth curves. Industrial arc-tech look shared with a handheld electric laser drill: dark gunmetal plates, ribbed copper coils, brass or gold trim, rivets, vents, small glass windows, glowing cyan (#4FE3F0) arc elements. Original design only: no Minecraft textures, no existing game or film armor, no logos, no text, no watermark.
```

#### IV Singularity: chestplate

`mockups/singularity_chestplate.png` · 1536x1024

```text
Product concept render of a single piece of armor, chestplate only, no character wearing it, nothing else in frame. Three views of the same piece side by side at the same scale: front, back, three-quarter. Flat dark navy background #171526, soft studio light.

The piece: a faceted void-black cuirass with a large purple singularity lens in the chest held by a gold bezel and ringed by cyan arc, shard pauldrons, two folded arc-thruster nozzles on the back.
Tier IV Singularity, the endgame generation above netherite: near-black violet-tinted plates with pearl-white star-metal edges, faceted purple singularity lenses in gold bezels, floating-looking shard segments on short mounts, the densest cyan arc glow of all tiers. Palette: void black #15111F, violet #5B3A8C, star white #F1EEDC, gold #E8B23A, cyan #4FE3F0.
Include one or two small empty square chip sockets with metal pin contacts, built into the plating where upgrade microchips plug in.

Style: Minecraft-mod voxel armor, built only from boxes and thin cuboids that could be a Minecraft block model, crisp low-resolution pixel-art texturing (about 2 texels per Minecraft pixel), hand-shaded, hard edges, no smooth curves. Industrial arc-tech look shared with a handheld electric laser drill: dark gunmetal plates, ribbed copper coils, brass or gold trim, rivets, vents, small glass windows, glowing cyan (#4FE3F0) arc elements. Original design only: no Minecraft textures, no existing game or film armor, no logos, no text, no watermark.
```

#### IV Singularity: leggings

`mockups/singularity_leggings.png` · 1536x1024

```text
Product concept render of a single piece of armor, leggings only, no character wearing it, nothing else in frame. Three views of the same piece side by side at the same scale: front, back, three-quarter. Flat dark navy background #171526, soft studio light.

The piece: close-fitting faceted leg armor with a small singularity lens on each knee, star-white edge lines and cyan arc channels spiraling down to the calf.
Tier IV Singularity, the endgame generation above netherite: near-black violet-tinted plates with pearl-white star-metal edges, faceted purple singularity lenses in gold bezels, floating-looking shard segments on short mounts, the densest cyan arc glow of all tiers. Palette: void black #15111F, violet #5B3A8C, star white #F1EEDC, gold #E8B23A, cyan #4FE3F0.
Include one or two small empty square chip sockets with metal pin contacts, built into the plating where upgrade microchips plug in.

Style: Minecraft-mod voxel armor, built only from boxes and thin cuboids that could be a Minecraft block model, crisp low-resolution pixel-art texturing (about 2 texels per Minecraft pixel), hand-shaded, hard edges, no smooth curves. Industrial arc-tech look shared with a handheld electric laser drill: dark gunmetal plates, ribbed copper coils, brass or gold trim, rivets, vents, small glass windows, glowing cyan (#4FE3F0) arc elements. Original design only: no Minecraft textures, no existing game or film armor, no logos, no text, no watermark.
```

#### IV Singularity: boots

`mockups/singularity_boots.png` · 1536x1024

```text
Product concept render of a single piece of armor, boots only, no character wearing it, nothing else in frame. Three views of the same piece side by side at the same scale: front, back, three-quarter. Flat dark navy background #171526, soft studio light.

The piece: faceted void-black boots with gold ankle bezels, a purple lens on each instep and a round arc-thruster nozzle built into each heel and sole.
Tier IV Singularity, the endgame generation above netherite: near-black violet-tinted plates with pearl-white star-metal edges, faceted purple singularity lenses in gold bezels, floating-looking shard segments on short mounts, the densest cyan arc glow of all tiers. Palette: void black #15111F, violet #5B3A8C, star white #F1EEDC, gold #E8B23A, cyan #4FE3F0.
Include one or two small empty square chip sockets with metal pin contacts, built into the plating where upgrade microchips plug in.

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


#### I Spark: helmet

`icons/spark_helmet.png` · 16x16

```text
Minecraft-style inventory icon, pixel art, of an open-face iron cap with a riveted brow band, a single copper coil on the left temple and one small cyan lamp on the brow. Front three-quarter view, one object centered, filling about 14x14 pixels. Materials: brushed iron gray plates, copper coil accents, one cyan glow pixel cluster. Keep the silhouette readable and drop any detail that will not survive 16 pixels.
Drawn on an exact 16x16 pixel grid, scaled up to 512x512 with no smoothing. Transparent background. 1 px dark outline, top-left light, 3 to 4 shades per material, at most 16 colors, no antialiasing, no gradients, no text. Original pixel art, no Minecraft textures.
```

#### I Spark: chestplate

`icons/spark_chestplate.png` · 16x16

```text
Minecraft-style inventory icon, pixel art, of an iron breastplate with a round copper coil set in the sternum around a small cyan cell, leather-like straps, square iron shoulder caps, a flat battery box on the back. Front three-quarter view, one object centered, filling about 14x14 pixels. Materials: brushed iron gray plates, copper coil accents, one cyan glow pixel cluster. Keep the silhouette readable and drop any detail that will not survive 16 pixels.
Drawn on an exact 16x16 pixel grid, scaled up to 512x512 with no smoothing. Transparent background. 1 px dark outline, top-left light, 3 to 4 shades per material, at most 16 colors, no antialiasing, no gradients, no text. Original pixel art, no Minecraft textures.
```

#### I Spark: leggings

`icons/spark_leggings.png` · 16x16

```text
Minecraft-style inventory icon, pixel art, of an iron belt with a copper buckle coil, strapped iron thigh plates and knee caps, copper wire running down the outer seam. Front three-quarter view, one object centered, filling about 14x14 pixels. Materials: brushed iron gray plates, copper coil accents, one cyan glow pixel cluster. Keep the silhouette readable and drop any detail that will not survive 16 pixels.
Drawn on an exact 16x16 pixel grid, scaled up to 512x512 with no smoothing. Transparent background. 1 px dark outline, top-left light, 3 to 4 shades per material, at most 16 colors, no antialiasing, no gradients, no text. Original pixel art, no Minecraft textures.
```

#### I Spark: boots

`icons/spark_boots.png` · 16x16

```text
Minecraft-style inventory icon, pixel art, of heavy iron work boots with a copper band at the ankle, toe plate and one cyan contact dot on each outer side. Front three-quarter view, one object centered, filling about 14x14 pixels. Materials: brushed iron gray plates, copper coil accents, one cyan glow pixel cluster. Keep the silhouette readable and drop any detail that will not survive 16 pixels.
Drawn on an exact 16x16 pixel grid, scaled up to 512x512 with no smoothing. Transparent background. 1 px dark outline, top-left light, 3 to 4 shades per material, at most 16 colors, no antialiasing, no gradients, no text. Original pixel art, no Minecraft textures.
```

#### II Arc: helmet

`icons/arc_helmet.png` · 16x16

```text
Minecraft-style inventory icon, pixel art, of a closed helmet with a narrow horizontal cyan visor slit, gold brow trim and a ribbed copper coil drum on each ear. Front three-quarter view, one object centered, filling about 14x14 pixels. Materials: dark gunmetal plates, gold trim, ribbed copper coil, cyan conduit pixels. Keep the silhouette readable and drop any detail that will not survive 16 pixels.
Drawn on an exact 16x16 pixel grid, scaled up to 512x512 with no smoothing. Transparent background. 1 px dark outline, top-left light, 3 to 4 shades per material, at most 16 colors, no antialiasing, no gradients, no text. Original pixel art, no Minecraft textures.
```

#### II Arc: chestplate

`icons/arc_chestplate.png` · 16x16

```text
Minecraft-style inventory icon, pixel art, of a layered gunmetal cuirass with a diamond-glass reactor window in the chest, gold-edged pauldrons, two ribbed copper coil stacks on the back joined by a cyan conduit. Front three-quarter view, one object centered, filling about 14x14 pixels. Materials: dark gunmetal plates, gold trim, ribbed copper coil, cyan conduit pixels. Keep the silhouette readable and drop any detail that will not survive 16 pixels.
Drawn on an exact 16x16 pixel grid, scaled up to 512x512 with no smoothing. Transparent background. 1 px dark outline, top-left light, 3 to 4 shades per material, at most 16 colors, no antialiasing, no gradients, no text. Original pixel art, no Minecraft textures.
```

#### II Arc: leggings

`icons/arc_leggings.png` · 16x16

```text
Minecraft-style inventory icon, pixel art, of segmented gunmetal leg armor with gold knee hinges, a coil pack on each hip and a continuous cyan conduit down each outer thigh. Front three-quarter view, one object centered, filling about 14x14 pixels. Materials: dark gunmetal plates, gold trim, ribbed copper coil, cyan conduit pixels. Keep the silhouette readable and drop any detail that will not survive 16 pixels.
Drawn on an exact 16x16 pixel grid, scaled up to 512x512 with no smoothing. Transparent background. 1 px dark outline, top-left light, 3 to 4 shades per material, at most 16 colors, no antialiasing, no gradients, no text. Original pixel art, no Minecraft textures.
```

#### II Arc: boots

`icons/arc_boots.png` · 16x16

```text
Minecraft-style inventory icon, pixel art, of armored gunmetal boots with gold toe caps, a ring coil around each ankle and a cyan strip along each sole. Front three-quarter view, one object centered, filling about 14x14 pixels. Materials: dark gunmetal plates, gold trim, ribbed copper coil, cyan conduit pixels. Keep the silhouette readable and drop any detail that will not survive 16 pixels.
Drawn on an exact 16x16 pixel grid, scaled up to 512x512 with no smoothing. Transparent background. 1 px dark outline, top-left light, 3 to 4 shades per material, at most 16 colors, no antialiasing, no gradients, no text. Original pixel art, no Minecraft textures.
```

#### III Storm: helmet

`icons/storm_helmet.png` · 16x16

```text
Minecraft-style inventory icon, pixel art, of a full heavy helmet with a V-shaped cyan visor, two short lightning-rod fins swept back from the temples and frosted cryo coils along the jaw. Front three-quarter view, one object centered, filling about 14x14 pixels. Materials: blackened steel plates, frosted pale-blue cryo coils, bronze bolts, cyan conduit pixels. Keep the silhouette readable and drop any detail that will not survive 16 pixels.
Drawn on an exact 16x16 pixel grid, scaled up to 512x512 with no smoothing. Transparent background. 1 px dark outline, top-left light, 3 to 4 shades per material, at most 16 colors, no antialiasing, no gradients, no text. Original pixel art, no Minecraft textures.
```

#### III Storm: chestplate

`icons/storm_chestplate.png` · 16x16

```text
Minecraft-style inventory icon, pixel art, of a thick blackened cuirass with an armored reactor behind a slatted cyan window, stepped pauldrons topped with rod fins, two frosted cryo coil cylinders on the back with a capacitor spine between them. Front three-quarter view, one object centered, filling about 14x14 pixels. Materials: blackened steel plates, frosted pale-blue cryo coils, bronze bolts, cyan conduit pixels. Keep the silhouette readable and drop any detail that will not survive 16 pixels.
Drawn on an exact 16x16 pixel grid, scaled up to 512x512 with no smoothing. Transparent background. 1 px dark outline, top-left light, 3 to 4 shades per material, at most 16 colors, no antialiasing, no gradients, no text. Original pixel art, no Minecraft textures.
```

#### III Storm: leggings

`icons/storm_leggings.png` · 16x16

```text
Minecraft-style inventory icon, pixel art, of heavy overlapping leg plates with cryo coil cylinders on the outer thighs, bronze knee bolts and branching cyan conduits. Front three-quarter view, one object centered, filling about 14x14 pixels. Materials: blackened steel plates, frosted pale-blue cryo coils, bronze bolts, cyan conduit pixels. Keep the silhouette readable and drop any detail that will not survive 16 pixels.
Drawn on an exact 16x16 pixel grid, scaled up to 512x512 with no smoothing. Transparent background. 1 px dark outline, top-left light, 3 to 4 shades per material, at most 16 colors, no antialiasing, no gradients, no text. Original pixel art, no Minecraft textures.
```

#### III Storm: boots

`icons/storm_boots.png` · 16x16

```text
Minecraft-style inventory icon, pixel art, of massive grounded boots with a frosted coil ring at each ankle, copper grounding spikes on the heels and cyan vents on the sides. Front three-quarter view, one object centered, filling about 14x14 pixels. Materials: blackened steel plates, frosted pale-blue cryo coils, bronze bolts, cyan conduit pixels. Keep the silhouette readable and drop any detail that will not survive 16 pixels.
Drawn on an exact 16x16 pixel grid, scaled up to 512x512 with no smoothing. Transparent background. 1 px dark outline, top-left light, 3 to 4 shades per material, at most 16 colors, no antialiasing, no gradients, no text. Original pixel art, no Minecraft textures.
```

#### IV Singularity: helmet

`icons/singularity_helmet.png` · 16x16

```text
Minecraft-style inventory icon, pixel art, of a sleek faceted helmet with a wraparound cyan visor, a purple singularity lens set in the forehead and a broken halo of three star-white shards behind the crown. Front three-quarter view, one object centered, filling about 14x14 pixels. Materials: void-black violet plates, star-white edges, purple lens with gold bezel, bright cyan arc pixels. Keep the silhouette readable and drop any detail that will not survive 16 pixels.
Drawn on an exact 16x16 pixel grid, scaled up to 512x512 with no smoothing. Transparent background. 1 px dark outline, top-left light, 3 to 4 shades per material, at most 16 colors, no antialiasing, no gradients, no text. Original pixel art, no Minecraft textures.
```

#### IV Singularity: chestplate

`icons/singularity_chestplate.png` · 16x16

```text
Minecraft-style inventory icon, pixel art, of a faceted void-black cuirass with a large purple singularity lens in the chest held by a gold bezel and ringed by cyan arc, shard pauldrons, two folded arc-thruster nozzles on the back. Front three-quarter view, one object centered, filling about 14x14 pixels. Materials: void-black violet plates, star-white edges, purple lens with gold bezel, bright cyan arc pixels. Keep the silhouette readable and drop any detail that will not survive 16 pixels.
Drawn on an exact 16x16 pixel grid, scaled up to 512x512 with no smoothing. Transparent background. 1 px dark outline, top-left light, 3 to 4 shades per material, at most 16 colors, no antialiasing, no gradients, no text. Original pixel art, no Minecraft textures.
```

#### IV Singularity: leggings

`icons/singularity_leggings.png` · 16x16

```text
Minecraft-style inventory icon, pixel art, of close-fitting faceted leg armor with a small singularity lens on each knee, star-white edge lines and cyan arc channels spiraling down to the calf. Front three-quarter view, one object centered, filling about 14x14 pixels. Materials: void-black violet plates, star-white edges, purple lens with gold bezel, bright cyan arc pixels. Keep the silhouette readable and drop any detail that will not survive 16 pixels.
Drawn on an exact 16x16 pixel grid, scaled up to 512x512 with no smoothing. Transparent background. 1 px dark outline, top-left light, 3 to 4 shades per material, at most 16 colors, no antialiasing, no gradients, no text. Original pixel art, no Minecraft textures.
```

#### IV Singularity: boots

`icons/singularity_boots.png` · 16x16

```text
Minecraft-style inventory icon, pixel art, of faceted void-black boots with gold ankle bezels, a purple lens on each instep and a round arc-thruster nozzle built into each heel and sole. Front three-quarter view, one object centered, filling about 14x14 pixels. Materials: void-black violet plates, star-white edges, purple lens with gold bezel, bright cyan arc pixels. Keep the silhouette readable and drop any detail that will not survive 16 pixels.
Drawn on an exact 16x16 pixel grid, scaled up to 512x512 with no smoothing. Transparent background. 1 px dark outline, top-left light, 3 to 4 shades per material, at most 16 colors, no antialiasing, no gradients, no text. Original pixel art, no Minecraft textures.
```

### 2.2 Chips (22)

Speed, Capacity and Efficiency already have chip icons in Arc Driller. Skip those three if the armor reuses the same items.


#### Any piece: Protection

`icons/chip_protection.png` · 16x16

```text
Minecraft-style inventory icon, pixel art: a square upgrade microchip seen straight on. Charcoal chip body about 10x10 pixels, light steel-gray pins sticking out 2 pixels from all four sides, a darker inset face in the middle. On the face: a steel-blue heater shield, drawn in about 6x6 pixels with strong contrast.
Drawn on an exact 16x16 pixel grid, scaled up to 512x512 with no smoothing. Transparent background. 1 px dark outline, top-left light, 3 to 4 shades per material, at most 16 colors, no antialiasing, no gradients, no text. Original pixel art, no Minecraft textures.
```

#### Any piece: Fire Protection

`icons/chip_fire_protection.png` · 16x16

```text
Minecraft-style inventory icon, pixel art: a square upgrade microchip seen straight on. Charcoal chip body about 10x10 pixels, light steel-gray pins sticking out 2 pixels from all four sides, a darker inset face in the middle. On the face: a small shield with an orange flame on it, drawn in about 6x6 pixels with strong contrast.
Drawn on an exact 16x16 pixel grid, scaled up to 512x512 with no smoothing. Transparent background. 1 px dark outline, top-left light, 3 to 4 shades per material, at most 16 colors, no antialiasing, no gradients, no text. Original pixel art, no Minecraft textures.
```

#### Any piece: Blast Protection

`icons/chip_blast_protection.png` · 16x16

```text
Minecraft-style inventory icon, pixel art: a square upgrade microchip seen straight on. Charcoal chip body about 10x10 pixels, light steel-gray pins sticking out 2 pixels from all four sides, a darker inset face in the middle. On the face: a small shield with a red and yellow explosion burst on it, drawn in about 6x6 pixels with strong contrast.
Drawn on an exact 16x16 pixel grid, scaled up to 512x512 with no smoothing. Transparent background. 1 px dark outline, top-left light, 3 to 4 shades per material, at most 16 colors, no antialiasing, no gradients, no text. Original pixel art, no Minecraft textures.
```

#### Any piece: Projectile Protection

`icons/chip_projectile_protection.png` · 16x16

```text
Minecraft-style inventory icon, pixel art: a square upgrade microchip seen straight on. Charcoal chip body about 10x10 pixels, light steel-gray pins sticking out 2 pixels from all four sides, a darker inset face in the middle. On the face: a small shield with an arrow bouncing off it, drawn in about 6x6 pixels with strong contrast.
Drawn on an exact 16x16 pixel grid, scaled up to 512x512 with no smoothing. Transparent background. 1 px dark outline, top-left light, 3 to 4 shades per material, at most 16 colors, no antialiasing, no gradients, no text. Original pixel art, no Minecraft textures.
```

#### Any piece: Capacity

`icons/chip_capacity.png` · 16x16

```text
Minecraft-style inventory icon, pixel art: a square upgrade microchip seen straight on. Charcoal chip body about 10x10 pixels, light steel-gray pins sticking out 2 pixels from all four sides, a darker inset face in the middle. On the face: a blue battery with charge bars, drawn in about 6x6 pixels with strong contrast.
Drawn on an exact 16x16 pixel grid, scaled up to 512x512 with no smoothing. Transparent background. 1 px dark outline, top-left light, 3 to 4 shades per material, at most 16 colors, no antialiasing, no gradients, no text. Original pixel art, no Minecraft textures.
```

#### Any piece: Efficiency

`icons/chip_efficiency.png` · 16x16

```text
Minecraft-style inventory icon, pixel art: a square upgrade microchip seen straight on. Charcoal chip body about 10x10 pixels, light steel-gray pins sticking out 2 pixels from all four sides, a darker inset face in the middle. On the face: a green leaf, drawn in about 6x6 pixels with strong contrast.
Drawn on an exact 16x16 pixel grid, scaled up to 512x512 with no smoothing. Transparent background. 1 px dark outline, top-left light, 3 to 4 shades per material, at most 16 colors, no antialiasing, no gradients, no text. Original pixel art, no Minecraft textures.
```

#### Helmet: Respiration

`icons/chip_respiration.png` · 16x16

```text
Minecraft-style inventory icon, pixel art: a square upgrade microchip seen straight on. Charcoal chip body about 10x10 pixels, light steel-gray pins sticking out 2 pixels from all four sides, a darker inset face in the middle. On the face: three rising light-blue air bubbles, drawn in about 6x6 pixels with strong contrast.
Drawn on an exact 16x16 pixel grid, scaled up to 512x512 with no smoothing. Transparent background. 1 px dark outline, top-left light, 3 to 4 shades per material, at most 16 colors, no antialiasing, no gradients, no text. Original pixel art, no Minecraft textures.
```

#### Helmet: Aqua Affinity

`icons/chip_aqua_affinity.png` · 16x16

```text
Minecraft-style inventory icon, pixel art: a square upgrade microchip seen straight on. Charcoal chip body about 10x10 pixels, light steel-gray pins sticking out 2 pixels from all four sides, a darker inset face in the middle. On the face: a deep blue water drop with a small white pickaxe head inside, drawn in about 6x6 pixels with strong contrast.
Drawn on an exact 16x16 pixel grid, scaled up to 512x512 with no smoothing. Transparent background. 1 px dark outline, top-left light, 3 to 4 shades per material, at most 16 colors, no antialiasing, no gradients, no text. Original pixel art, no Minecraft textures.
```

#### Helmet: Night Vision

`icons/chip_night_vision.png` · 16x16

```text
Minecraft-style inventory icon, pixel art: a square upgrade microchip seen straight on. Charcoal chip body about 10x10 pixels, light steel-gray pins sticking out 2 pixels from all four sides, a darker inset face in the middle. On the face: an open eye with a lime-green iris, drawn in about 6x6 pixels with strong contrast.
Drawn on an exact 16x16 pixel grid, scaled up to 512x512 with no smoothing. Transparent background. 1 px dark outline, top-left light, 3 to 4 shades per material, at most 16 colors, no antialiasing, no gradients, no text. Original pixel art, no Minecraft textures.
```

#### Chestplate: Thorns

`icons/chip_thorns.png` · 16x16

```text
Minecraft-style inventory icon, pixel art: a square upgrade microchip seen straight on. Charcoal chip body about 10x10 pixels, gold pins and a thin gold border sticking out 2 pixels from all four sides, a darker inset face in the middle. On the face: a cyan lightning bolt splitting into three outward spikes, drawn in about 6x6 pixels with strong contrast.
Drawn on an exact 16x16 pixel grid, scaled up to 512x512 with no smoothing. Transparent background. 1 px dark outline, top-left light, 3 to 4 shades per material, at most 16 colors, no antialiasing, no gradients, no text. Original pixel art, no Minecraft textures.
```

#### Chestplate: Pushback

`icons/chip_pushback.png` · 16x16

```text
Minecraft-style inventory icon, pixel art: a square upgrade microchip seen straight on. Charcoal chip body about 10x10 pixels, gold pins and a thin gold border sticking out 2 pixels from all four sides, a darker inset face in the middle. On the face: a cyan ring with four small arrows pointing outward, drawn in about 6x6 pixels with strong contrast.
Drawn on an exact 16x16 pixel grid, scaled up to 512x512 with no smoothing. Transparent background. 1 px dark outline, top-left light, 3 to 4 shades per material, at most 16 colors, no antialiasing, no gradients, no text. Original pixel art, no Minecraft textures.
```

#### Chestplate: Flight

`icons/chip_flight.png` · 16x16

```text
Minecraft-style inventory icon, pixel art: a square upgrade microchip seen straight on. Charcoal chip body about 10x10 pixels, gold pins and a thin gold border sticking out 2 pixels from all four sides, a darker inset face in the middle. On the face: a pair of white wings over a cyan thruster flame, drawn in about 6x6 pixels with strong contrast.
Drawn on an exact 16x16 pixel grid, scaled up to 512x512 with no smoothing. Transparent background. 1 px dark outline, top-left light, 3 to 4 shades per material, at most 16 colors, no antialiasing, no gradients, no text. Original pixel art, no Minecraft textures.
```

#### Chestplate: Last Stand

`icons/chip_last_stand.png` · 16x16

```text
Minecraft-style inventory icon, pixel art: a square upgrade microchip seen straight on. Charcoal chip body about 10x10 pixels, gold pins and a thin gold border sticking out 2 pixels from all four sides, a darker inset face in the middle. On the face: a red heart cracked by a cyan lightning bolt, drawn in about 6x6 pixels with strong contrast.
Drawn on an exact 16x16 pixel grid, scaled up to 512x512 with no smoothing. Transparent background. 1 px dark outline, top-left light, 3 to 4 shades per material, at most 16 colors, no antialiasing, no gradients, no text. Original pixel art, no Minecraft textures.
```

#### Leggings: Swift Sneak

`icons/chip_swift_sneak.png` · 16x16

```text
Minecraft-style inventory icon, pixel art: a square upgrade microchip seen straight on. Charcoal chip body about 10x10 pixels, light steel-gray pins sticking out 2 pixels from all four sides, a darker inset face in the middle. On the face: a dark teal crouching footprint with two motion lines, drawn in about 6x6 pixels with strong contrast.
Drawn on an exact 16x16 pixel grid, scaled up to 512x512 with no smoothing. Transparent background. 1 px dark outline, top-left light, 3 to 4 shades per material, at most 16 colors, no antialiasing, no gradients, no text. Original pixel art, no Minecraft textures.
```

#### Leggings: Speed

`icons/chip_speed.png` · 16x16

```text
Minecraft-style inventory icon, pixel art: a square upgrade microchip seen straight on. Charcoal chip body about 10x10 pixels, gold pins and a thin gold border sticking out 2 pixels from all four sides, a darker inset face in the middle. On the face: a gold double chevron pointing right, drawn in about 6x6 pixels with strong contrast.
Drawn on an exact 16x16 pixel grid, scaled up to 512x512 with no smoothing. Transparent background. 1 px dark outline, top-left light, 3 to 4 shades per material, at most 16 colors, no antialiasing, no gradients, no text. Original pixel art, no Minecraft textures.
```

#### Leggings: Step Assist

`icons/chip_step_assist.png` · 16x16

```text
Minecraft-style inventory icon, pixel art: a square upgrade microchip seen straight on. Charcoal chip body about 10x10 pixels, light steel-gray pins sticking out 2 pixels from all four sides, a darker inset face in the middle. On the face: three ascending stair steps with a cyan up arrow, drawn in about 6x6 pixels with strong contrast.
Drawn on an exact 16x16 pixel grid, scaled up to 512x512 with no smoothing. Transparent background. 1 px dark outline, top-left light, 3 to 4 shades per material, at most 16 colors, no antialiasing, no gradients, no text. Original pixel art, no Minecraft textures.
```

#### Leggings: Magnet

`icons/chip_magnet.png` · 16x16

```text
Minecraft-style inventory icon, pixel art: a square upgrade microchip seen straight on. Charcoal chip body about 10x10 pixels, light steel-gray pins sticking out 2 pixels from all four sides, a darker inset face in the middle. On the face: a red horseshoe magnet with steel tips, drawn in about 6x6 pixels with strong contrast.
Drawn on an exact 16x16 pixel grid, scaled up to 512x512 with no smoothing. Transparent background. 1 px dark outline, top-left light, 3 to 4 shades per material, at most 16 colors, no antialiasing, no gradients, no text. Original pixel art, no Minecraft textures.
```

#### Boots: Feather Falling

`icons/chip_feather_falling.png` · 16x16

```text
Minecraft-style inventory icon, pixel art: a square upgrade microchip seen straight on. Charcoal chip body about 10x10 pixels, light steel-gray pins sticking out 2 pixels from all four sides, a darker inset face in the middle. On the face: a white feather drifting with a small down arrow, drawn in about 6x6 pixels with strong contrast.
Drawn on an exact 16x16 pixel grid, scaled up to 512x512 with no smoothing. Transparent background. 1 px dark outline, top-left light, 3 to 4 shades per material, at most 16 colors, no antialiasing, no gradients, no text. Original pixel art, no Minecraft textures.
```

#### Boots: Depth Strider

`icons/chip_depth_strider.png` · 16x16

```text
Minecraft-style inventory icon, pixel art: a square upgrade microchip seen straight on. Charcoal chip body about 10x10 pixels, light steel-gray pins sticking out 2 pixels from all four sides, a darker inset face in the middle. On the face: a boot print over two blue waves, drawn in about 6x6 pixels with strong contrast.
Drawn on an exact 16x16 pixel grid, scaled up to 512x512 with no smoothing. Transparent background. 1 px dark outline, top-left light, 3 to 4 shades per material, at most 16 colors, no antialiasing, no gradients, no text. Original pixel art, no Minecraft textures.
```

#### Boots: Frost Walker

`icons/chip_frost_walker.png` · 16x16

```text
Minecraft-style inventory icon, pixel art: a square upgrade microchip seen straight on. Charcoal chip body about 10x10 pixels, light steel-gray pins sticking out 2 pixels from all four sides, a darker inset face in the middle. On the face: a pale ice-blue snowflake, drawn in about 6x6 pixels with strong contrast.
Drawn on an exact 16x16 pixel grid, scaled up to 512x512 with no smoothing. Transparent background. 1 px dark outline, top-left light, 3 to 4 shades per material, at most 16 colors, no antialiasing, no gradients, no text. Original pixel art, no Minecraft textures.
```

#### Boots: Soul Speed

`icons/chip_soul_speed.png` · 16x16

```text
Minecraft-style inventory icon, pixel art: a square upgrade microchip seen straight on. Charcoal chip body about 10x10 pixels, gold pins and a thin gold border sticking out 2 pixels from all four sides, a darker inset face in the middle. On the face: a teal wisp flame trailing sideways, drawn in about 6x6 pixels with strong contrast.
Drawn on an exact 16x16 pixel grid, scaled up to 512x512 with no smoothing. Transparent background. 1 px dark outline, top-left light, 3 to 4 shades per material, at most 16 colors, no antialiasing, no gradients, no text. Original pixel art, no Minecraft textures.
```

#### Boots: Jump

`icons/chip_jump.png` · 16x16

```text
Minecraft-style inventory icon, pixel art: a square upgrade microchip seen straight on. Charcoal chip body about 10x10 pixels, light steel-gray pins sticking out 2 pixels from all four sides, a darker inset face in the middle. On the face: a lime coiled spring with an up arrow, drawn in about 6x6 pixels with strong contrast.
Drawn on an exact 16x16 pixel grid, scaled up to 512x512 with no smoothing. Transparent background. 1 px dark outline, top-left light, 3 to 4 shades per material, at most 16 colors, no antialiasing, no gradients, no text. Original pixel art, no Minecraft textures.
```

### 2.3 Assembly Table parts (PROPOSALS)

None of these are decided. Copper Coil, Cryo Coil, Singularity Lens, Control Board, Power Conduit, Capacitor Bank Cell and Insulated Casing already exist in Arc Driller and need no new art.


#### Spark Plating (proposal)

`icons/part_spark_plating.png` · 16x16

```text
Minecraft-style inventory icon, pixel art: a small stack of two riveted brushed-iron armor plates with a copper wire looped across them. Three-quarter view, one object centered, filling about 14x14 pixels.
Drawn on an exact 16x16 pixel grid, scaled up to 512x512 with no smoothing. Transparent background. 1 px dark outline, top-left light, 3 to 4 shades per material, at most 16 colors, no antialiasing, no gradients, no text. Original pixel art, no Minecraft textures.
```

#### Arc Plating (proposal)

`icons/part_arc_plating.png` · 16x16

```text
Minecraft-style inventory icon, pixel art: a small stack of two dark gunmetal armor plates with gold edges and a diamond-blue inlay. Three-quarter view, one object centered, filling about 14x14 pixels.
Drawn on an exact 16x16 pixel grid, scaled up to 512x512 with no smoothing. Transparent background. 1 px dark outline, top-left light, 3 to 4 shades per material, at most 16 colors, no antialiasing, no gradients, no text. Original pixel art, no Minecraft textures.
```

#### Storm Plating (proposal)

`icons/part_storm_plating.png` · 16x16

```text
Minecraft-style inventory icon, pixel art: a small stack of two blackened steel armor plates with bronze bolts and frost on the corners. Three-quarter view, one object centered, filling about 14x14 pixels.
Drawn on an exact 16x16 pixel grid, scaled up to 512x512 with no smoothing. Transparent background. 1 px dark outline, top-left light, 3 to 4 shades per material, at most 16 colors, no antialiasing, no gradients, no text. Original pixel art, no Minecraft textures.
```

#### Singularity Plating (proposal)

`icons/part_singularity_plating.png` · 16x16

```text
Minecraft-style inventory icon, pixel art: a small stack of two faceted void-black violet armor plates with star-white edges and a cyan seam. Three-quarter view, one object centered, filling about 14x14 pixels.
Drawn on an exact 16x16 pixel grid, scaled up to 512x512 with no smoothing. Transparent background. 1 px dark outline, top-left light, 3 to 4 shades per material, at most 16 colors, no antialiasing, no gradients, no text. Original pixel art, no Minecraft textures.
```

#### Insulated Liner (proposal)

`icons/part_insulated_liner.png` · 16x16

```text
Minecraft-style inventory icon, pixel art: a folded square of charcoal quilted padding with a copper thread grid. Three-quarter view, one object centered, filling about 14x14 pixels.
Drawn on an exact 16x16 pixel grid, scaled up to 512x512 with no smoothing. Transparent background. 1 px dark outline, top-left light, 3 to 4 shades per material, at most 16 colors, no antialiasing, no gradients, no text. Original pixel art, no Minecraft textures.
```

#### Shield Emitter (proposal)

`icons/part_shield_emitter.png` · 16x16

```text
Minecraft-style inventory icon, pixel art: a flat hexagonal emitter puck in gunmetal with a glowing cyan hex lens in the center. Three-quarter view, one object centered, filling about 14x14 pixels.
Drawn on an exact 16x16 pixel grid, scaled up to 512x512 with no smoothing. Transparent background. 1 px dark outline, top-left light, 3 to 4 shades per material, at most 16 colors, no antialiasing, no gradients, no text. Original pixel art, no Minecraft textures.
```

#### Servo Joint (proposal)

`icons/part_servo_joint.png` · 16x16

```text
Minecraft-style inventory icon, pixel art: a compact armor hinge: two gunmetal brackets joined by a brass gear with a copper coil. Three-quarter view, one object centered, filling about 14x14 pixels.
Drawn on an exact 16x16 pixel grid, scaled up to 512x512 with no smoothing. Transparent background. 1 px dark outline, top-left light, 3 to 4 shades per material, at most 16 colors, no antialiasing, no gradients, no text. Original pixel art, no Minecraft textures.
```

#### Visor Glass (proposal)

`icons/part_visor_glass.png` · 16x16

```text
Minecraft-style inventory icon, pixel art: a narrow curved-looking strip of cyan glass in a dark metal frame. Three-quarter view, one object centered, filling about 14x14 pixels.
Drawn on an exact 16x16 pixel grid, scaled up to 512x512 with no smoothing. Transparent background. 1 px dark outline, top-left light, 3 to 4 shades per material, at most 16 colors, no antialiasing, no gradients, no text. Original pixel art, no Minecraft textures.
```

#### Thruster Nozzle (proposal)

`icons/part_thruster_nozzle.png` · 16x16

```text
Minecraft-style inventory icon, pixel art: a short gunmetal rocket nozzle with a gold collar and a cyan glow inside the mouth. Three-quarter view, one object centered, filling about 14x14 pixels.
Drawn on an exact 16x16 pixel grid, scaled up to 512x512 with no smoothing. Transparent background. 1 px dark outline, top-left light, 3 to 4 shades per material, at most 16 colors, no antialiasing, no gradients, no text. Original pixel art, no Minecraft textures.
```

## 3. Model reference sheets

The armor models are built in code like the drill, blocks and rifle (`scripts/detail_models.py`: cuboids with painted materials, `glows=True` on the lit boxes). These sheets are the reference for writing those boxes. Glow areas are flat mid-gray; the tintable emissive layer is painted by the script, so no glow mask images are needed.


#### I Spark: helmet, orthographic

`models/spark_helmet_base.png` · 2048x2048

Attach: `mockups/spark_helmet.png`

```text
Orthographic modeling reference sheet of one armor piece: an open-face iron cap with a riveted brow band, a single copper coil on the left temple and one small cyan lamp on the brow. Six views in a 3x2 grid, all at identical scale and aligned to each other: front, back, left side, right side, top, bottom. True orthographic projection, no perspective, no shadows cast on the background. A gray Minecraft player-part silhouette (head 8x8x8, torso 8x12x4, arm 4x12x4, leg 4x12x4, whichever this piece covers) is shown faintly inside the armor for scale. Faint pixel grid on a flat light gray background.

Tier I Spark, the homemade first generation: riveted brushed-iron plates over a charcoal padded undersuit, exposed copper wire runs and small open copper coils, bolted-on brackets, few glow points (one small cyan cell per piece). Sparse, chunky, workshop-built. Palette: iron gray #9AA0A8, copper #C0673B, charcoal #2B2D33, cyan #4FE3F0.
Build it only from axis-aligned cuboids, roughly 8 to 25 boxes, each box clearly separable, with pixel-art texture at 2 texels per Minecraft pixel. Every part that would glow (visor, conduits, cells, arc channels, lens rings) is painted flat unlit mid-gray #808080: no cyan, no glow, no bloom anywhere in the image. Include the empty square chip sockets. No text, no labels, no watermark, no Minecraft textures.
```

#### I Spark: chestplate, orthographic

`models/spark_chestplate_base.png` · 2048x2048

Attach: `mockups/spark_chestplate.png`

```text
Orthographic modeling reference sheet of one armor piece: an iron breastplate with a round copper coil set in the sternum around a small cyan cell, leather-like straps, square iron shoulder caps, a flat battery box on the back. Six views in a 3x2 grid, all at identical scale and aligned to each other: front, back, left side, right side, top, bottom. True orthographic projection, no perspective, no shadows cast on the background. A gray Minecraft player-part silhouette (head 8x8x8, torso 8x12x4, arm 4x12x4, leg 4x12x4, whichever this piece covers) is shown faintly inside the armor for scale. Faint pixel grid on a flat light gray background.

Tier I Spark, the homemade first generation: riveted brushed-iron plates over a charcoal padded undersuit, exposed copper wire runs and small open copper coils, bolted-on brackets, few glow points (one small cyan cell per piece). Sparse, chunky, workshop-built. Palette: iron gray #9AA0A8, copper #C0673B, charcoal #2B2D33, cyan #4FE3F0.
Build it only from axis-aligned cuboids, roughly 8 to 25 boxes, each box clearly separable, with pixel-art texture at 2 texels per Minecraft pixel. Every part that would glow (visor, conduits, cells, arc channels, lens rings) is painted flat unlit mid-gray #808080: no cyan, no glow, no bloom anywhere in the image. Include the empty square chip sockets. No text, no labels, no watermark, no Minecraft textures.
```

#### I Spark: leggings, orthographic

`models/spark_leggings_base.png` · 2048x2048

Attach: `mockups/spark_leggings.png`

```text
Orthographic modeling reference sheet of one armor piece: an iron belt with a copper buckle coil, strapped iron thigh plates and knee caps, copper wire running down the outer seam. Six views in a 3x2 grid, all at identical scale and aligned to each other: front, back, left side, right side, top, bottom. True orthographic projection, no perspective, no shadows cast on the background. A gray Minecraft player-part silhouette (head 8x8x8, torso 8x12x4, arm 4x12x4, leg 4x12x4, whichever this piece covers) is shown faintly inside the armor for scale. Faint pixel grid on a flat light gray background.

Tier I Spark, the homemade first generation: riveted brushed-iron plates over a charcoal padded undersuit, exposed copper wire runs and small open copper coils, bolted-on brackets, few glow points (one small cyan cell per piece). Sparse, chunky, workshop-built. Palette: iron gray #9AA0A8, copper #C0673B, charcoal #2B2D33, cyan #4FE3F0.
Build it only from axis-aligned cuboids, roughly 8 to 25 boxes, each box clearly separable, with pixel-art texture at 2 texels per Minecraft pixel. Every part that would glow (visor, conduits, cells, arc channels, lens rings) is painted flat unlit mid-gray #808080: no cyan, no glow, no bloom anywhere in the image. Include the empty square chip sockets. No text, no labels, no watermark, no Minecraft textures.
```

#### I Spark: boots, orthographic

`models/spark_boots_base.png` · 2048x2048

Attach: `mockups/spark_boots.png`

```text
Orthographic modeling reference sheet of one armor piece: heavy iron work boots with a copper band at the ankle, toe plate and one cyan contact dot on each outer side. Six views in a 3x2 grid, all at identical scale and aligned to each other: front, back, left side, right side, top, bottom. True orthographic projection, no perspective, no shadows cast on the background. A gray Minecraft player-part silhouette (head 8x8x8, torso 8x12x4, arm 4x12x4, leg 4x12x4, whichever this piece covers) is shown faintly inside the armor for scale. Faint pixel grid on a flat light gray background.

Tier I Spark, the homemade first generation: riveted brushed-iron plates over a charcoal padded undersuit, exposed copper wire runs and small open copper coils, bolted-on brackets, few glow points (one small cyan cell per piece). Sparse, chunky, workshop-built. Palette: iron gray #9AA0A8, copper #C0673B, charcoal #2B2D33, cyan #4FE3F0.
Build it only from axis-aligned cuboids, roughly 8 to 25 boxes, each box clearly separable, with pixel-art texture at 2 texels per Minecraft pixel. Every part that would glow (visor, conduits, cells, arc channels, lens rings) is painted flat unlit mid-gray #808080: no cyan, no glow, no bloom anywhere in the image. Include the empty square chip sockets. No text, no labels, no watermark, no Minecraft textures.
```

#### II Arc: helmet, orthographic

`models/arc_helmet_base.png` · 2048x2048

Attach: `mockups/arc_helmet.png`

```text
Orthographic modeling reference sheet of one armor piece: a closed helmet with a narrow horizontal cyan visor slit, gold brow trim and a ribbed copper coil drum on each ear. Six views in a 3x2 grid, all at identical scale and aligned to each other: front, back, left side, right side, top, bottom. True orthographic projection, no perspective, no shadows cast on the background. A gray Minecraft player-part silhouette (head 8x8x8, torso 8x12x4, arm 4x12x4, leg 4x12x4, whichever this piece covers) is shown faintly inside the armor for scale. Faint pixel grid on a flat light gray background.

Tier II Arc, the engineered generation: dark gunmetal plates with gold trim and pale diamond-blue inserts, enclosed copper coil stacks, clean conduit channels filled with cyan glow. Palette: gunmetal #3B3F48, gold #E8B23A, diamond #8FE9E2, copper #C0673B, cyan #4FE3F0.
Build it only from axis-aligned cuboids, roughly 8 to 25 boxes, each box clearly separable, with pixel-art texture at 2 texels per Minecraft pixel. Every part that would glow (visor, conduits, cells, arc channels, lens rings) is painted flat unlit mid-gray #808080: no cyan, no glow, no bloom anywhere in the image. Include the empty square chip sockets. No text, no labels, no watermark, no Minecraft textures.
```

#### II Arc: chestplate, orthographic

`models/arc_chestplate_base.png` · 2048x2048

Attach: `mockups/arc_chestplate.png`

```text
Orthographic modeling reference sheet of one armor piece: a layered gunmetal cuirass with a diamond-glass reactor window in the chest, gold-edged pauldrons, two ribbed copper coil stacks on the back joined by a cyan conduit. Six views in a 3x2 grid, all at identical scale and aligned to each other: front, back, left side, right side, top, bottom. True orthographic projection, no perspective, no shadows cast on the background. A gray Minecraft player-part silhouette (head 8x8x8, torso 8x12x4, arm 4x12x4, leg 4x12x4, whichever this piece covers) is shown faintly inside the armor for scale. Faint pixel grid on a flat light gray background.

Tier II Arc, the engineered generation: dark gunmetal plates with gold trim and pale diamond-blue inserts, enclosed copper coil stacks, clean conduit channels filled with cyan glow. Palette: gunmetal #3B3F48, gold #E8B23A, diamond #8FE9E2, copper #C0673B, cyan #4FE3F0.
Build it only from axis-aligned cuboids, roughly 8 to 25 boxes, each box clearly separable, with pixel-art texture at 2 texels per Minecraft pixel. Every part that would glow (visor, conduits, cells, arc channels, lens rings) is painted flat unlit mid-gray #808080: no cyan, no glow, no bloom anywhere in the image. Include the empty square chip sockets. No text, no labels, no watermark, no Minecraft textures.
```

#### II Arc: leggings, orthographic

`models/arc_leggings_base.png` · 2048x2048

Attach: `mockups/arc_leggings.png`

```text
Orthographic modeling reference sheet of one armor piece: segmented gunmetal leg armor with gold knee hinges, a coil pack on each hip and a continuous cyan conduit down each outer thigh. Six views in a 3x2 grid, all at identical scale and aligned to each other: front, back, left side, right side, top, bottom. True orthographic projection, no perspective, no shadows cast on the background. A gray Minecraft player-part silhouette (head 8x8x8, torso 8x12x4, arm 4x12x4, leg 4x12x4, whichever this piece covers) is shown faintly inside the armor for scale. Faint pixel grid on a flat light gray background.

Tier II Arc, the engineered generation: dark gunmetal plates with gold trim and pale diamond-blue inserts, enclosed copper coil stacks, clean conduit channels filled with cyan glow. Palette: gunmetal #3B3F48, gold #E8B23A, diamond #8FE9E2, copper #C0673B, cyan #4FE3F0.
Build it only from axis-aligned cuboids, roughly 8 to 25 boxes, each box clearly separable, with pixel-art texture at 2 texels per Minecraft pixel. Every part that would glow (visor, conduits, cells, arc channels, lens rings) is painted flat unlit mid-gray #808080: no cyan, no glow, no bloom anywhere in the image. Include the empty square chip sockets. No text, no labels, no watermark, no Minecraft textures.
```

#### II Arc: boots, orthographic

`models/arc_boots_base.png` · 2048x2048

Attach: `mockups/arc_boots.png`

```text
Orthographic modeling reference sheet of one armor piece: armored gunmetal boots with gold toe caps, a ring coil around each ankle and a cyan strip along each sole. Six views in a 3x2 grid, all at identical scale and aligned to each other: front, back, left side, right side, top, bottom. True orthographic projection, no perspective, no shadows cast on the background. A gray Minecraft player-part silhouette (head 8x8x8, torso 8x12x4, arm 4x12x4, leg 4x12x4, whichever this piece covers) is shown faintly inside the armor for scale. Faint pixel grid on a flat light gray background.

Tier II Arc, the engineered generation: dark gunmetal plates with gold trim and pale diamond-blue inserts, enclosed copper coil stacks, clean conduit channels filled with cyan glow. Palette: gunmetal #3B3F48, gold #E8B23A, diamond #8FE9E2, copper #C0673B, cyan #4FE3F0.
Build it only from axis-aligned cuboids, roughly 8 to 25 boxes, each box clearly separable, with pixel-art texture at 2 texels per Minecraft pixel. Every part that would glow (visor, conduits, cells, arc channels, lens rings) is painted flat unlit mid-gray #808080: no cyan, no glow, no bloom anywhere in the image. Include the empty square chip sockets. No text, no labels, no watermark, no Minecraft textures.
```

#### III Storm: helmet, orthographic

`models/storm_helmet_base.png` · 2048x2048

Attach: `mockups/storm_helmet.png`

```text
Orthographic modeling reference sheet of one armor piece: a full heavy helmet with a V-shaped cyan visor, two short lightning-rod fins swept back from the temples and frosted cryo coils along the jaw. Six views in a 3x2 grid, all at identical scale and aligned to each other: front, back, left side, right side, top, bottom. True orthographic projection, no perspective, no shadows cast on the background. A gray Minecraft player-part silhouette (head 8x8x8, torso 8x12x4, arm 4x12x4, leg 4x12x4, whichever this piece covers) is shown faintly inside the armor for scale. Faint pixel grid on a flat light gray background.

Tier III Storm, the military generation: heavy blackened netherite-dark plates, frosted pale-blue cryo coils with ice buildup at the clamps, angular lightning-rod fins, bronze fasteners, dense cyan conduits. Palette: blackened steel #25232B, dark plum gray #443A45, cryo blue #BFE8FF, bronze #9C7446, cyan #4FE3F0.
Build it only from axis-aligned cuboids, roughly 8 to 25 boxes, each box clearly separable, with pixel-art texture at 2 texels per Minecraft pixel. Every part that would glow (visor, conduits, cells, arc channels, lens rings) is painted flat unlit mid-gray #808080: no cyan, no glow, no bloom anywhere in the image. Include the empty square chip sockets. No text, no labels, no watermark, no Minecraft textures.
```

#### III Storm: chestplate, orthographic

`models/storm_chestplate_base.png` · 2048x2048

Attach: `mockups/storm_chestplate.png`

```text
Orthographic modeling reference sheet of one armor piece: a thick blackened cuirass with an armored reactor behind a slatted cyan window, stepped pauldrons topped with rod fins, two frosted cryo coil cylinders on the back with a capacitor spine between them. Six views in a 3x2 grid, all at identical scale and aligned to each other: front, back, left side, right side, top, bottom. True orthographic projection, no perspective, no shadows cast on the background. A gray Minecraft player-part silhouette (head 8x8x8, torso 8x12x4, arm 4x12x4, leg 4x12x4, whichever this piece covers) is shown faintly inside the armor for scale. Faint pixel grid on a flat light gray background.

Tier III Storm, the military generation: heavy blackened netherite-dark plates, frosted pale-blue cryo coils with ice buildup at the clamps, angular lightning-rod fins, bronze fasteners, dense cyan conduits. Palette: blackened steel #25232B, dark plum gray #443A45, cryo blue #BFE8FF, bronze #9C7446, cyan #4FE3F0.
Build it only from axis-aligned cuboids, roughly 8 to 25 boxes, each box clearly separable, with pixel-art texture at 2 texels per Minecraft pixel. Every part that would glow (visor, conduits, cells, arc channels, lens rings) is painted flat unlit mid-gray #808080: no cyan, no glow, no bloom anywhere in the image. Include the empty square chip sockets. No text, no labels, no watermark, no Minecraft textures.
```

#### III Storm: leggings, orthographic

`models/storm_leggings_base.png` · 2048x2048

Attach: `mockups/storm_leggings.png`

```text
Orthographic modeling reference sheet of one armor piece: heavy overlapping leg plates with cryo coil cylinders on the outer thighs, bronze knee bolts and branching cyan conduits. Six views in a 3x2 grid, all at identical scale and aligned to each other: front, back, left side, right side, top, bottom. True orthographic projection, no perspective, no shadows cast on the background. A gray Minecraft player-part silhouette (head 8x8x8, torso 8x12x4, arm 4x12x4, leg 4x12x4, whichever this piece covers) is shown faintly inside the armor for scale. Faint pixel grid on a flat light gray background.

Tier III Storm, the military generation: heavy blackened netherite-dark plates, frosted pale-blue cryo coils with ice buildup at the clamps, angular lightning-rod fins, bronze fasteners, dense cyan conduits. Palette: blackened steel #25232B, dark plum gray #443A45, cryo blue #BFE8FF, bronze #9C7446, cyan #4FE3F0.
Build it only from axis-aligned cuboids, roughly 8 to 25 boxes, each box clearly separable, with pixel-art texture at 2 texels per Minecraft pixel. Every part that would glow (visor, conduits, cells, arc channels, lens rings) is painted flat unlit mid-gray #808080: no cyan, no glow, no bloom anywhere in the image. Include the empty square chip sockets. No text, no labels, no watermark, no Minecraft textures.
```

#### III Storm: boots, orthographic

`models/storm_boots_base.png` · 2048x2048

Attach: `mockups/storm_boots.png`

```text
Orthographic modeling reference sheet of one armor piece: massive grounded boots with a frosted coil ring at each ankle, copper grounding spikes on the heels and cyan vents on the sides. Six views in a 3x2 grid, all at identical scale and aligned to each other: front, back, left side, right side, top, bottom. True orthographic projection, no perspective, no shadows cast on the background. A gray Minecraft player-part silhouette (head 8x8x8, torso 8x12x4, arm 4x12x4, leg 4x12x4, whichever this piece covers) is shown faintly inside the armor for scale. Faint pixel grid on a flat light gray background.

Tier III Storm, the military generation: heavy blackened netherite-dark plates, frosted pale-blue cryo coils with ice buildup at the clamps, angular lightning-rod fins, bronze fasteners, dense cyan conduits. Palette: blackened steel #25232B, dark plum gray #443A45, cryo blue #BFE8FF, bronze #9C7446, cyan #4FE3F0.
Build it only from axis-aligned cuboids, roughly 8 to 25 boxes, each box clearly separable, with pixel-art texture at 2 texels per Minecraft pixel. Every part that would glow (visor, conduits, cells, arc channels, lens rings) is painted flat unlit mid-gray #808080: no cyan, no glow, no bloom anywhere in the image. Include the empty square chip sockets. No text, no labels, no watermark, no Minecraft textures.
```

#### IV Singularity: helmet, orthographic

`models/singularity_helmet_base.png` · 2048x2048

Attach: `mockups/singularity_helmet.png`

```text
Orthographic modeling reference sheet of one armor piece: a sleek faceted helmet with a wraparound cyan visor, a purple singularity lens set in the forehead and a broken halo of three star-white shards behind the crown. Six views in a 3x2 grid, all at identical scale and aligned to each other: front, back, left side, right side, top, bottom. True orthographic projection, no perspective, no shadows cast on the background. A gray Minecraft player-part silhouette (head 8x8x8, torso 8x12x4, arm 4x12x4, leg 4x12x4, whichever this piece covers) is shown faintly inside the armor for scale. Faint pixel grid on a flat light gray background.

Tier IV Singularity, the endgame generation above netherite: near-black violet-tinted plates with pearl-white star-metal edges, faceted purple singularity lenses in gold bezels, floating-looking shard segments on short mounts, the densest cyan arc glow of all tiers. Palette: void black #15111F, violet #5B3A8C, star white #F1EEDC, gold #E8B23A, cyan #4FE3F0.
Build it only from axis-aligned cuboids, roughly 8 to 25 boxes, each box clearly separable, with pixel-art texture at 2 texels per Minecraft pixel. Every part that would glow (visor, conduits, cells, arc channels, lens rings) is painted flat unlit mid-gray #808080: no cyan, no glow, no bloom anywhere in the image. Include the empty square chip sockets. No text, no labels, no watermark, no Minecraft textures.
```

#### IV Singularity: chestplate, orthographic

`models/singularity_chestplate_base.png` · 2048x2048

Attach: `mockups/singularity_chestplate.png`

```text
Orthographic modeling reference sheet of one armor piece: a faceted void-black cuirass with a large purple singularity lens in the chest held by a gold bezel and ringed by cyan arc, shard pauldrons, two folded arc-thruster nozzles on the back. Six views in a 3x2 grid, all at identical scale and aligned to each other: front, back, left side, right side, top, bottom. True orthographic projection, no perspective, no shadows cast on the background. A gray Minecraft player-part silhouette (head 8x8x8, torso 8x12x4, arm 4x12x4, leg 4x12x4, whichever this piece covers) is shown faintly inside the armor for scale. Faint pixel grid on a flat light gray background.

Tier IV Singularity, the endgame generation above netherite: near-black violet-tinted plates with pearl-white star-metal edges, faceted purple singularity lenses in gold bezels, floating-looking shard segments on short mounts, the densest cyan arc glow of all tiers. Palette: void black #15111F, violet #5B3A8C, star white #F1EEDC, gold #E8B23A, cyan #4FE3F0.
Build it only from axis-aligned cuboids, roughly 8 to 25 boxes, each box clearly separable, with pixel-art texture at 2 texels per Minecraft pixel. Every part that would glow (visor, conduits, cells, arc channels, lens rings) is painted flat unlit mid-gray #808080: no cyan, no glow, no bloom anywhere in the image. Include the empty square chip sockets. No text, no labels, no watermark, no Minecraft textures.
```

#### IV Singularity: leggings, orthographic

`models/singularity_leggings_base.png` · 2048x2048

Attach: `mockups/singularity_leggings.png`

```text
Orthographic modeling reference sheet of one armor piece: close-fitting faceted leg armor with a small singularity lens on each knee, star-white edge lines and cyan arc channels spiraling down to the calf. Six views in a 3x2 grid, all at identical scale and aligned to each other: front, back, left side, right side, top, bottom. True orthographic projection, no perspective, no shadows cast on the background. A gray Minecraft player-part silhouette (head 8x8x8, torso 8x12x4, arm 4x12x4, leg 4x12x4, whichever this piece covers) is shown faintly inside the armor for scale. Faint pixel grid on a flat light gray background.

Tier IV Singularity, the endgame generation above netherite: near-black violet-tinted plates with pearl-white star-metal edges, faceted purple singularity lenses in gold bezels, floating-looking shard segments on short mounts, the densest cyan arc glow of all tiers. Palette: void black #15111F, violet #5B3A8C, star white #F1EEDC, gold #E8B23A, cyan #4FE3F0.
Build it only from axis-aligned cuboids, roughly 8 to 25 boxes, each box clearly separable, with pixel-art texture at 2 texels per Minecraft pixel. Every part that would glow (visor, conduits, cells, arc channels, lens rings) is painted flat unlit mid-gray #808080: no cyan, no glow, no bloom anywhere in the image. Include the empty square chip sockets. No text, no labels, no watermark, no Minecraft textures.
```

#### IV Singularity: boots, orthographic

`models/singularity_boots_base.png` · 2048x2048

Attach: `mockups/singularity_boots.png`

```text
Orthographic modeling reference sheet of one armor piece: faceted void-black boots with gold ankle bezels, a purple lens on each instep and a round arc-thruster nozzle built into each heel and sole. Six views in a 3x2 grid, all at identical scale and aligned to each other: front, back, left side, right side, top, bottom. True orthographic projection, no perspective, no shadows cast on the background. A gray Minecraft player-part silhouette (head 8x8x8, torso 8x12x4, arm 4x12x4, leg 4x12x4, whichever this piece covers) is shown faintly inside the armor for scale. Faint pixel grid on a flat light gray background.

Tier IV Singularity, the endgame generation above netherite: near-black violet-tinted plates with pearl-white star-metal edges, faceted purple singularity lenses in gold bezels, floating-looking shard segments on short mounts, the densest cyan arc glow of all tiers. Palette: void black #15111F, violet #5B3A8C, star white #F1EEDC, gold #E8B23A, cyan #4FE3F0.
Build it only from axis-aligned cuboids, roughly 8 to 25 boxes, each box clearly separable, with pixel-art texture at 2 texels per Minecraft pixel. Every part that would glow (visor, conduits, cells, arc channels, lens rings) is painted flat unlit mid-gray #808080: no cyan, no glow, no bloom anywhere in the image. Include the empty square chip sockets. No text, no labels, no watermark, no Minecraft textures.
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
