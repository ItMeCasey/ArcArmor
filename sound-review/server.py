"""The Arc Armor sound chooser: python sound-review/server.py, then open http://127.0.0.1:8808

Saving a choice converts that take to mono OGG in the mod's assets and points sounds.json at it. Every take so far is a sound from Arc Effects; take 0 is what the mod plays until
something else is chosen. New takes dropped into takes/ as <sound>__<n>.mp3 or .ogg appear on the page.
"""
import http.server
import json
import subprocess
from pathlib import Path

HERE = Path(__file__).resolve().parent
TAKES = HERE / "takes"
ASSETS = HERE.parent / "version-26.3/src/main/resources/assets/arcarmor"
SOUNDS = {
    "shield_hit": "Shield hit",
    "shield_break": "Shield break",
    "pushback": "Pushback",
    "flight_start": "Flight start",
    "flight_loop": "Flight loop",
    "flight_stop": "Flight stop",
    "low_power": "Low power",
    "last_stand": "Last Stand",
    "equip_spark": "Equip: Spark",
    "equip_arc": "Equip: Arc",
    "equip_storm": "Equip: Storm",
    "equip_singularity": "Equip: Singularity",
    "thorns_zap": "Thorns zap"
}
CHOICES = TAKES / "choices.json"
DEFAULTS = TAKES / "defaults.json"


def choices():
    return json.loads(CHOICES.read_text()) if CHOICES.exists() else {}


def takes(sound):
    return sorted(p.name for p in TAKES.glob(f"{sound}__*") if p.suffix in (".mp3", ".ogg"))


def choose(sound, take):
    if sound not in SOUNDS or take not in takes(sound):
        raise ValueError(take)
    index = ASSETS / "sounds.json"
    data = json.loads(index.read_text())
    if not DEFAULTS.exists():
        DEFAULTS.write_text(json.dumps(data, indent=2))
    if "__0." in take:
        data[sound] = json.loads(DEFAULTS.read_text())[sound]
    else:
        out = ASSETS / "sounds" / f"{sound}.ogg"
        out.parent.mkdir(exist_ok=True)
        subprocess.run(["ffmpeg", "-loglevel", "error", "-y", "-i", str(TAKES / take), "-ac", "1", "-ar", "44100",
                        "-af", "silenceremove=start_periods=1:start_threshold=-45dB", "-c:a", "libvorbis", "-q:a", "4", str(out)], check=True)
        data[sound]["sounds"] = [{"name": f"arcarmor:{sound}", "volume": 1.0 if sound == "last_stand" else 0.6}]
    index.write_text(json.dumps(data, indent=2))
    CHOICES.write_text(json.dumps({**choices(), sound: take}, indent=2))


class Handler(http.server.SimpleHTTPRequestHandler):
    def __init__(self, *args, **kwargs):
        super().__init__(*args, directory=str(HERE), **kwargs)

    def log_message(self, *args):
        pass

    def send(self, data):
        body = json.dumps(data).encode()
        self.send_response(200)
        self.send_header("Content-Type", "application/json")
        self.send_header("Content-Length", str(len(body)))
        self.end_headers()
        self.wfile.write(body)

    def state(self):
        chosen = choices()
        return [{"id": k, "label": v, "takes": takes(k), "chosen": chosen.get(k)} for k, v in SOUNDS.items()]

    def do_GET(self):
        if self.path == "/state":
            self.send(self.state())
        else:
            super().do_GET()

    def do_POST(self):
        if self.path != "/choose" or self.headers.get_content_type() != "application/json":
            return self.send_error(400)
        body = json.loads(self.rfile.read(int(self.headers["Content-Length"])))
        choose(body["sound"], body["take"])
        self.send(self.state())


http.server.ThreadingHTTPServer(("127.0.0.1", 8808), Handler).serve_forever()
