# Summoner's Gift

A Minecraft mod for Fabric and NeoForge, built with
[hybrid-gradle](https://github.com/hybridlabs/hybrid-gradle).

Summoner's Gift requires [Hybrid API](https://github.com/hybridlabs/hybrid-api) and integrates
with [Hybrid Aquatic](https://modrinth.com/mod/hybrid-aquatic) and
[Fantastic Fishery](https://modrinth.com/mod/fantastic-fishery) when they are installed.

## Layout

| Path | Contents |
| --- | --- |
| `common` | Code shared by both loaders, compiled into each loader's jar |
| `fabric` | The Fabric entrypoint and platform implementation |
| `neoforge` | The NeoForge entrypoint and platform implementation |
| `hybrid-api` | The Hybrid API submodule, built from source in place of its published jar |

The build scripts only list what is specific to the mod. Everything else — Minecraft, mappings,
loaders, Kotlin runtimes, runs, repositories and publishing — comes from hybrid-gradle.

- `SummonersGift.init()` in common is called by each loader's entrypoint.
- `PlatformHelper` is how common code asks the loader for something. Each loader implements it
  and names the implementation in `META-INF/services`.
- Mixins live in `common/src/main/java` and are listed in `summoners_gift.mixins.json`, which
  `fabric.mod.json` and `neoforge.mods.toml` both load.

## Running

    ./gradlew build
    ./gradlew :fabric:runClient
    ./gradlew :neoforge:runClient

In IntelliJ, set "Build and run using" to Gradle, otherwise the metadata placeholders are not
expanded.

## Publishing

1. Set `modrinth_id` and `curseforge_id` in `gradle.properties`.
2. Bump `version`, and add a `## [<version>]` section to `CHANGELOG.md`.
3. `./gradlew publishMods -PdryRun` to check, then `./gradlew publishMods`.

Each loader lists its required and optional mods in `publishMods.platforms.configureEach` in its
build script.
