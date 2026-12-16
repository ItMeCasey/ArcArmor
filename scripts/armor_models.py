"""The 16 Arc Armor models as cuboids, plus a preview renderer.

    python scripts/armor_models.py [tier ...]     renders art/source/preview/<tier>_model_v4.png

Units are Minecraft pixels on the player model: +x is the right of a front view, +y up, +z toward the viewer of a front
view, feet at y 0. Every box belongs to a bone (head, body, arm_r, arm_l, leg_r, leg_l) so the game can animate it.
"""
import sys
from pathlib import Path

import numpy as np
from PIL import Image, ImageDraw, ImageFont

ROOT = Path(__file__).resolve().parents[1]
OUT = ROOT / "art/source/preview"
TIERS = ["spark", "arc", "storm", "singularity"]
PIECES = ["helmet", "chestplate", "leggings", "boots"]


def rgb(h):
    return tuple(int(h[i:i + 2], 16) / 255 for i in (0, 2, 4))


PAL = {
    "spark": dict(base="6E747D", plate="9AA0A8", hi="B9BEC5", trim="C0673B", coil="C0673B", coil2="7E3E22", under="2B2D33", strap="4A3428", dark="1B1C20"),
    "arc": dict(base="30343C", plate="474D58", hi="606876", trim="E8B23A", coil="C0673B", coil2="6E331E", under="202329", strap="33261E", dark="14161A"),
    "storm": dict(base="25232B", plate="443A45", hi="65576A", trim="9C7446", coil="BFE8FF", coil2="7FA9C4", under="17161B", strap="33261E", dark="0E0D11"),
    "singularity": dict(base="15111F", plate="2C2142", hi="5B3A8C", trim="E8B23A", coil="F1EEDC", coil2="B9B4A0", under="0D0A14", strap="2C2142", dark="07050B"),
}
FIXED = {"chip": "17181C", "pin": "C9B36A", "lens": "9B35D6", "lens_hi": "D77BFF", "star": "F1EEDC", "skin": "686B74"}
GLOW = {"glow", "glow_dim"}          # tinted with the player's arc color
EMIT = {"lens", "lens_hi"}           # lit, but keeps its own color


