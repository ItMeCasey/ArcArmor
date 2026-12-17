"""Writes Arc Armor's generated resources: armor geometry and textures, item icons and models, names and recipes.

    python scripts/make_assets.py

Geometry comes from armor_models.py. Icons are cut from the local source art (art/source, not in git) and committed as
textures; without that art the existing icon files are left alone.
"""
import json
import math
import shutil
from pathlib import Path

import numpy as np
from PIL import Image

import armor_models as am

ROOT = Path(__file__).resolve().parents[1]
RES = ROOT / "version-26.3/src/main/resources"
ASSETS = RES / "assets/arcarmor"
DATA = RES / "data/arcarmor"
TEXELS = 8          # texels per Minecraft pixel
ATLAS = 1024

PARTS = ["spark_plating", "arc_plating", "storm_plating", "singularity_plating", "insulated_liner", "shield_emitter",
         "servo_joint", "visor_glass", "thruster_nozzle"]
CHIPS = {  # augment: (highest level, own ingredient, cold chip or lens chip)
    "protection": (5, "minecraft:iron_block", "cryo_coil"),
    "fire_protection": (5, "minecraft:magma_cream", "cryo_coil"),
    "blast_protection": (5, "minecraft:gunpowder", "cryo_coil"),
    "projectile_protection": (5, "minecraft:flint", "cryo_coil"),
    "respiration": (5, "minecraft:turtle_scute", "singularity_lens"),
    "aqua_affinity": (1, "minecraft:prismarine_crystals", "singularity_lens"),
    "night_vision": (1, "minecraft:golden_carrot", "singularity_lens"),
    "thorns": (5, "minecraft:cactus", "singularity_lens"),
    "pushback": (5, "minecraft:piston", "singularity_lens"),
    "flight": (5, "arcarmor:thruster_nozzle", "singularity_lens"),
    "last_stand": (1, "minecraft:totem_of_undying", "singularity_lens"),
    "swift_sneak": (5, "minecraft:echo_shard", "cryo_coil"),
    "step_assist": (2, "arcarmor:servo_joint", "cryo_coil"),
    "magnet": (5, "minecraft:lodestone", "singularity_lens"),
    "feather_falling": (5, "minecraft:feather", "cryo_coil"),
    "depth_strider": (3, "minecraft:prismarine_shard", "cryo_coil"),
    "frost_walker": (2, "minecraft:blue_ice", "cryo_coil"),
    "soul_speed": (3, "minecraft:soul_sand", "cryo_coil"),
    "jump": (5, "minecraft:rabbit_foot", "cryo_coil"),
}


def name_of(word):
    return " ".join(w.capitalize() for w in word.split("_"))


def write_json(path, value):
    path.parent.mkdir(parents=True, exist_ok=True)
    path.write_text(json.dumps(value, indent=2) + "\n", encoding="utf-8", newline="\n")


FACES = ["F", "K", "L", "R", "T", "B"]


def face_size(box, f):
    dx, dy, dz = box[1] - box[0], box[3] - box[2], box[5] - box[4]
    return {"F": (dx, dy), "K": (dx, dy), "L": (dz, dy), "R": (dz, dy), "T": (dx, dz), "B": (dx, dz)}[f]


