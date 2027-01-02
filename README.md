# OK Progressions

[![CurseForge Downloads](https://cf.way2muchnoise.eu/full_1527501_downloads.svg)](https://www.curseforge.com/minecraft/mc-mods/okprogressions)
[![Supported Minecraft Versions](https://cf.way2muchnoise.eu/versions/For%20MC_1527501_all.svg)](https://www.curseforge.com/minecraft/mc-mods/okprogressions)
[![Modrinth](https://img.shields.io/modrinth/dt/SpMmbnC1?logo=modrinth&label=Modrinth)](https://modrinth.com/mod/SpMmbnC1)
[![Build](https://github.com/Shigure-Ruiseki/OKProgressions/actions/workflows/build-and-test.yml/badge.svg)](https://github.com/Shigure-Ruiseki/OKProgressions/actions/workflows/build-and-test.yml)
[![JitPack](https://jitpack.io/v/Shigure-Ruiseki/OKProgressions.svg)](https://jitpack.io/#Shigure-Ruiseki/OKProgressions)

**OK Progressions** is a collection of gameplay additions, resources, automation blocks, and utility equipment for **Minecraft 1.7.10**. It is maintained for the GregTech: New Horizons (GTNH) modding ecosystem.

## Features

- **Automation and farming** — Cobblestone Generators, Botany Pot, Growth Crystals, and Mycelium Seeds.
- **Resources and materials** — Tiny Coal, Ender Ore, Ender Dust, Charcoal Block, Bone Block, and Flint Block.
- **Items and equipment** — Emerald Apple, Diamond Apple, Party Pickaxe, vanilla-style Paxel, Stone Stick, and Torch.
- **Building and utility blocks** — Reinforced Obsidian and Reinforced Glass.

## Requirements

Minecraft **1.7.10**, Minecraft Forge **10.13.4.1614**, and the following required dependencies:

| Dependency | Minimum version |
| --- | ---: |
| [GTNHLib](https://github.com/GTNewHorizons/GTNHLib) | `0.12.32` |
| [Palettized](https://github.com/GTNewHorizons/Palettized) | `0.1.3` |
| [ModularUI2](https://github.com/GTNewHorizons/ModularUI2) | `2.3.94-1.7.10` |
| [OKCore](https://github.com/Shigure-Ruiseki/OKCore) | `27.01.02.0` |

Optional integrations with Baubles-Expanded, NotEnoughItems, and Waila are supported when those mods are installed.

## Installation

1. Install Minecraft 1.7.10 with Forge `10.13.4.1614`.
2. Install all required dependencies listed above.
3. Put the OK Progressions JAR and dependency JARs in the instance's `mods` directory.
4. Launch the game. Optional integrations are detected automatically.

## Downloads

- [CurseForge](https://www.curseforge.com/minecraft/mc-mods/okprogressions)
- [Modrinth](https://modrinth.com/mod/SpMmbnC1)
- [GitHub Releases](https://github.com/Shigure-Ruiseki/OKProgressions/releases)

## Development

The project uses the [GTNH Gradle conventions](https://github.com/GTNewHorizons/ExampleMod1.7.10). Build locally with:

```bash
./gradlew --no-configuration-cache build
```

Apply formatting before building with:

```bash
./gradlew --no-configuration-cache spotlessApply build
```

Dependency versions are maintained in `dependencies.gradle`.

## License

See [LICENSE](LICENSE).