class Piece:
    def __init__(self):
        self.boxes = []
        self.sockets = []
        self.bone = "body"

    def box(self, x0, x1, y0, y1, z0, z1, mat, bone=None):
        self.boxes.append((min(x0, x1), max(x0, x1), min(y0, y1), max(y0, y1), min(z0, z1), max(z0, z1), mat, bone or self.bone))

    def on(self, face, s, a0, a1, b0, b1, d0, d1, mat):
        """A box on a face. F/K front and back (a=x, b=y), L/R the +x and -x sides (a=z, b=y), T top (a=x, b=z)."""
        if face == "F":
            self.box(a0, a1, b0, b1, s + d0, s + d1, mat)
        elif face == "K":
            self.box(a0, a1, b0, b1, s - d0, s - d1, mat)
        elif face == "L":
            self.box(s + d0, s + d1, b0, b1, a0, a1, mat)
        elif face == "R":
            self.box(s - d0, s - d1, b0, b1, a0, a1, mat)
        else:
            self.box(a0, a1, s + d0, s + d1, b0, b1, mat)

    def plate(self, face, s, a0, a1, b0, b1, t=.5, mat="plate", rim=None, rivets=False, w=.3):
        self.on(face, s, a0, a1, b0, b1, 0, t, mat)
        if rim:
            for r in [(a0, a1, b0, b0 + w), (a0, a1, b1 - w, b1), (a0, a0 + w, b0 + w, b1 - w), (a1 - w, a1, b0 + w, b1 - w)]:
                self.on(face, s, *r, t, t + .25, rim)
        if rivets:
            for a in (a0 + .55, a1 - .95):
                for b in (b0 + .55, b1 - .95):
                    self.on(face, s, a, a + .4, b, b + .4, t, t + .25, "hi")

    def line(self, face, s, pts, w=.4, mat="glow"):
        """An arc conduit through right-angled points, in a dark channel."""
        for (a, b), (c, d) in zip(pts, pts[1:]):
            lo_a, hi_a, lo_b, hi_b = min(a, c), max(a, c), min(b, d), max(b, d)
            self.on(face, s, lo_a - w / 2 - .22, hi_a + w / 2 + .22, lo_b - w / 2 - .22, hi_b + w / 2 + .22, 0, .1, "dark")
            self.on(face, s, lo_a - w / 2, hi_a + w / 2, lo_b - w / 2, hi_b + w / 2, 0, .22, mat)

    def bezel(self, face, s, a, b, r, rim="trim", fill="glow", t=.9):
        """An eight-sided raised ring with the light set down inside it."""
        k = r * .42
        ring = [(a - k, a + k, b + r - .45, b + r), (a - k, a + k, b - r, b - r + .45), (a - r, a - r + .45, b - k, b + k), (a + r - .45, a + r, b - k, b + k)]
        for sa in (-1, 1):
            for sb in (-1, 1):
                n = max(2, int(r / .4))
                for i in range(n):
                    u = k + (r - .45 - k) * i / n
                    v = r - .45 - (r - .45 - k) * i / n
                    du = (r - k) / n
                    ring.append((min(a + sa * u, a + sa * (u + du)), max(a + sa * u, a + sa * (u + du)), min(b + sb * v, b + sb * (v - du)), max(b + sb * v, b + sb * (v - du))))
        for q in ring:
            self.on(face, s, *q, 0, t, rim)
        self.on(face, s, a - r + .3, a + r - .3, b - k, b + k, 0, t - .45, fill)
        self.on(face, s, a - k, a + k, b - r + .3, b + r - .3, 0, t - .45, fill)
        m = (r + k) / 2 - .25
        self.on(face, s, a - m, a + m, b - m, b + m, 0, t - .45, fill)
        if fill == "lens":
            self.on(face, s, a - k, a + k, b - k, b + k, t - .45, t - .25, "lens")
            self.on(face, s, a - k, a - k * .2, b + k * .2, b + k, t - .25, t - .1, "lens_hi")

    def vent(self, face, s, a0, a1, b0, b1, n=4, back="glow", frame="plate", t=.8):
        self.on(face, s, a0, a1, b0, b1, 0, .2, back)
        for r in [(a0 - .45, a1 + .45, b0 - .45, b0), (a0 - .45, a1 + .45, b1, b1 + .45), (a0 - .45, a0, b0, b1), (a1, a1 + .45, b0, b1)]:
            self.on(face, s, *r, 0, t, frame)
        step = (a1 - a0) / n
        for i in range(1, n):
            self.on(face, s, a0 + i * step - .2, a0 + i * step + .2, b0, b1, 0, t - .15, frame)

    def coil(self, x, z, y0, y1, r, mat="coil", gap="coil2", axis="y"):
        """Stacked ribs: a narrow core and proud rings."""
        def seg(lo, hi, rr, m):
            for wx, wz in ((rr, rr * .62), (rr * .62, rr)):
                if axis == "y":
                    self.box(x - wx, x + wx, lo, hi, z - wz, z + wz, m)
                else:  # along x: x is the center height, y0..y1 the run in x
                    self.box(lo, hi, x - wx, x + wx, z - wz, z + wz, m)
        seg(y0, y1, r - .3, gap)
        n = max(2, int(round((y1 - y0) / .95)))
        step = (y1 - y0) / n
        for i in range(n):
            seg(y0 + i * step + .12, y0 + (i + 1) * step - .28, r, mat)

    def tank(self, x, z, y0, y1, r):
        for wx, wz in ((r, r * .6), (r * .6, r)):
            self.box(x - wx, x + wx, y0 + .7, y1 - .7, z - wz, z + wz, "glow")
            for a, b in ((y0 + .4, y0 + 1.3), (y1 - 1.3, y1 - .4)):
                self.box(x - wx - .25, x + wx + .25, a, b, z - wz - .25, z + wz + .25, "trim")
        self.box(x - r * .45, x + r * .45, y0 - .3, y0 + .4, z - r * .45, z + r * .45, "coil2")
        self.box(x - r * .45, x + r * .45, y1 - .4, y1 + .5, z - r * .45, z + r * .45, "coil2")
        self.box(x - r * .2, x + r * .2, y1 + .5, y1 + 1.3, z - r * .2, z + r * .2, "coil")

    def socket(self, face, s, a, b, icon):
        h = 1.05
        for r in [(a - h, a + h, b - h, b - h + .3), (a - h, a + h, b + h - .3, b + h), (a - h, a - h + .3, b - h, b + h), (a + h - .3, a + h, b - h, b + h)]:
            self.on(face, s, *r, 0, .55, "hi")
        self.on(face, s, a - h + .3, a + h - .3, b - h + .3, b + h - .3, 0, .12, "dark")
        self.sockets.append((face, s, a, b, icon, self.bone))

    def chips(self):
        keep, self.boxes = self.boxes, []
        for face, s, a, b, icon, bone in self.sockets:
            self.bone = bone
            self.on(face, s, a - .72, a + .72, b - .72, b + .72, .1, .72, "icon:" + icon)
            for i in (-.48, -.08, .32):
                self.on(face, s, a + i, a + i + .16, b + .72, b + .95, .15, .42, "pin")
                self.on(face, s, a + i, a + i + .16, b - .95, b - .72, .15, .42, "pin")
                self.on(face, s, a - .95, a - .72, b + i, b + i + .16, .15, .42, "pin")
                self.on(face, s, a + .72, a + .95, b + i, b + i + .16, .15, .42, "pin")
        out, self.boxes = self.boxes, keep
        return out