class Atlas:
    def __init__(self):
        self.base = np.zeros((ATLAS, ATLAS, 4))
        self.glow = np.zeros((ATLAS, ATLAS, 4))
        self.cache = {}
        self.x = self.y = self.row = 0

    def place(self, w, h):
        if self.x + w + 1 > ATLAS:
            self.x, self.y, self.row = 0, self.y + self.row + 1, 0
        if self.y + h + 1 > ATLAS:
            raise SystemExit("texture atlas is full")
        at = (self.x, self.y)
        self.x += w + 1
        self.row = max(self.row, h)
        return at

    def face(self, tier, mat, U, V, icons):
        w, h = max(1, math.ceil(U * TEXELS - 1e-6)), max(1, math.ceil(V * TEXELS - 1e-6))
        key = (mat, w, h)
        if key in self.cache:
            return self.cache[key]
        x, y = self.place(w, h)
        u, v = np.meshgrid((np.arange(w) + .5) / w * U, (np.arange(h) + .5) / h * V)
        u, v = u.ravel(), v.ravel()
        UU, VV = np.full_like(u, U), np.full_like(v, V)
        out = np.ones((h, w, 4))
        if mat.startswith("icon:"):
            ic = icons[mat[5:]]
            iy = np.clip(((.14 + v / V * .72) * 32).astype(int), 0, 31)
            ix = np.clip(((.14 + u / U * .72) * 32).astype(int), 0, 31)
            px = ic[iy, ix]
            chip = am.material_color(tier, "chip")
            out[..., :3] = (px[:, :3] * px[:, 3:] + chip * (1 - px[:, 3:])).reshape(h, w, 3)
        elif mat in am.GLOW:
            rim = ((UU >= 1) & ((u < .25) | (UU - u < .25))) | ((VV >= 1) & ((v < .25) | (VV - v < .25)))
            core = (np.abs(u - U / 2) < U * .22) & (np.abs(v - V / 2) < V * .28)
            light = np.where(core, 1.0, np.where(rim, .72, .88)) * (.62 if mat == "glow_dim" else 1.0)
            g = np.ones((h, w, 4))
            g[..., :3] = light.reshape(h, w, 1)
            self.glow[y:y + h, x:x + w] = g
            out[..., 3] = 0
        else:
            tone = am.pixel_shade(u, v, UU, VV, False) if mat not in am.EMIT else np.ones_like(u)
            out[..., :3] = np.clip(am.material_color(tier, mat)[None] * tone[:, None], 0, 1).reshape(h, w, 3)
        self.base[y:y + h, x:x + w] = out
        rect = [x, y, w, h]
        self.cache[key] = rect
        return rect


def export_box(atlas, tier, b, icons):
    mat = b[6]
    kind = 1 if mat in am.GLOW else 2 if mat in am.EMIT else 0
    faces = []
    for f in FACES:
        U, V = face_size(b, f)
        face_mat = mat
        if mat.startswith("icon:"):
            dims = [b[1] - b[0], b[3] - b[2], b[5] - b[4]]
            thin = int(np.argmin(dims))
            front = {"F": 2, "K": 2, "L": 0, "R": 0, "T": 1, "B": 1}[f] == thin
            face_mat = mat if front else "chip"
        faces += atlas.face(tier, face_mat, U, V, icons)
    return {"bone": b[7], "kind": kind, "box": [round(float(c), 4) for c in b[:6]], "uv": faces}


def models():
    icon_dir = ROOT / "art/source/preview/icons"
    icons = {a: np.array(Image.open(icon_dir / f"{a}.png").convert("RGBA")) / 255 for a in list(CHIPS) + ["capacity", "efficiency", "speed"]}
    for tier in am.TIERS:
        atlas = Atlas()
        out = {"size": ATLAS, "pieces": {}}
        for piece in am.PIECES:
            p = am.MAKE[piece](tier)
            chips = {}
            for socket in p.sockets:
                keep, p.sockets = p.sockets, [socket]
                chips.setdefault(socket[4], []).extend(export_box(atlas, tier, b, icons) for b in p.chips())
                p.sockets = keep
            out["pieces"][piece] = {"boxes": [export_box(atlas, tier, b, icons) for b in p.boxes], "chips": chips}
        used = atlas.y + atlas.row
        write_json_compact(ASSETS / f"armor/{tier}.json", out)
        tex = ASSETS / "textures/armor"
        tex.mkdir(parents=True, exist_ok=True)
        Image.fromarray((atlas.base * 255).astype("uint8")).save(tex / f"{tier}.png", optimize=True)
        Image.fromarray((atlas.glow * 255).astype("uint8")).save(tex / f"{tier}_glow.png", optimize=True)
        print(tier, "atlas rows used:", used)


