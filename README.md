# Building Menu Overhaul

Browse colony industries and structures in Starsector. Filter by tags, search by name, compare build times and costs, and queue construction or upgrades.

## Installation

This update requires **Building Menu Overhaul 2.2.1** for Starsector 0.98.5a-RC10. It replaces `jars/bmo.jar` and keeps your existing assets and settings.

1. Close Starsector. If needed, install [the full mod by Kaysaar](https://github.com/Kaysaar/Building-Menu-Overhaul/releases/tag/2.2.1) and its dependencies, [AshLib 2.3.1](https://github.com/Kaysaar/Kaysaar-AshLib/releases/tag/2.3.1) and [LazyLib 3.0+](https://github.com/LazyWizard/lazylib/releases).
2. Back up `jars/bmo.jar` outside the mod folder.
3. Extract [Building-Menu-Overhaul-2.2.1-xcore.1.zip](https://github.com/mordzerat/Building-Menu-Overhaul/releases/download/v2.2.1-xcore.1/Building-Menu-Overhaul-2.2.1-xcore.1.zip) into the folder containing this mod’s `mod_info.json`. Allow the existing JAR to be replaced.
4. Enable the mod and its dependencies in the launcher. Enable [xCORE 1.1.0](https://github.com/mordzerat/xCORE/releases/tag/v1.1.0) for background work.

If xCORE is disabled or busy, calculations run locally. To undo the update, close Starsector and put the original JAR back.

## Industry search

Type part of a name in the building menu. Search includes options inside dropdowns and tolerates up to two edits. Clear the field to restore the whole list in its previous sort order.

For menus with 32 or more rows, xCORE can match names on a background worker. The game thread keeps control of selection and construction.

## Development

The [release source](https://github.com/mordzerat/Building-Menu-Overhaul/tree/v2.2.1-xcore.1) targets Java 17. The update was built and tested with Mikohime’s JDK 28 beta, build 29. Add `xCORE.jar` to the compile classpath alongside Starsector and the mod dependencies. Keep xCORE classes out of `bmo.jar`.

Compile the programs in `tests` separately. Run them with assertions enabled (`-ea`) both with and without xCORE on the runtime classpath. Pass `jobs` with xCORE enabled to simulate campaign frames.