def helmet(t):
    p = Piece()
    p.bone = "head"
    o, i = 4.75, 4.15
    if t == "spark":
        p.box(-o, o, 30.6, 32.8, -o, o, "base")
        p.box(-o, o, 25.5, 30.6, -o, -i, "base")
        for x0, x1 in ((-o, -i), (i, o)):
            p.box(x0, x1, 25.5, 30.6, -i, 2.6, "base")
            p.box(x0, x1, 23.6, 30.6, 2.6, o, "plate")
        p.plate("F", o, -o, o, 29.3, 31.4, .5, "plate")
        for x in (-3.9, -2.5, 2.1, 3.5):
            p.on("F", o + .5, x, x + .4, 30.1, 30.6, 0, .25, "hi")
        p.bezel("F", o + .5, 0, 30.35, 1.15, "trim", t=.7)
        p.plate("T", 32.8, -1.5, 1.5, -o, o, .9, "plate")
        for x0, x1 in ((-4.5, -1.8), (1.8, 4.5)):
            p.plate("T", 32.8, x0, x1, -4.5, 4.5, .45, "plate")
        for x in (-4.6, -1.45, 1.75):
            p.plate("K", -o, x, x + 2.85, 27.4, 32.4, .5, "plate")
        p.plate("K", -o, -o, o, 24.8, 27.3, .8, "plate", rivets=True)
        p.coil(29.4, 0, o + .3, o + .9, .25, axis="x")
        for k in range(6):
            z = -2.2 + k * .75
            p.box(o, o + 1.15, 28.5, 30.5, z, z + .45, "coil")
        p.box(o, o + .7, 28.9, 30.1, -2.3, 2.3, "coil2")
        p.box(o, o + .55, 26.2, 28.6, 2.1, 2.6, "trim")
        p.box(o, o + .55, 26.2, 26.7, -.6, 2.6, "trim")
        p.socket("R", -o, -.3, 28, "night_vision")
        p.socket("L", o, -2.9, 26.8, "respiration")
        return p
    p.box(-o, o, 23.7, 32.8, -o, i, "base")
    p.box(-o, o, 23.7, 32.8, i, o, "base")
    p.plate("T", 32.8, -1.6, 1.6, -o, o, .9, "plate")
    for x0, x1 in ((-4.55, -1.9), (1.9, 4.55)):
        p.plate("T", 32.8, x0, x1, -4.3, 4.3, .45, "plate")
    p.plate("K", -o, -4.4, 4.4, 27.6, 32.2, .6, "plate")
    p.plate("K", -o, -4.1, 4.1, 24.4, 27.2, .4, "plate", rim="trim" if t != "storm" else None)
    for face, s in (("L", o), ("R", -o)):
        p.plate(face, s, -4.3, 3.6, 24.2, 32.2, .4, "plate")
    if t == "arc":
        p.on("F", o, -4.3, 4.3, 28.7, 30.0, 0, .2, "glow")
        p.plate("F", o, -o, o, 30.0, 31.0, .9, "trim")
        p.plate("F", o, -o, o, 31.0, 32.8, .6, "plate")
        for sx in (-1, 1):
            p.on("F", o, sx * .9, sx * 4.75, 27.6, 28.7, 0, .9, "trim")
            p.on("F", o, sx * .9, sx * 2.0, 23.7, 27.6, 0, .9, "trim")
            p.plate("F", o, min(sx * 2.0, sx * 4.6), max(sx * 2.0, sx * 4.6), 24.0, 27.5, .55, "plate")
        p.on("F", o, -.9, .9, 23.9, 28.7, 0, .15, "dark")
        for face, s, sg in (("L", o, 1), ("R", -o, -1)):
            p.on(face, s, -1.9, 2.1, 26.1, 30.1, 0, .7, "coil2")
            for k in range(4):
                p.on(face, s, -2.2, 2.4, 26.2 + k, 26.75 + k, 0, 1.35, "coil")
            p.socket(face, s, -3.0, 31.0, "night_vision" if sg > 0 else "respiration")
    elif t == "storm":
        p.plate("F", o, -o, o, 30.6, 32.8, .8, "plate")
        p.plate("F", o, -.95, .95, 23.7, 30.6, 1.1, "plate")
        p.on("F", o, -.55, .55, 25.0, 29.4, 1.1, 1.35, "glow")
        for sx in (-1, 1):
            for k in range(4):
                x = sx * (.55 + k * .95)
                p.on("F", o, x, x + sx * .95, 28.5 + k * .28, 29.55 + k * .28, 0, .35, "glow")
                p.on("F", o, x, x + sx * .95, 29.55 + k * .28, 30.75 + k * .15, 0, 1.0, "hi")
                p.on("F", o, x, x + sx * .95, 27.5 + k * .28, 28.5 + k * .28, 0, 1.0, "plate")
            p.plate("F", o, min(sx * 1.2, sx * 4.6), max(sx * 1.2, sx * 4.6), 23.9, 27.4, .55, "plate")
            for k in range(4):
                x = sx * (2.0 + k * .8)
                y = 24.4 + k * .55
                p.on("F", o, x, x + sx * .85, y, y + 1.15, .55, 1.35, "glow")
            p.on("F", o, sx * 1.75, sx * 2.15, 24.0, 26.0, .55, 1.6, "trim")
            p.on("F", o, sx * 4.55, sx * 5.0, 26.0, 28.0, .55, 1.6, "trim")
            for k in range(5):
                x = sx * (o + .1)
                p.box(x, x + sx * 1.15, 29.8 + k * 1.55, 31.6 + k * 1.55, -1.4 - k * .55, -.1 - k * .55, "hi" if k == 4 else "plate")
            p.box(sx * o, sx * (o + 1.4), 29.3, 30.1, -1.7, .3, "trim")
        p.socket("L", o + .4, .8, 29.2, "night_vision")
        p.socket("R", -o - .4, .8, 29.2, "respiration")
    else:
        p.on("F", o, -4.6, 4.6, 27.2, 28.9, 0, .2, "glow")
        for face, s in (("L", o), ("R", -o)):
            p.on(face, s + (.4 if s > 0 else -.4), 1.6, o, 27.2, 28.9, 0, .2, "glow")
        p.plate("F", o, -o, o, 28.9, 32.8, .7, "plate", rim="hi")
        p.bezel("F", o + .7, 0, 30.85, 1.75, "trim", "lens", t=.8)
        p.plate("F", o, -o, -1.7, 23.7, 27.2, .7, "plate")
        p.plate("F", o, 1.7, o, 23.7, 27.2, .7, "plate")
        p.plate("F", o, -1.7, 1.7, 23.7, 25.0, .9, "hi")
        p.on("F", o, -1.7, 1.7, 25.0, 27.2, 0, .15, "dark")
        for x, y, w, h in ((-1.6, 34.6, 3.2, 1.0), (-6.9, 32.4, 1.0, 2.0), (5.9, 32.4, 1.0, 2.0), (-7.6, 30.4, 1.0, 2.0), (6.6, 30.4, 1.0, 2.0), (-6.0, 34.0, 1.3, .9), (4.7, 34.0, 1.3, .9)):
            p.box(x, x + w, y, y + h, -3.0, -1.9, "star")
            p.box(x + .2, x + w - .2, y + .2, y + h - .2, -1.9, -1.7, "glow")
        for sx in (-1, 1):
            p.box(sx * 2.6, sx * 3.1, 32.8, 33.9, -2.7, -2.2, "trim")
            p.box(sx * o, sx * 6.0, 31.0, 31.5, -2.7, -2.2, "trim")
        p.socket("L", o + .4, -1.4, 29.9, "night_vision")
        p.socket("R", -o - .4, -1.4, 29.9, "respiration")
    return p


