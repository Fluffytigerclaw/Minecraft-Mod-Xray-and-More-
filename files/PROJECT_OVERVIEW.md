# Minecraft Client Mod - Project Overview

## 📋 Project Summary

This is a comprehensive Fabric mod for Minecraft 1.20.1 that adds multiple client-side gameplay enhancements accessible through a custom GUI.

**Key Features:**
- 🚀 Speed boost
- 👁️ Xray vision
- ⚔️ Kill aura (auto-attack)
- 🕊️ Creative flight
- ⛏️ Speed mining

## 🗂️ Complete File Structure

```
minecraft-mod/
│
├── 📄 Documentation
│   ├── README.md                    # Main documentation
│   ├── BUILD_INSTRUCTIONS.md        # How to build the mod
│   ├── FEATURES.md                  # Detailed feature guide
│   ├── PROJECT_OVERVIEW.md          # This file
│   └── LICENSE                      # MIT License
│
├── ⚙️ Build Configuration
│   ├── build.gradle                 # Gradle build script
│   ├── gradle.properties            # Project properties
│   ├── settings.gradle              # Gradle settings
│   ├── gradlew                      # Unix wrapper script
│   ├── gradlew.bat                  # Windows wrapper script
│   └── gradle/wrapper/
│       └── gradle-wrapper.properties
│
└── 💻 Source Code
    └── src/main/
        ├── java/com/example/clientmod/
        │   ├── ClientMod.java                      # Main mod entry point
        │   │
        │   ├── config/
        │   │   └── ModConfig.java                  # Configuration system
        │   │
        │   ├── features/                           # Feature implementations
        │   │   ├── SpeedFeature.java               # Speed boost logic
        │   │   ├── XrayFeature.java                # Xray ore detection
        │   │   ├── KillAuraFeature.java            # Auto-attack system
        │   │   ├── FlyFeature.java                 # Flight controls
        │   │   └── SpeedMineFeature.java           # Fast mining
        │   │
        │   ├── gui/
        │   │   └── ModScreen.java                  # GUI interface
        │   │
        │   └── mixin/                              # Minecraft mixins
        │       ├── BlockMixin.java                 # Block rendering (xray)
        │       ├── ClientPlayerEntityMixin.java    # Mining speed
        │       └── GameRendererMixin.java          # Fullbright
        │
        └── resources/
            ├── fabric.mod.json                     # Mod metadata
            ├── clientmod.mixins.json               # Mixin configuration
            └── assets/clientmod/
                └── lang/
                    └── en_us.json                  # English translations
```

## 🔧 Technical Architecture

### Core Components

#### 1. ClientMod.java
- **Purpose**: Main mod initialization
- **Responsibilities**:
  - Register keybindings
  - Initialize all features
  - Load configuration
  - Set up tick events
- **Key Methods**:
  - `onInitializeClient()`: Entry point
  - Feature getters for access

#### 2. ModConfig.java
- **Purpose**: Persistent configuration
- **Storage**: JSON file in `.minecraft/config/`
- **Features**:
  - Auto-save/load
  - Type-safe settings
  - Default values

#### 3. Feature Classes
Each feature is self-contained:
- **SpeedFeature**: Modifies movement attributes
- **XrayFeature**: Manages visible block list
- **KillAuraFeature**: Entity targeting and attacking
- **FlyFeature**: Flight ability control
- **SpeedMineFeature**: Mining speed modification

#### 4. ModScreen.java
- **Purpose**: User interface
- **Features**:
  - Tab-based navigation
  - Checkboxes for toggles
  - Sliders for values
  - Auto-save on close

#### 5. Mixins
- **BlockMixin**: Intercepts block rendering
- **ClientPlayerEntityMixin**: Modifies mining speed
- **GameRendererMixin**: Adds fullbright effect

## 🔄 Data Flow

```
User Presses Left Shift
        ↓
ClientMod detects key
        ↓
Opens ModScreen GUI
        ↓
User adjusts settings
        ↓
Settings saved to ModConfig
        ↓
Config persisted to JSON
        ↓
Features read config every tick
        ↓
Features apply effects
```

## 🎮 Feature Implementation Details

### Speed Boost
```
Speed Feature → EntityAttribute Modifier → Player Speed
```
- Uses Minecraft's attribute system
- Applies temporary modifier
- Updates dynamically

### Xray
```
BlockMixin → shouldDrawSide() → Block Visibility Decision
GameRendererMixin → Night Vision → Fullbright
```
- Intercepts rendering
- Hides non-valuable blocks
- Shows selected ores

### Kill Aura
```
Tick Event → Find Target → Face Target → Attack
```
- Scans entities each tick
- Calculates closest valid target
- Rotates player view
- Triggers attack

### Fly
```
Fly Feature → Player Abilities → Custom Velocity
```
- Enables flight ability
- Overrides movement
- Custom speed control

