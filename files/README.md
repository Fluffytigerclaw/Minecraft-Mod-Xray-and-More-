# Minecraft Client Mod (Fabric)

A comprehensive client-side Fabric mod for Minecraft 1.20.1 featuring various gameplay enhancements.

## Features

### 🚀 Speed
- Increases player movement speed
- Adjustable multiplier (1.0x to 10.0x)
- Toggle on/off in GUI

### 👁️ Xray
- See through blocks to find ores
- Customizable ore visibility:
  - Diamonds
  - Emeralds
  - Gold
  - Iron
  - Coal
  - Redstone
  - Lapis
- Also shows chests and spawners
- Includes fullbright for better visibility

### ⚔️ Kill Aura
- Automatically attacks nearby entities
- Adjustable range (1-6 blocks)
- Configurable attack delay
- Target players (toggle)
- Target mobs (toggle)

### 🕊️ Fly
- Creative-style flight in survival
- Adjustable fly speed (0.5x to 5.0x)
- Use space to go up, shift to go down

### ⛏️ Speed Mine
- Increases block breaking speed
- Adjustable multiplier (1.0x to 10.0x)
- Works with all blocks

## Installation

### Prerequisites
- Java 17 or higher
- Minecraft 1.20.1
- Fabric Loader 0.15.6 or higher
- Fabric API

### Building from Source

1. Clone or download this repository

2. Open a terminal in the mod directory

3. Build the mod:
   ```bash
   ./gradlew build
   ```
   On Windows:
   ```cmd
   gradlew.bat build
   ```

4. The compiled JAR will be in `build/libs/clientmod-1.0.0.jar`

5. Copy the JAR to your `.minecraft/mods` folder

### Installing Pre-built

1. Download the latest release JAR
2. Place it in your `.minecraft/mods` folder
3. Make sure Fabric API is also installed

## Usage

### Opening the GUI
- Press **Left Shift** to open the mod menu
- Use the tabs at the top to switch between features
- Each feature has its own settings page

### Speed Tab
- Toggle: Enable/disable speed boost
- Slider: Adjust speed multiplier (1.0x - 10.0x)

### Xray Tab
- Toggle: Enable/disable xray
- Show Ores: Master toggle for all ores
- Individual toggles for each ore type

### Kill Aura Tab
- Toggle: Enable/disable kill aura
- Range: Attack range in blocks (1-6)
- Delay: Attack speed in ticks (0-20)
- Target Players: Attack other players
- Target Mobs: Attack hostile mobs

### Fly Tab
- Toggle: Enable/disable flight
- Fly Speed: Flight speed multiplier (0.5x - 5.0x)
- Controls: Space (up), Shift (down), WASD (movement)

### Speed Mine Tab
- Toggle: Enable/disable speed mining
- Mine Speed: Breaking speed multiplier (1.0x - 10.0x)

## Configuration

Settings are automatically saved to `.minecraft/config/clientmod.json`

The config file is in JSON format and can be edited manually if needed:

```json
{
  "speedEnabled": false,
  "speedMultiplier": 2.0,
  "xrayEnabled": false,
  "showDiamonds": true,
  ...
}
```

## Development

### Project Structure
```
minecraft-mod/
├── src/main/
│   ├── java/com/example/clientmod/
│   │   ├── ClientMod.java           # Main mod class
│   │   ├── config/
│   │   │   └── ModConfig.java       # Configuration system
│   │   ├── features/                # Feature implementations
│   │   │   ├── SpeedFeature.java
│   │   │   ├── XrayFeature.java
│   │   │   ├── KillAuraFeature.java
│   │   │   ├── FlyFeature.java
│   │   │   └── SpeedMineFeature.java
│   │   ├── gui/
│   │   │   └── ModScreen.java       # GUI implementation
│   │   └── mixin/                   # Mixin classes
│   │       ├── BlockMixin.java
│   │       ├── ClientPlayerEntityMixin.java
│   │       └── GameRendererMixin.java
│   └── resources/
│       ├── fabric.mod.json          # Mod metadata
│       ├── clientmod.mixins.json    # Mixin config
│       └── assets/clientmod/
│           └── lang/en_us.json      # Translations
├── build.gradle                     # Build configuration
├── gradle.properties               # Mod properties
└── settings.gradle                 # Gradle settings
```

### Adding New Features

1. Create a new feature class in `features/` package
2. Add configuration options to `ModConfig.java`
3. Initialize the feature in `ClientMod.java`
4. Add GUI controls in `ModScreen.java`
5. Create mixins if needed

### Mixins Explained

**BlockMixin**: Modifies block rendering for xray functionality
**ClientPlayerEntityMixin**: Modifies block breaking speed
**GameRendererMixin**: Adds fullbright for xray

## Technical Details

- **Minecraft Version**: 1.20.1
- **Fabric Loader**: 0.15.6+
- **Fabric API**: 0.92.0+1.20.1
- **Yarn Mappings**: 1.20.1+build.10
- **Java**: 17+

## Compatibility

This mod is client-side only and should work on:
- Singleplayer
- Multiplayer servers (if allowed)
- Realms (if allowed)

**Note**: Using this mod on servers may violate their terms of service. Always check server rules before using client modifications.

## License

This mod is provided as-is for educational purposes. Use responsibly.

## Troubleshooting

### Mod doesn't load
- Ensure Fabric Loader and Fabric API are installed
- Check that you're using Minecraft 1.20.1
- Verify Java 17+ is installed

### GUI doesn't open
- Try rebinding the key in Minecraft's controls menu
- Check for key conflicts with other mods

### Features don't work
- Make sure the feature is enabled in the GUI
- Check the config file for correct values
- Some features may not work on certain servers

### Build errors
- Ensure you have Java 17 or higher
- Delete the `.gradle` folder and try again
- Run `./gradlew clean` before building

## Credits

Built with Fabric toolchain and APIs.