def chestplate(t):
    p = Piece()
    p.box(-4.45, 4.45, 11.8, 24.25, -2.55, 2.55, "under" if t == "spark" else "base")
    F, K = 2.55, -2.55
    if t == "spark":
        p.plate("F", F, -3.9, 3.9, 16.2, 22.9, .8, "plate", rivets=True)
        p.plate("F", F, -3.6, 3.6, 13.6, 16.0, 1.0, "plate")
        p.plate("F", F, -4.3, 4.3, 11.9, 13.4, .35, "dark")
        for x in (-3.9, 3.0):
            p.on("F", F, x, x + .9, 20.5, 24.3, 0, 1.05, "strap")
            p.on("T", 24.25, x, x + .9, -2.6, 2.6, 0, .4, "strap")
        p.bezel("F", F + .8, 0, 19.4, 2.15, "trim", t=.95)
        p.line("F", F + .8, [(2.2, 19.4), (3.1, 19.4), (3.1, 22.0)], .35)
        p.plate("K", K, -3.3, 3.3, 14.6, 22.0, 1.9, "plate", rivets=True)
        p.on("K", K - 1.9, -2.5, -.4, 17.2, 21.0, 0, .35, "hi")
        for k in range(3):
            p.on("K", K - 1.9, .4, 2.5, 18.6 + k * .9, 19.0 + k * .9, 0, .3, "dark")
        for k in range(4):
            p.on("K", K - 1.9, -.2 + k * .7, .2 + k * .7, 15.0, 16.7, 0, .3, "dark")
        p.line("K", K, [(1.0, 22.0), (1.0, 23.3), (3.9, 23.3), (3.9, 17.0), (3.3, 17.0)], .4)
        for sx in (-1, 1):
            p.line("K", K, [(sx * 1.8, 14.6), (sx * 1.8, 12.7), (sx * 4.2, 12.7)], .4)
    elif t == "arc":
        p.plate("F", F, -4.3, 4.3, 16.4, 23.6, .7, "plate")
        for k, (w, y) in enumerate(((3.9, 14.8), (3.5, 13.2), (3.1, 11.8))):
            p.plate("F", F, -w, w, y, y + 1.6, .95 - k * .2, "trim" if k == 1 else "plate")
        p.plate("F", F, -2.4, 2.4, 22.4, 23.8, 1.0, "trim")
        p.bezel("F", F + .7, 0, 19.3, 2.7, "trim", t=1.0)
        for sx in (-1, 1):
            p.on("F", F + .7, sx * 3.0, sx * 3.9, 16.6, 18.0, 0, .5, "trim")
        p.plate("K", K, -4.2, 4.2, 13.0, 23.3, .6, "plate")
        p.plate("K", K, -4.3, 4.3, 12.0, 13.6, .9, "trim")
        for x in (-2.55, 2.55):
            p.coil(x, K - 2.1, 14.4, 22.6, 1.35)
            p.box(x - 1.6, x + 1.6, 13.7, 14.5, K - 3.6, K - .6, "trim")
            p.box(x - 1.6, x + 1.6, 22.5, 23.3, K - 3.6, K - .6, "trim")
            p.box(x - .35, x + .35, 23.3, 24.6, K - 2.4, K - 1.7, "glow")
        p.on("K", K, -1.2, 1.2, 17.8, 19.0, .6, 1.3, "glow")
        p.plate("K", K, -1.0, 1.0, 19.6, 22.4, 1.1, "hi")
        p.plate("K", K, -1.0, 1.0, 14.6, 17.2, 1.1, "hi")
    elif t == "storm":
        p.plate("F", F, -4.35, 4.35, 17.0, 23.7, .7, "plate")
        p.plate("F", F, -3.7, 3.7, 15.0, 21.6, 1.3, "plate", rim="hi")
        p.vent("F", F + 1.3, -2.1, 2.1, 16.8, 20.3, 5, "glow", "plate", t=.85)
        for k, (w, y) in enumerate(((3.6, 13.4), (2.9, 11.8))):
            p.plate("F", F, -w, w, y, y + 1.6, 1.0 - k * .35, "plate")
        for x in (-3.5, 2.6):
            p.on("F", F + .7, x, x + .9, 21.8, 24.2, 0, .5, "strap")
        p.plate("K", K, -4.3, 4.3, 11.9, 23.6, .6, "plate")
        p.plate("K", K, -.95, .95, 13.2, 23.4, 1.6, "hi")
        for k in range(5):
            p.on("K", K - 1.6, -.6, .6, 14.0 + k * 1.9, 14.9 + k * 1.9, 0, .4, "plate")
        for x in (-2.85, 2.85):
            p.tank(x, K - 2.15, 14.6, 22.8, 1.45)
        for sx in (-1, 1):
            p.line("K", K - .6, [(sx * 1.55, 16.5), (sx * 1.55, 13.3), (sx * 3.0, 13.3)], .4)
    else:
        p.plate("F", F, -4.35, 4.35, 16.0, 23.7, .7, "plate", rim="hi")
        p.plate("F", F, -3.6, 3.6, 13.8, 15.9, .9, "plate")
        p.plate("F", F, -2.9, 2.9, 11.8, 13.7, .6, "plate")
        p.bezel("F", F + .7, 0, 19.4, 3.0, "trim", "lens", t=1.15)
        for sx in (-1, 1):
            p.line("F", F + .7, [(sx * 3.45, 21.3), (sx * 3.45, 16.7), (sx * 1.6, 16.7)], .45)
            p.line("F", F + .9, [(sx * .9, 14.9), (sx * 2.9, 14.9)], .5)
            p.line("F", F + .6, [(sx * 1.6, 13.5), (sx * 1.6, 12.2)], .45)
            p.on("F", F + .7, sx * 3.0, sx * 3.9, 22.6, 23.4, 0, .5, "star")
        p.plate("K", K, -4.3, 4.3, 12.0, 23.6, .6, "plate")
        p.plate("K", K, -.8, .8, 14.0, 23.2, 1.4, "hi")
        p.line("K", K - .6, [(-3.6, 13.9), (3.6, 13.9)], .5)
        for sx in (-1, 1):
            x = sx * 2.75
            for k, r in enumerate((1.25, 1.45, 1.7)):
                y1 = 22.6 - k * 2.1
                z = K - .6 - 1.0 - k * .55
                p.box(x - r, x + r, y1 - 2.1, y1, z - r, z + r * .5, "trim" if k == 2 else "base")
            p.box(x - 1.15, x + 1.15, 16.0, 16.3, K - 3.9, K - 1.55, "glow")
            p.box(x - 1.15, x + 1.15, 16.9, 18.0, K - 3.95, K - 3.7, "glow")
    for sx, bone in ((1, "arm_l"), (-1, "arm_r")):
        p.bone = bone
        face, out = ("L", 1) if sx > 0 else ("R", -1)

        def b(x0, x1, y0, y1, z, mat):
            p.box(sx * x0, sx * x1, y0, y1, -z, z, mat)
        b(3.95, 8.45, 17.6, 24.4, 2.45, "under")
        b(4.3, 9.1, 22.2, 25.4, 2.95, "plate")
        b(4.6, 9.55, 20.0, 22.3, 2.85, "plate")
        b(4.6, 9.2, 17.9, 20.1, 2.7, "plate")
        edge = {"spark": "hi", "arc": "trim", "storm": "hi", "singularity": "glow"}[t]
        b(4.6, 9.75, 21.75, 22.25, 3.05, edge)
        b(4.6, 9.4, 19.6, 20.05, 2.9, edge)
        b(4.6, 9.35, 17.7, 18.15, 2.85, "trim" if t == "arc" else edge)
        if t == "spark":
            for z in (-2.2, 1.8):
                p.box(sx * 5.0, sx * 5.4, 25.4, 25.65, z, z + .4, "hi")
                p.box(sx * 8.2, sx * 8.6, 25.4, 25.65, z, z + .4, "hi")
        if t == "storm":
            p.box(sx * 6.7, sx * 8.0, 25.4, 26.3, -.75, .75, "trim")
            for k in range(3):
                p.box(sx * (6.95 + k * .25), sx * (7.75 + k * .25), 26.3 + k * 1.5, 27.8 + k * 1.5, -.4, .4, "hi" if k == 2 else "plate")
        if t == "singularity":
            for k in range(3):
                p.box(sx * (7.4 + k * .6), sx * (8.4 + k * .6), 25.4 + k * .9, 26.7 + k * .9, -.8, .8, "star")
            p.box(sx * 4.6, sx * 8.6, 25.4, 25.65, 1.6, 2.1, "glow")
            p.box(sx * 4.6, sx * 8.6, 25.4, 25.65, -2.1, -1.6, "glow")
        p.socket(face, sx * 9.55, 0, 21.0 - .1, "capacity" if sx > 0 else "efficiency")
    p.bone = "body"
    front = {"spark": 3.35, "arc": 3.25, "storm": 3.85, "singularity": 3.25}[t]
    hy, ly = {"spark": (21.6, 17.4), "arc": (21.3, 15.6), "storm": (20.6, 14.2), "singularity": (22.1, 14.9)}[t]
    hx = 2.75 if t != "singularity" else 3.2
    lx = 2.45 if t in ("spark", "singularity") else 2.3
    ls = {"spark": (3.35, 3.55), "arc": (3.25, 3.5), "storm": (front, 3.55), "singularity": (3.25, 3.45)}[t]
    p.socket("F", ls[0], -hx if t != "storm" else -2.75, hy if t != "storm" else 22.4, "protection") if t != "storm" else p.socket("F", 3.25, -2.3, 22.4, "protection")
    p.socket("F", ls[0], hx, hy, "pushback") if t != "storm" else p.socket("F", 3.25, 2.3, 22.4, "pushback")
    p.socket("F", ls[1], -lx, ly if t != "spark" else 14.8, "thorns")
    p.socket("F", ls[1], lx, ly if t != "spark" else 14.8, "last_stand")
    return p


