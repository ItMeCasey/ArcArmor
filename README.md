# Arc Armor

[![Discord](https://img.shields.io/badge/Discord-Join-5865F2?logo=discord&logoColor=white)](https://discord.gg/vvZw5aB37R)

An addon for [Arc Driller](https://github.com/ItMeCasey/ArcDriller). Powered armor in four tiers, with an energy shield that
absorbs damage, enchantments as chips, pushback and creative flight.

Requires Arc Driller and [Barely Core](https://www.curseforge.com/minecraft/mc-mods/barely-core). First target: NeoForge 26.3.

Layout: `common/` (plain Java), `version-26.3/` (Minecraft code), `neoforge-26.3/` (the loader entry and build). Design is in
[PLAN.md](PLAN.md), art prompts in [art/PROMPTS.md](art/PROMPTS.md), progress in [PROJECT_STATUS.md](PROJECT_STATUS.md).

In `neoforge-26.3` (Java 25). Barely Core and Arc Driller come from the private Maven (`IMC_MAVEN_USER` and `IMC_MAVEN_PASSWORD`):

    ./gradlew build
    ./gradlew test runGameTestServer -PdevTools

The self test ends with `SELFTEST DONE failures=0`. Gradle still reports the run as failed, because the test stops the
server itself, so read the log line.
