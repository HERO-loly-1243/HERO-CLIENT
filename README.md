# HERO CLIENT — Fabric 1.21.11

A client-side utility mod project for Minecraft Java 1.21.11.

## Included
- Right Shift opens the HERO CLIENT menu.
- Displays the current multiplayer server address (or singleplayer status).
- Quick server-command buttons: `/ah`, `/sell`, `/shop`, `/shardshop`.
- `/pay` form with player-name and positive whole-number amount validation.
- Purple/cyan panel styling.

## Build
Requires JDK 21 and internet access for Gradle/Fabric dependencies:

```bash
gradle build
```

The output JAR will be in `build/libs/`.

## Important
Commands are sent to the connected server; they only work if that server provides the corresponding commands and permits the player to use them. The mod does not create server-side economy features or bypass permissions.

This source project has not been compiled or tested against a live 1.21.11 client in this environment. Dependency resolution requires access to Fabric Maven and Gradle repositories.