def leggings(t):
    p = Piece()
    p.box(-4.55, 4.55, 10.3, 13.1, -2.75, 2.75, "strap" if t == "spark" else "base")
    belt = {"spark": "plate", "arc": "trim", "storm": "plate", "singularity": "glow"}[t]
    p.plate("F", 2.75, -1.7, 1.7, 10.1, 13.0, .8, "plate" if t != "arc" else "trim")
    if t == "spark":
        for k in range(4):
            p.on("F", 3.55, -1.15 + k * .65, -.75 + k * .65, 10.7, 12.4, 0, .5, "coil")
    else:
        p.on("F", 3.55, -1.1, 1.1, 10.7, 12.3, 0, .25, "glow" if t != "storm" else "hi")
    p.plate("K", -2.75, -1.9, 1.9, 10.4, 12.8, .6, belt)
    for sx, bone in ((1, "leg_l"), (-1, "leg_r")):
        p.bone = bone
        face, s = ("L", 4.4) if sx > 0 else ("R", -4.4)

        def xr(a, b):
            return (min(sx * a, sx * b), max(sx * a, sx * b))
        p.box(*xr(.03, 4.4), 1.8, 10.3, -2.4, 2.4, "under")
        a0, a1 = xr(.45, 4.2)
        p.plate("F", 2.4, a0, a1, 6.7, 10.0, .65, "plate", rim="trim" if t == "arc" else None, rivets=t == "spark")
        k0, k1 = xr(.7, 4.0)
        p.plate("F", 2.4, k0, k1, 3.7, 6.5, 1.25, "plate", rim={"spark": None, "arc": "trim", "storm": "hi", "singularity": "trim"}[t], rivets=t == "spark")
        p.plate("F", 2.4, a0, a1, 1.9, 3.6, .55, "plate")
        p.plate("K", -2.4, a0, a1, 6.6, 10.1, .55, "plate")
        p.plate("K", -2.4, a0, a1, 3.4, 6.2, .4, "base")
        p.plate("K", -2.4, a0, a1, 1.9, 3.2, .55, "plate")
        p.plate(face, s, -2.15, 2.15, 1.9, 10.1, .4, "plate")
        o = s + sx * .4
        if t == "spark":
            for y in (6.2, 3.3):
                p.on("K", -2.4, a0, a1, y, y + .5, 0, .75, "strap")
            p.line(face, o, [(0, 10.0), (0, 2.2)], .35)
        elif t == "arc":
            p.bezel("F", 3.65, sx * 2.35, 5.1, 1.15, "trim", t=.6)
            x = sx * 5.95
            p.coil(x, 0, 6.6, 10.6, 1.25)
            p.box(*xr(4.7, 7.3), 5.9, 6.7, -1.5, 1.5, "trim")
            p.box(*xr(4.7, 7.3), 10.5, 11.3, -1.5, 1.5, "trim")
            p.line(face, o, [(0, 5.7), (0, 2.2)], .5)
        elif t == "storm":
            p.tank(sx * 6.0, 0, 5.0, 10.6, 1.25)
            p.line("F", 3.05, [(sx * 3.5, 9.8), (sx * 3.5, 8.1), (sx * 2.0, 8.1), (sx * 2.0, 6.9)], .4)
            p.line(face, o, [(0, 4.3), (0, 2.2)], .45)
            for y in (4.1, 5.7):
                p.on("F", 3.65, k0 - .2, k0 + .5, y, y + .7, 0, .5, "trim")
                p.on("F", 3.65, k1 - .5, k1 + .2, y, y + .7, 0, .5, "trim")
        else:
            p.bezel("F", 3.65, sx * 2.35, 5.1, 1.3, "trim", "lens", t=.65)
            p.line("F", 3.05, [(sx * .9, 9.6), (sx * 1.9, 9.6), (sx * 1.9, 8.5), (sx * 2.9, 8.5), (sx * 2.9, 7.3), (sx * 3.9, 7.3)], .45)
            p.line("F", 2.95, [(sx * .9, 3.2), (sx * 2.3, 3.2), (sx * 2.3, 2.3), (sx * 3.8, 2.3)], .4)
            p.line(face, o, [(-1.6, 9.5), (-.5, 9.5), (-.5, 6.8), (.6, 6.8), (.6, 4.4), (1.6, 4.4), (1.6, 2.3)], .45)
            p.line("K", -2.95, [(sx * .9, 9.6), (sx * 2.3, 9.6), (sx * 2.3, 7.4), (sx * 3.8, 7.4)], .45)
        top, low = ("speed", "step_assist") if sx > 0 else ("magnet", "swift_sneak")
        if t in ("arc", "storm"):
            p.socket("F", 3.05, sx * 2.35, 8.4, top)
            p.socket("K", -2.95, sx * 2.35, 8.4, low)
        else:
            p.socket(face, o, 1.08, 8.45, top)
            p.socket(face, o, -1.08, 8.45, low)
    return p


