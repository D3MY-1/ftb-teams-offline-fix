# FTB Teams Offline Fix

A Forge mod that patches FTB Teams to work correctly on offline mode Minecraft servers.

## Problem

By design, FTB Teams does not function on offline mode servers because it relies on player UUIDs for identification. On offline servers, player UUIDs can be null or different, causing the mod to fail with an error message like:

```
Local player id <uuid> was not found in the known players list! FTB Teams will not be able to function correctly!
```

## Solution

This mod uses Mixins to patch the `ClientTeamManagerImpl.initSelfDetails()` method in FTB Teams. The patch adds a fallback mechanism:

1. **Online Mode**: Uses UUID-based player lookup (original behavior)
2. **Offline Mode**: Falls back to username-based player lookup when UUID is null

## Installation

1. Build the mod using `./gradlew build`
2. The output JAR will be in `build/libs/`
3. Place the JAR in your Minecraft `mods/` folder **on both client and server** alongside FTB Teams

**Important**: Since FTB Teams manages team data on the server, you must install this mod on **both the client and the server** for it to work properly with mods like FTB Quests that depend on team data.

## Requirements

- Minecraft 1.20.1
- Forge 47.0.1 or higher
- FTB Teams 2001.3.0 or higher

## Building

```bash
./gradlew build
```

## Technical Details

The mod injects into the `initSelfDetails` method of `ClientTeamManagerImpl` and:
- Checks if the player UUID is not null (online mode)
- If null, searches the known players list by username instead
- Provides appropriate logging for both modes

## License

MIT

## Credits

- Original FTB Teams by FTB Team
- Offline fix implementation by d3my