### Speed Mine
```
ClientPlayerEntityMixin → getBlockBreakingSpeed() → Modified Speed
```
- Intercepts breaking calculation
- Multiplies by configured value
- Returns boosted speed

## 📊 Configuration Schema

```json
{
  "speedEnabled": boolean,
  "speedMultiplier": float (1.0-10.0),
  
  "xrayEnabled": boolean,
  "showOres": boolean,
  "showDiamonds": boolean,
  "showEmeralds": boolean,
  "showGold": boolean,
  "showIron": boolean,
  "showCoal": boolean,
  "showRedstone": boolean,
  "showLapis": boolean,
  
  "killAuraEnabled": boolean,
  "killAuraRange": float (1.0-6.0),
  "killAuraDelay": int (0-20),
  "killAuraPlayers": boolean,
  "killAuraMobs": boolean,
  
  "flyEnabled": boolean,
  "flySpeed": float (0.5-5.0),
  
  "speedMineEnabled": boolean,
  "speedMineMultiplier": float (1.0-10.0)
}
```

## 🛠️ Build Process

```
Source Files (.java)
        ↓
Gradle Build
        ↓
Compile Java
        ↓
Process Resources
        ↓
Apply Mixins
        ↓
Package JAR
        ↓
build/libs/clientmod-1.0.0.jar
```

## 🎯 Development Guidelines

### Adding a New Feature

1. **Create Feature Class**
   ```java
   public class MyFeature {
       private final ModConfig config;
       public void tick(MinecraftClient client) { ... }
   }
   ```

2. **Add to Config**
   ```java
   public boolean myFeatureEnabled = false;
   public float myFeatureSetting = 1.0f;
   ```

3. **Initialize in ClientMod**
   ```java
   private MyFeature myFeature;
   myFeature = new MyFeature(config);
   ```

4. **Add GUI Controls**
   ```java
   private void initMyFeatureTab(int x, int y) {
       // Add checkboxes and sliders
   }
   ```

5. **Create Mixin (if needed)**
   ```java
   @Mixin(TargetClass.class)
   public class MyMixin { ... }
   ```

### Code Style
- Use descriptive variable names
- Comment complex logic
- Follow Java conventions
- Keep methods focused

### Testing
1. Build the mod
2. Run with `./gradlew runClient`
3. Test each feature
4. Verify settings persist

## 📦 Dependencies

### Runtime
- **Minecraft**: 1.20.1
- **Fabric Loader**: 0.15.6+
- **Fabric API**: 0.92.0+1.20.1

### Build
- **Java**: 17+
- **Gradle**: 8.5
- **Fabric Loom**: 1.5

## 🔐 Security Notes

- Client-side only (no server modifications)
- May be detected by anti-cheat
- Always check server rules
- Use responsibly

## 🚀 Performance Considerations

- **Low Impact**: Speed, Fly, Speed Mine
- **Medium Impact**: Kill Aura (entity scanning)
- **High Impact**: Xray (rendering changes)

### Optimization Tips
- Disable unused features
- Lower xray ore count
- Reduce kill aura range
- Use moderate multipliers

## 🐛 Common Issues & Solutions

### Build Failures
- **Cause**: Wrong Java version
- **Fix**: Install Java 17+

### Features Not Working
- **Cause**: Feature disabled
- **Fix**: Enable in GUI

### GUI Won't Open
- **Cause**: Key conflict
- **Fix**: Rebind in controls

### Config Not Saving
- **Cause**: Permission issues
- **Fix**: Check file permissions

## 📈 Future Enhancement Ideas

- [ ] Custom keybinds per feature
- [ ] Profiles (save/load settings)
- [ ] More xray options (custom blocks)
- [ ] Kill aura whitelist/blacklist
- [ ] Flight modes (creative, spectator)
- [ ] Automated mining patterns
- [ ] In-game notifications
- [ ] HUD overlay for active features

## 📚 Learning Resources

### Fabric Development
- [Fabric Wiki](https://fabricmc.net/wiki/)
- [Fabric API Docs](https://maven.fabricmc.net/)
- [Yarn Mappings](https://github.com/FabricMC/yarn)

### Minecraft Modding
- [Minecraft Wiki](https://minecraft.fandom.com/)
- [Forge Docs](https://docs.minecraftforge.net/) (concepts apply)

### Java & Gradle
- [Java Documentation](https://docs.oracle.com/en/java/)
- [Gradle User Guide](https://docs.gradle.org/)

## 🤝 Contributing

Contributions welcome! Please:
1. Fork the repository
2. Create a feature branch
3. Test thoroughly
4. Submit pull request

## 📄 License

This project is licensed under the MIT License - see LICENSE file for details.

## ⚠️ Disclaimer

This mod is for educational purposes. Use at your own risk. The developers are not responsible for any consequences of using this mod on multiplayer servers.

---

**Version**: 1.0.0  
**Last Updated**: 2025  
**Minecraft Version**: 1.20.1  
**Fabric Loader**: 0.15.6+