def boots(t):
    p = Piece()
    for sx, bone in ((1, "leg_l"), (-1, "leg_r")):
        p.bone = bone
        face, s = ("L", 4.75) if sx > 0 else ("R", -4.75)

        def xr(a, b):
            return (min(sx * a, sx * b), max(sx * a, sx * b))
        p.box(*xr(.03, 4.75), .5, 6.3, -2.85, 2.85, "base")
        p.box(*xr(.03, 4.75), .5, 2.7, 2.85, 4.5, "base")
        sole = {"spark": "dark", "arc": "glow", "storm": "dark", "singularity": "glow"}[t]
        p.box(*xr(.03, 5.0), 0, .55, -3.1, 4.9, sole)
        p.box(*xr(.03, 4.85), .55, .95, -2.95, 4.75, "dark")
        cap = {"spark": "plate", "arc": "trim", "storm": "plate", "singularity": "plate"}[t]
        p.plate("T", 2.7, *xr(.4, 4.5), 2.9, 4.35, .5, cap)
        p.plate("F", 4.5, *xr(.4, 4.5), 1.0, 2.5, .5, cap)
        a0, a1 = xr(.5, 4.3)
        p.plate("F", 2.85, a0, a1, 3.2, 6.1, .6, "plate", rivets=t != "singularity")
        p.plate("K", -2.85, a0, a1, 3.0, 6.1, .5, "plate")
        p.plate(face, s, -2.6, 2.6, 3.1, 6.1, .35, "plate")
        band = {"spark": "trim", "arc": "coil", "storm": "glow", "singularity": "trim"}[t]
        p.box(*xr(.03, 5.35), 2.45, 3.15, -3.4, 3.4, band)
        if t == "arc":
            for k in range(6):
                p.box(*xr(.3 + k * .8, .65 + k * .8), 2.3, 3.3, 3.4, 3.65, "coil2")
                p.box(*xr(.3 + k * .8, .65 + k * .8), 2.3, 3.3, -3.65, -3.4, "coil2")
        if t == "storm":
            for k in range(3):
                p.box(*xr(1.9 - k * 0, 3.1), 0, 2.4 - k * .75, -3.1 - k * .75 - .75, -3.1 - k * .75, "trim")
            p.vent(face, s, -.2, 1.9, 1.0, 1.8, 3, "glow", "base", t=.45)
        if t == "singularity":
            p.on("T", 3.2, *xr(1.5, 3.4), 3.1, 4.7, 0, .35, "trim")
            p.on("T", 3.2, *xr(1.95, 2.95), 3.45, 4.35, .35, .65, "lens")
            p.on("K", -3.35, *xr(1.2, 3.8), .7, 2.4, 0, 1.0, "trim")
            p.on("K", -4.35, *xr(1.75, 3.25), 1.05, 2.05, 0, .15, "glow")
            p.line("F", 3.45, [(sx * 1.2, 5.6), (sx * 1.2, 4.4), (sx * 3.5, 4.4), (sx * 3.5, 3.6)], .4)
        if t == "spark":
            p.on(face, s, -1.9, -.7, 1.1, 2.2, 0, .45, "glow")
        p.socket(face, s + sx * .35, 0, 4.6, "feather_falling" if sx > 0 else "jump")
    return p


