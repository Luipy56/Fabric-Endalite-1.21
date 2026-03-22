---
name: fabric-loom-workflow
description: Runs and maintains this Fabric Loom Gradle project (Endalite). Covers genSources, runClient, runDatagen, and generated output under src/main/generated. Use when the user asks to run the game, regenerate data/models, refresh mappings, or troubleshoot Gradle/Loom tasks for this repo.
---

# Fabric Loom workflow (Endalite)

## JDK 21

The build uses a Gradle **Java 21 toolchain** (see `build.gradle`). If the OS only has a Java 21 **JRE** (no `javac`), Gradle downloads a full JDK via the Foojay resolver in `settings.gradle` on first use.

## Before changing versions

Edit `gradle.properties` (`minecraft_version`, `yarn_mappings`, `loader_version`, `fabric_version`) together; then sync Gradle. Confirm pins on [Fabric develop](https://fabricmc.net/develop/).

## Common Gradle tasks (repo root)

- **`./gradlew genSources`** — download/decompile sources for IDE navigation (after version bumps).
- **`./gradlew runClient`** — launch Minecraft client with this mod (dev environment).
- **`./gradlew runDatagen`** — run Fabric data generation; refreshes `src/main/generated` (models, recipes, tags, loot, etc. per `EndaliteDataGenerator`).

## Generated files

Output goes to **`src/main/generated`**. If datagen providers change, re-run **`runDatagen`** instead of manually editing generated JSON unless you intentionally want one-off overrides (then consider excluding that path from generation or adjusting the provider).

## IDE

Open/import as a **Gradle** project so Loom applies remapping and classpath correctly.