def write_json_compact(path, value):
    path.parent.mkdir(parents=True, exist_ok=True)
    path.write_text(json.dumps(value, separators=(",", ":")) + "\n", encoding="utf-8", newline="\n")


def items():
    icon_dir = ROOT / "art/source/preview/icons"
    tex = ASSETS / "textures/item"
    tex.mkdir(parents=True, exist_ok=True)
    entries = {}
    for tier in am.TIERS:
        for piece in am.PIECES:
            entries[f"{tier}_{piece}"] = f"{tier}_{piece}"
    for chip in CHIPS:
        entries[f"{chip}_upgrade"] = chip
    for i, part in enumerate(PARTS):
        entries[part] = f"part_{i + 1}"
    lang = {"itemGroup.arcarmor": "Arc Armor", "key.arcarmor.settings": "Armor Settings", "key.category.arcarmor.main": "Arc Armor",
            "gui.arcarmor.settings": "Armor Settings", "tooltip.arcarmor.stored": "Energy", "tooltip.arcarmor.energy": "%s / %s FE"}
    for item, icon in entries.items():
        if (icon_dir / f"{icon}.png").exists():
            shutil.copyfile(icon_dir / f"{icon}.png", tex / f"{item}.png")
        write_json(ASSETS / f"items/{item}.json", {"model": {"type": "minecraft:model", "model": f"arcarmor:item/{item}"}})
        write_json(ASSETS / f"models/item/{item}.json", {"parent": "minecraft:item/generated", "textures": {"layer0": f"arcarmor:item/{item}"}})
        label = name_of(item[:-8]) + " Chip" if item.endswith("_upgrade") else name_of(item)
        lang[f"item.arcarmor.{item}"] = label
    for key, text in {"shield": "Shield", "night_vision": "Night Vision", "pushback": "Pushback", "flight": "Flight", "magnet": "Magnet",
                      "step_assist": "Step Assist", "hud": "HUD", "volume": "Volume", "pushback_radius": "Pushback Radius",
                      "flight_speed": "Flight Speed", "color": "Arc Color", "move_hud": "Move HUD", "reset": "Reset", "done": "Done"}.items():
        lang[f"gui.arcarmor.{key}"] = text
    lang.update({"subtitles.arcarmor.shield_hit": "Shield hit", "subtitles.arcarmor.shield_break": "Shield break", "subtitles.arcarmor.pushback": "Pushback", "subtitles.arcarmor.flight_start": "Flight start", "subtitles.arcarmor.flight_loop": "Flight loop", "subtitles.arcarmor.flight_stop": "Flight stop", "subtitles.arcarmor.low_power": "Low power", "subtitles.arcarmor.last_stand": "Last Stand", "subtitles.arcarmor.equip_spark": "Equip: Spark", "subtitles.arcarmor.equip_arc": "Equip: Arc", "subtitles.arcarmor.equip_storm": "Equip: Storm", "subtitles.arcarmor.equip_singularity": "Equip: Singularity", "subtitles.arcarmor.thorns_zap": "Thorns zap"})
    lang.update({"gui.arcarmor.magnet_range": "Magnet Range",
                 "gui.arcarmor.armor_vertical": "Armor: Vertical", "gui.arcarmor.armor_horizontal": "Armor: Horizontal",
                 "gui.arcarmor.shield_vertical": "Shield: Vertical", "gui.arcarmor.shield_horizontal": "Shield: Horizontal"})
    write_json(ASSETS / "lang/en_us.json", lang)


def assembly(name, category, result, ingredients):
    write_json(DATA / f"recipe/assembly/{name}.json", {
        "type": "arcdriller:assembly", "category": category,
        "ingredients": [{"ingredient": i, "count": n} for i, n in ingredients],
        "result": {"id": f"arcarmor:{result}", "count": 1}})


