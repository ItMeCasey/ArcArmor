"""Cuts the in-game frames the gallery sheets use into branding/shots. Frames come from `python scripts/client_tour.py`."""
from pathlib import Path

from PIL import Image

ROOT = Path(__file__).resolve().parents[2]
FRAMES = ROOT / "neoforge-26.3/run/screenshots"
OUT = ROOT / "branding/shots"

# name: (left, top, right, bottom) in a 1600x900 frame, clear of the HUD
SHOTS = {
    "01_lineup": (290, 230, 1310, 660), "04_lineup_back": (300, 190, 1300, 610), "06_close_chips": (540, 140, 1420, 900),
    "13_shield_hit": (520, 300, 1080, 724), "14_shield_break": (520, 300, 1080, 724),
    "15_pushback_ring": (220, 130, 1380, 720), "16_thrusters": (540, 265, 1060, 714),
    "09_settings": (536, 100, 1066, 802), "10_assembly_table": (536, 98, 1066, 802),
}

OUT.mkdir(parents=True, exist_ok=True)
for name, box in SHOTS.items():
    with Image.open(FRAMES / f"arcarmor_{name}.png") as frame:
        assert frame.size == (1600, 900), f"{name} is {frame.size}"
        frame.convert("RGB").crop(box).save(OUT / f"{name[3:]}.png", optimize=True)
    print("wrote", name)
