"""Cuts the grayscale effect sheets in art/source/effects into the tintable frame strips the game draws.

    python scripts/make_effects.py

Brightness becomes opacity, so black is see-through and the game colors the rest with the player's arc color.
"""
from pathlib import Path

import numpy as np
from PIL import Image

ROOT = Path(__file__).resolve().parents[1]
SRC = ROOT / "art/source/effects"
OUT = ROOT / "version-26.3/src/main/resources/assets/arcarmor/textures/effect"

# name: frames, width and height of one output frame, the part of a source frame to keep (top and bottom, as fractions)
SHEETS = {
    "shield_hit": (8, 128, 128, None),
    "shield_break": (6, 128, 128, None),
    "pushback_ring": (10, 128, 128, None),
    "thruster_boots": (8, 64, 112, (.115, 1.0)),   # below the nozzle: the boots are on the model already
    "thruster_back": (8, 96, 100, (.315, 1.0)),    # below the twin nozzles, for the same reason
}


def cut(name, frames, width, height, keep):
    sheet = Image.open(SRC / f"{name}.jpg").convert("L")
    step = sheet.width / frames
    strip = Image.new("RGBA", (width * frames, height))
    for i in range(frames):
        left, right = round(i * step), round((i + 1) * step)
        if keep:
            box = (left, round(sheet.height * keep[0]), right, round(sheet.height * keep[1]))
        else:  # a square out of the middle of the frame
            top = (sheet.height - (right - left)) // 2
            box = (left, top, right, top + right - left)
        lum = np.asarray(sheet.crop(box).resize((width, height), Image.BOX), dtype=float)
        lum = np.clip((lum - 18) / (255 - 18), 0, 1)        # the floor drops the JPEG noise in the black
        rgba = np.empty((height, width, 4))
        rgba[..., :3] = (.62 + .38 * lum[..., None]) * 255
        rgba[..., 3] = lum * 255
        strip.paste(Image.fromarray(rgba.astype("uint8")), (i * width, 0))
    OUT.mkdir(parents=True, exist_ok=True)
    strip.save(OUT / f"{name}.png", optimize=True)
    print(name, strip.size)


if __name__ == "__main__":
    for name, spec in SHEETS.items():
        cut(name, *spec)