def recipes():
    d, a, m = "arcdriller:", "arcarmor:", "minecraft:"
    assembly("spark_plating", "part", "spark_plating", [(m + "iron_ingot", 6), (d + "copper_coil", 2)])
    assembly("arc_plating", "part", "arc_plating", [(a + "spark_plating", 1), (m + "gold_ingot", 4), (m + "diamond", 2)])
    assembly("storm_plating", "part", "storm_plating", [(a + "arc_plating", 1), (m + "netherite_ingot", 1), (d + "cryo_coil", 1)])
    assembly("singularity_plating", "part", "singularity_plating", [(a + "storm_plating", 1), (d + "singularity_lens", 1), (m + "nether_star", 1)])
    assembly("insulated_liner", "part", "insulated_liner", [(m + "leather", 4), (m + "copper_ingot", 2)])
    assembly("shield_emitter", "part", "shield_emitter", [(d + "quartz_lens", 1), (d + "copper_coil", 2), (m + "redstone", 4)])
    assembly("servo_joint", "part", "servo_joint", [(m + "iron_ingot", 3), (d + "copper_coil", 1), (m + "gold_ingot", 1)])
    assembly("visor_glass", "part", "visor_glass", [(m + "glass", 3), (m + "iron_ingot", 1), (m + "amethyst_shard", 1)])
    assembly("thruster_nozzle", "part", "thruster_nozzle", [(m + "iron_ingot", 4), (m + "blaze_rod", 2), (d + "arc_exciter", 1)])
    cell, liner = d + "capacitor_bank_cell", a + "insulated_liner"
    assembly("spark_helmet", "assembly", "spark_helmet", [(a + "spark_plating", 1), (liner, 1), (a + "visor_glass", 1), (cell, 1)])
    assembly("spark_chestplate", "assembly", "spark_chestplate", [(a + "spark_plating", 2), (liner, 1), (a + "shield_emitter", 1), (a + "servo_joint", 1), (cell, 1)])
    assembly("spark_leggings", "assembly", "spark_leggings", [(a + "spark_plating", 2), (liner, 1), (a + "servo_joint", 2), (cell, 1)])
    assembly("spark_boots", "assembly", "spark_boots", [(a + "spark_plating", 1), (liner, 1), (a + "servo_joint", 2), (cell, 1)])
    # each tier is built from the piece below it, and costs more than the last
    plating = {"arc": [2, 4, 3, 2], "storm": [3, 6, 5, 3], "singularity": [4, 8, 6, 4]}
    extras = {
        "arc": [(cell, 2), (d + "control_board", 1), (a + "servo_joint", 2)],
        "storm": [(cell, 4), (d + "control_board", 2), (d + "cryo_coil", 2)],
        "singularity": [(cell, 6), (d + "control_board", 4), (d + "singularity_lens", 2)],
    }
    for lower, tier in zip(am.TIERS, am.TIERS[1:]):
        for index, piece in enumerate(am.PIECES):
            needs = [(f"{a}{lower}_{piece}", 1), (f"{a}{tier}_plating", plating[tier][index])] + extras[tier]
            if (tier, piece) == ("singularity", "chestplate"):
                needs.append((a + "thruster_nozzle", 2))
            assembly(f"{tier}_{piece}", "assembly", f"{tier}_{piece}", needs)
    for chip, (_, own, core) in CHIPS.items():
        assembly(f"{chip}_upgrade", "upgrade", f"{chip}_upgrade", [(d + "control_board", 1), (m + "redstone", 4), (d + core, 1), (own, 1)])


def tags():
    for slot, piece in [("head", "helmet"), ("chest", "chestplate"), ("leg", "leggings"), ("foot", "boots")]:
        write_json(RES / f"data/minecraft/tags/item/{slot}_armor.json", {"values": [f"arcarmor:{t}_{piece}" for t in am.TIERS]})


if __name__ == "__main__":
    models()
    items()
    recipes()
    tags()
