# Building Menu Overhaul

**Unofficial fork** maintained by [mordzerat](https://github.com/mordzerat/Building-Menu-Overhaul). Original mod by [Kaysaar](https://github.com/Kaysaar/Building-Menu-Overhaul).

Search, filter and compare colony industries, then queue construction or upgrades.

[Download 2.2.3](https://github.com/mordzerat/Building-Menu-Overhaul/releases/tag/v2.2.3) · [SHA-256](https://github.com/mordzerat/Building-Menu-Overhaul/releases/download/v2.2.3/SHA256SUMS.txt) · Starsector 0.98.5a-RC10

## Installation

1. Close Starsector and move any previous copy of Building Menu Overhaul out of `mods`.
2. Extract [Building.Menu.Overhaul.zip](https://github.com/mordzerat/Building-Menu-Overhaul/releases/download/v2.2.3/Building.Menu.Overhaul.zip) into `mods`. Check that `mod_info.json` and `jars/bmo.jar` are inside the same mod folder.
3. Install [AshLib 2.3.4](https://github.com/mordzerat/Kaysaar-AshLib/releases/tag/v2.3.4). Enable the mod and its dependencies in the launcher.

To use additional CPU cores, enable [xCORE](https://github.com/mordzerat/xCORE/releases/latest) 2.2.6 or newer (requires Java 28). Calculations run locally when xCORE is unavailable.

## Features

### Industry search

Type part of a name in the building menu. Search includes options inside dropdowns and tolerates up to two edits. Clear the field to restore the whole list in its previous sort order.

For menus with 32 or more rows, xCORE can match names on a background worker. The game thread keeps control of selection and construction.

## Verification

Run `python tools/verify.py` with Python 3.9 or later to check the manifest, version links and runtime JAR. To check a release, download the ZIP and `SHA256SUMS.txt` into the same folder and pass the ZIP path as the final argument.

## Development

The release was compiled with Mikohime’s JDK 28 beta, build 29, targeting Java 17.

Add Starsector, the mod dependencies and `xCORE.jar` to the compile classpath. Keep xCORE classes out of the mod JAR.

Compile the standalone programs in `tests` separately. Run them with assertions enabled (`-ea`) both with and without xCORE.

Work on `main` in [this fork](https://github.com/mordzerat/Building-Menu-Overhaul). Keep upstream read-only. Never submit pull requests to the original AoTD repositories or companion libraries.
