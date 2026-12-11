# BlocksRemaining

[![Build](https://github.com/Dream23322/BlocksRemaining/actions/workflows/build.yml/badge.svg)](https://github.com/Dream23322/BlocksRemaining/actions/workflows/build.yml)
[![Latest release](https://img.shields.io/github/v/release/Dream23322/BlocksRemaining)](https://github.com/Dream23322/BlocksRemaining/releases/latest)
[![License: GPL-3.0](https://img.shields.io/badge/License-GPL--3.0-blue.svg)](LICENSE)

Client-only inventory counter for the current Minecraft 1.8.9 Ornithe/Fabric-based OneClient and OneConfig V1. Built against OneConfig 1.11.2 and Fabric Loader 0.19.3, on Java 25.

## Install

1. Use a current OneClient 1.8.9 Ornithe instance with OneConfig 1.11.2 or later already installed.
2. Download the latest remapped JAR from [Releases](https://github.com/Dream23322/BlocksRemaining/releases/latest) (or build it yourself, see [Build](#build)) and put `blocksremaining-<version>+mc1.8.9.jar` in that instance's `mods` folder. Do not install the `-sources.jar` file.
3. Remove any older BlocksRemaining JAR from the mods folder to avoid a duplicate-mod error.
4. Launch the game, press Right Shift to open OneConfig, and find **Blocks Remaining HUD**. Use the HUD editor to move and scale it; its options include text, background, colours and count modes. It defaults to white `[64]`-style text on a black background.

No support is claimed for older OneConfig V0/Forge clients or ordinary legacy Fabric setups without OneConfig V1 and its dependencies. Update an older OneClient installation before trying this build.

## Counting

Defaults to counting `BlockItem` stacks in the 36 main inventory and hotbar slots, not equipped armour, crafting slots, containers or ender chests. Doors, signs and other placeable items which are not `BlockItem` instances are not included. This is an inventory count, not a measure of server-side block placement limits.

Options: text format (`%blocks%`), entire inventory/hotbar/selected stack, selected type only (including matching metadata), hide when empty; background visibility/colour, font and other styling and position are provided by OneConfig's HUD editor. Example previews use 64 blocks. The selected-type filter shows zero when a block is not held. The selected-stack mode always counts the held stack and ignores the selected-type switch.

## Thresholds

All three threshold features are off by default. Enable yellow and/or red warning colours separately, then set their threshold values in the **Thresholds** category. Colours apply only when the count is strictly below the specified value. Red takes priority if both conditions match. When neither matches, the regular configured text colour is used. Threshold colours do not permanently change your chosen text colour.

Enable **Only show below threshold** and set **Show below** to hide the HUD at or above that count. The separate **Hide when empty** setting still applies, so if both are enabled the HUD is hidden at zero. The HUD stays visible while configuring its position. Threshold defaults are yellow below 64, red below 16 and show below 64; all are configurable from 0 to 2305.

## Build

Requires JDK 25. On Windows run `gradlew.bat build`; on macOS/Linux run `./gradlew build`. Use the remapped JAR in `build/libs` without the `-sources` suffix. Run `./gradlew test` to run the counter logic tests. The project uses the official Ornithe mod template and includes `mappings/feather-overrides.tiny` from Polyfrost/EvergreenHUD (GPL-3.0). See LICENSE. OneConfig and its dependencies are provided separately by the client, not bundled.

## Releases

Every push to `main` and every pull request runs the [Build workflow](.github/workflows/build.yml), which compiles the mod and runs the unit tests. Pushing a version tag runs the [Release workflow](.github/workflows/release.yml), which verifies that the tag matches `version` in `gradle.properties`, builds the JARs, and publishes a GitHub release with generated notes:

```sh
git tag v1.1.0
git push origin v1.1.0
```

A release can also be republished from the Actions tab with **Release → Run workflow** by supplying an existing tag. Each release includes a `SHA256SUMS.txt` file for verifying downloaded JARs.

## Testing limits

The included unit tests exercise counting logic. The JAR still needs an in-game test in the target OneClient installation to verify UI, rendering, persistence, and interactions with that installation's other mods.
