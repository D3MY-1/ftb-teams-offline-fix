# FTB Teams Offline Fix

A Minecraft mod that patches FTB Teams to work correctly on offline mode servers. Supports both **Forge** and **Fabric** loaders.

## Problem

FTB Teams fails on offline mode servers because of UUID mismatches. On offline servers, players have different UUIDs than their online account UUIDs. When FTB Teams tries to look up the local player using their login UUID, it fails to find them in the known players list (which uses server-assigned UUIDs), causing this error shown on the client:

```
Team data has not been received from the server!
FTB Teams will not function correctly.
Check server log for errors, and ensure your server is in online mode.
```

This breaks FTB Teams functionality and any mods that depend on it (like FTB Quests).

## Solution

This mod uses Mixins to patch the client-side `ClientTeamManagerImpl.initSelfDetails()` method. The patch implements a dual-fallback lookup mechanism:

1. **First attempt**: UUID-based lookup (standard online mode behavior)
2. **Fallback**: If UUID lookup fails (offline mode, UUID mismatch, or null UUID), falls back to username-based lookup

This allows FTB Teams to correctly identify players on offline servers by matching their username instead of relying solely on UUID matching.

## Installation


This is a client-side mod. You only need to install it on the client, not on the server.

1. Download the appropriate JAR file for your mod loader from the releases:
   - Forge: `ftb-teams-offline-fix-<version>-forge.jar`
   - Fabric: `ftb-teams-offline-fix-<version>-fabric.jar`
2. Place the JAR in your Minecraft **client** `mods/` folder alongside FTB Teams



## Building

This project uses a multi-project Gradle setup with separate builds for each mod loader:

```bash
# Build all loaders
./gradlew build

# Build Forge only
./gradlew :forge:build

# Build Fabric only
./gradlew :fabric:build
```

The output JARs will be in:
- Forge: `forge/build/libs/ftb-teams-offline-fix-<version>-forge.jar`
- Fabric: `fabric/build/libs/ftb-teams-offline-fix-<version>-fabric.jar`

## Project Structure

- **common/**: Shared Mixin code targeting `ClientTeamManagerImpl`
- **forge/**: Forge-specific loader implementation
- **fabric/**: Fabric-specific loader implementation

The Mixin is registered as a client-side mixin in both loaders.

## License

MIT