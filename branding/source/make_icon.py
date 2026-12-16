"""Draws the Arc Armor logo and the armor pictures the banners use, from the same models the game renders.

Run from the repository root: python branding/source/make_icon.py
"""
import sys
from pathlib import Path

from PIL import Image, ImageDraw, ImageFilter

ROOT = Path(__file__).resolve().parents[2]
sys.path.insert(0, str(ROOT / "scripts"))
import armor_models as am  # noqa: E402

OUT = ROOT / "branding/icon"
OUT.mkdir(parents=True, exist_ok=True)


def trimmed(im, pad):
    im = im.crop(im.getbbox())
    out = Image.new("RGBA", (im.width + 2 * pad, im.height + 2 * pad))
    out.paste(im, (pad, pad))
    return out


def outlined(im, width):
    ring = im.getchannel("A").filter(ImageFilter.MaxFilter(width * 2 + 1))
    out = Image.new("RGBA", im.size, (8, 7, 14, 255))
    out.putalpha(ring)
    out.alpha_composite(im)
    return out


for tier in am.TIERS:
    boxes = [b for piece in am.PIECES for b in am.MAKE[piece](tier).boxes]
    # arms without armor on them would float, so only the parts of the body that show between plates are drawn
    body = am.BODY[:2]
    im = am.render(tier, boxes, 32, {}, 900, 1280, pitch=10, span=42, center=18.5, body=body, alpha=True)
    outlined(trimmed(im, 8), 4).save(OUT / f"{tier}.png", optimize=True)

boxes = [b for piece in ("helmet", "chestplate") for b in am.MAKE[piece]("storm").boxes]
bust = am.render("storm", boxes, 28, {}, 1024, 1024, pitch=14, span=28.5, center=24.0, body=am.BODY[:2], alpha=True)
bust = outlined(bust, 5)

size = 1024
logo = Image.new("RGBA", (size, size), (26, 24, 48, 255))
glow = Image.new("L", (size, size))
ImageDraw.Draw(glow).ellipse((120, 60, 940, 880), fill=120)
logo.paste(Image.new("RGBA", (size, size), (36, 84, 110, 255)), (0, 0), glow.filter(ImageFilter.GaussianBlur(150)))
logo.alpha_composite(bust)
# the studio's stepped pixel frame
d, t, c = ImageDraw.Draw(logo), 24, (58, 51, 96, 255)
for box in ((t, 0, size - t, t), (t, size - t, size - t, size), (0, t, t, size - t), (size - t, t, size, size - t)):
    d.rectangle((box[0], box[1], box[2] - 1, box[3] - 1), fill=c)
for x, y in ((0, 0), (size - t, 0), (0, size - t), (size - t, size - t)):
    d.rectangle((x, y, x + t - 1, y + t - 1), fill=(0, 0, 0, 0))
for n in (1024, 512, 256, 128, 64, 32):
    logo.resize((n, n), Image.LANCZOS).save(OUT / f"icon_{n}.png", optimize=True)
logo.resize((512, 512), Image.LANCZOS).save(OUT / "arcarmor_logo.png", optimize=True)
print("wrote", len(list(OUT.glob("*.png"))), "files")
