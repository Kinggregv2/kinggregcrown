# kinggregcrown

Makes king_greg_v wear a crown: a client-side Fabric mod that gives one player's netherite helmet the crown texture.

For Minecraft 1.21.11, 26.1, 26.1.1, 26.1.2, 26.2, 26.3 and 26.4, one jar each (`kinggregcrown-VERSION+MINECRAFT-fabric.jar`, from [Releases](../../releases)). No Fabric API needed. On MC OS, the launcher installs the jar for your instance's Minecraft version.

## Building

Needs Java 25 to run Gradle. [Stonecutter](https://stonecutter.kikugie.dev/) builds one jar per Minecraft version:

```bash
./gradlew build
```

The jars are written to `versions/<minecraft>/build/libs/`. Every merge to `main` publishes a release with all jars and `builds.json`.

## Licence

CC0-1.0. See [LICENSE](LICENSE).