MAKE = dict(helmet=helmet, chestplate=chestplate, leggings=leggings, boots=boots)
BODY = [(-4, 4, 24, 32, -4, 4), (-4, 4, 12, 24, -2, 2), (4, 8, 12, 24, -2, 2), (-8, -4, 12, 24, -2, 2), (.01, 4, 0, 12, -2, 2), (-4, -.01, 0, 12, -2, 2)]


def material_color(t, mat):
    pal = {**FIXED, **PAL[t]}
    return np.array(rgb(pal[mat]))


def face_coords(ax, sign, pt, lo, hi):
    """Where each hit sits on its face: u from the viewer's left, v down from the top, and the face's size."""
    size = hi - lo
    rel = pt - lo
    u = np.select([(ax == 0) & (sign > 0), ax == 0, (ax == 2) & (sign < 0)], [size[2] - rel[:, 2], rel[:, 2], size[0] - rel[:, 0]], rel[:, 0])
    U = np.where(ax == 0, size[2], size[0])
    v = np.where(ax == 1, rel[:, 2], size[1] - rel[:, 1])
    V = np.where(ax == 1, size[2], size[1])
    return u, v, U, V


def pixel_shade(u, v, U, V, plain):
    """Pixel-art metal like the mockups: three flat tones in stepped patches, lit from the top left, with an ink outline."""
    tone = np.ones_like(u)
    if plain:
        return tone
    bu, bv = np.floor(u), np.floor(v)
    big = (U >= 1.9) & (V >= 1.9)
    reach = np.maximum(1, np.floor(np.minimum(U, V) * .55))
    tone = np.where(big & (bu + bv < reach), 1.27, tone)
    tone = np.where(big & ((np.ceil(U) - 1 - bu) + (np.ceil(V) - 1 - bv) < reach), .76, tone)
    long_u = (U >= 1.9) & (V < 1.9)
    long_v = (V >= 1.9) & (U < 1.9)
    tone = np.where(long_u & (u < U * .38), 1.22, np.where(long_u & (u > U * .76), .78, tone))
    tone = np.where(long_v & (v < V * .38), 1.22, np.where(long_v & (v > V * .76), .78, tone))
    ink = .13
    edge = ((U >= .7) & ((u < ink) | (U - u < ink))) | ((V >= .7) & ((v < ink) | (V - v < ink)))
    return np.where(edge, .42, tone)


