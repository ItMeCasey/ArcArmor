#!/usr/bin/env bash
# Opens a fresh world with every Arc Armor feature set up to try by hand.
cd "$(dirname "$0")/../neoforge-26.3" || exit 1
python "$HOME/.claude/tools/showcase-options.py" run
ARCARMOR_SHOWCASE=1 bash "$HOME/.claude/tools/gradle-slot.sh" ./gradlew runClient -PdevTools --no-daemon
