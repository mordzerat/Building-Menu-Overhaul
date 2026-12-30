# Building Menu Overhaul

Browse colony industries and structures in Starsector. Filter by tags, search by name, compare build times and costs, and queue construction or upgrades.

## Installation

1. Install [LazyLib](https://fractalsoftworks.com/forum/index.php?topic=5444) and [AshLib 2.3.1](https://fractalsoftworks.com/forum/index.php?topic=30808) or a compatible newer version.
2. With Starsector closed, extract the [mod release](https://fractalsoftworks.com/forum/index.php?topic=31308) into `mods`. Check that `mod_info.json` sits directly inside the mod folder.
3. Enable Building Menu Overhaul and its dependencies in the launcher.

## Industry search

Type part of a name in the building menu. Search includes choices inside dropdowns and tolerates up to two edits. Clear the field to restore the full list with its previous sort order.

With [xCORE 1.1.0](https://github.com/mordzerat/xCORE) enabled, menus with 32 or more rows can match names on a background worker. Searches run locally if jobs are unavailable, busy or late.

## Development

Add `xCORE.jar` to the compile classpath only. Rebuild `jars/bmo.jar` to include source changes. Compile `tests/IndustrySearchTest.java` separately and run `kaysaar.bmo.buildingmenu.IndustrySearchTest` with assertions enabled (`-ea`). Run once without xCORE, then with xCORE and the `jobs` argument to simulate campaign frames.