def render(t, boxes, yaw, icons, W=520, H=760, pitch=12, arc=(79, 227, 240), span=42, center=18.5, body=BODY, alpha=False):
    cy, sy = np.cos(np.radians(yaw)), np.sin(np.radians(yaw))
    cp, sp = np.cos(np.radians(pitch)), np.sin(np.radians(pitch))
    d = np.array([-sy * cp, -sp, -cy * cp])
    right = np.array([cy, 0, -sy])
    up = np.cross(right, d)
    s, C0 = H / span, np.array([0, center, 0])
    d = np.where(np.abs(d) < 1e-9, 1e-9, d)
    best = np.full((H, W), 1e9)
    img = np.zeros((H, W, 3)) + np.linspace(.10, .055, H)[:, None, None] * np.array([1, .95, 1.35])
    cyan = np.array(arc) / 255
    for b in [(*x, "skin", "") for x in body] + boxes:
        mat = b[6]
        lo, hi = np.array([b[0], b[2], b[4]]), np.array([b[1], b[3], b[5]])
        cs = np.array([[b[i], b[2 + j], b[4 + k]] for i in (0, 1) for j in (0, 1) for k in (0, 1)]) - C0
        px_, py_ = cs @ right * s + W / 2, H / 2 - cs @ up * s
        x0, x1 = max(int(px_.min()) - 1, 0), min(int(px_.max()) + 2, W)
        y0, y1 = max(int(py_.min()) - 1, 0), min(int(py_.max()) + 2, H)
        if x0 >= x1 or y0 >= y1:
            continue
        px, py = np.meshgrid((np.arange(x0, x1) - W / 2) / s, (H / 2 - np.arange(y0, y1)) / s)
        o = C0 - d * 100 + px[..., None] * right + py[..., None] * up
        t0, t1 = (lo - o) / d, (hi - o) / d
        near, far = np.minimum(t0, t1), np.maximum(t0, t1)
        tn = near.max(-1)
        zb = best[y0:y1, x0:x1]
        hit = (tn < far.min(-1) + 1e-7) & (tn < zb)
        if not hit.any():
            continue
        ax = near[hit].argmax(-1)
        pt = o[hit] + tn[hit][:, None] * d
        sign = -np.sign(d[ax])
        shade = np.select([ax == 1, ax == 2], [np.where(sign > 0, 1.12, .5), .95], .72)[:, None]
        tex = np.floor(pt * 4)
        noise = np.abs(np.sin(tex @ np.array([12.9898, 78.233, 37.719])) * 43758.5453) % 1
        if mat.startswith("icon:"):
            col = np.tile(material_color(t, "chip"), (len(ax), 1)) * shade
            ic = icons[mat[5:]]
            u = np.where(ax == 0, (pt[:, 2] - lo[2]) / (hi[2] - lo[2]), (pt[:, 0] - lo[0]) / (hi[0] - lo[0]))
            u = np.where((ax == 0) & (sign > 0), 1 - u, u)
            u = np.where((ax == 2) & (sign < 0), 1 - u, u)
            v = (hi[1] - pt[:, 1]) / (hi[1] - lo[1])
            face_ax = int(np.argmin(hi - lo))
            m = ax == face_ax
            inset = .14
            sm = ic[np.clip(((inset + v * (1 - 2 * inset)) * 32).astype(int), 0, 31), np.clip(((inset + u * (1 - 2 * inset)) * 32).astype(int), 0, 31)]
            col[m] = sm[m][:, :3] * 1.15
        else:
            u, v, U, V = face_coords(ax, sign, pt, lo, hi)
            if mat in GLOW or mat in EMIT:
                # flat light with a brighter core and a deeper rim, in whole texels
                base = cyan if mat in GLOW else material_color(t, mat)
                rim = ((U >= 1) & ((u < .25) | (U - u < .25))) | ((V >= 1) & ((v < .25) | (V - v < .25)))
                core = (np.abs(np.floor(u * 2) / 2 + .25 - U / 2) < U * .22) & (np.abs(np.floor(v * 2) / 2 + .25 - V / 2) < V * .28)
                k = np.where(rim, .78, 1.0)[:, None] * (.62 if mat == "glow_dim" else 1.0)
                col = base[None] * k + np.where(core, .28, .08)[:, None]
            else:
                col = material_color(t, mat)[None] * pixel_shade(u, v, U, V, mat == "skin")[:, None] * shade
        img[y0:y1, x0:x1][hit] = np.clip(col, 0, 1)
        zb[hit] = tn[hit]
    out = Image.fromarray((np.clip(img, 0, 1) * 255).astype("uint8"))
    if alpha:
        out.putalpha(Image.fromarray(((best < 1e8) * 255).astype("uint8")))
    return out


def font(size):
    try:
        return ImageFont.truetype("arial.ttf", size)
    except OSError:
        return ImageFont.load_default(size)


def main(tiers):
    OUT.mkdir(parents=True, exist_ok=True)
    icons = {f.stem: np.array(Image.open(f).convert("RGBA")) / 255 for f in (OUT / "icons").glob("*.png")}
    names = dict(spark="I  Spark", arc="II  Arc", storm="III  Storm", singularity="IV  Singularity")
    W, H = 520, 760
    for t in tiers:
        pieces = {n: MAKE[n](t) for n in PIECES}
        boxes = [b for p in pieces.values() for b in p.boxes]
        chips = [b for p in pieces.values() for b in p.chips()]
        sheet = Image.new("RGB", (W * 5, H + 95), (18, 17, 26))
        dr = ImageDraw.Draw(sheet)
        for i, (label, yaw, extra) in enumerate([("Front", 0, []), ("Three-quarter", 38, []), ("Side", 90, []), ("Back", 180, []), ("With chips", 38, chips)]):
            sheet.paste(render(t, boxes + extra, yaw, icons, W, H), (i * W, 50))
            dr.text((i * W + W / 2, H + 72), label, fill=(150, 152, 168), font=font(18), anchor="mm")
        dr.text((24, 10), names[t], fill=(232, 232, 240), font=font(30))
        sheet.save(OUT / f"{t}_model_v4.png")
        print(t, {n: len(p.boxes) for n, p in pieces.items()})


if __name__ == "__main__":
    main(sys.argv[1:] or TIERS)
