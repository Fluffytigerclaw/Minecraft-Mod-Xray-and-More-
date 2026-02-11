# Build Instructions

## Quick Start

### Prerequisites
1. Install Java 17 or higher
   - Download from: https://adoptium.net/
   - Verify: `java -version` should show version 17+

2. Ensure you have Minecraft 1.20.1 with Fabric installed
   - Fabric Installer: https://fabricmc.net/use/installer/
   - Install Fabric API mod from: https://modrinth.com/mod/fabric-api

### Building the Mod

#### On Linux/Mac:
```bash
cd minecraft-mod
./gradlew build
```

#### On Windows:
```cmd
cd minecraft-mod
gradlew.bat build
```

### First Build
The first build will take longer as Gradle downloads dependencies. This is normal.

### Output
After successful build, find your mod JAR at:
```
build/libs/clientmod-1.0.0.jar
```

### Installation
1. Locate your `.minecraft` folder:
   - Windows: `%APPDATA%\.minecraft`
   - Mac: `~/Library/Application Support/minecraft`
   - Linux: `~/.minecraft`

2. Copy `clientmod-1.0.0.jar` to `.minecraft/mods/`

3. Launch Minecraft with Fabric profile

### Troubleshooting Build Issues

#### "Java version X is required"
- Update your Java installation to version 17 or higher
- Set JAVA_HOME environment variable to Java 17+ installation

#### "Could not resolve dependencies"
- Check your internet connection
- Try running `./gradlew clean` then build again
- Delete `.gradle` folder in project and retry

#### "Task failed with an exception"
- Make sure no other programs are using files in the project
- On Windows, try running Command Prompt as Administrator
- Check that you have write permissions in the project folder

## Development Setup

### IDE Setup (IntelliJ IDEA)
1. Open IntelliJ IDEA
2. File → Open → Select the `minecraft-mod` folder
3. Wait for Gradle import to complete
4. Run `./gradlew genSources` to generate Minecraft sources
5. Refresh Gradle project

### IDE Setup (VS Code)
1. Install "Extension Pack for Java"
2. Open the `minecraft-mod` folder
3. Let Gradle sync complete
4. Run `./gradlew genSources`

### Testing in Development
```bash
./gradlew runClient
```
This launches Minecraft with your mod loaded for testing.

## File Structure Overview

```
minecraft-mod/
├── src/main/
│   ├── java/              # Java source code
│   └── resources/         # Mod resources
├── build/                 # Build output (created after build)
├── gradle/                # Gradle wrapper
├── build.gradle          # Build configuration
├── gradle.properties     # Mod properties
└── settings.gradle       # Gradle settings
```

## Common Gradle Commands

- `./gradlew build` - Build the mod
- `./gradlew clean` - Delete build files
- `./gradlew runClient` - Run Minecraft with the mod
- `./gradlew genSources` - Generate Minecraft sources for IDE
- `./gradlew idea` - Generate IntelliJ IDEA project files
- `./gradlew eclipse` - Generate Eclipse project files

## Mod Configuration

After first launch, configuration file is created at:
`.minecraft/config/clientmod.json`

You can edit this file to change default settings.

## Updating the Mod

When you make changes to the code:
1. Run `./gradlew build` again
2. Replace the old JAR in `.minecraft/mods/` with the new one
3. Restart Minecraft

## Version Compatibility

This mod is built for:
- Minecraft 1.20.1
- Fabric Loader 0.15.6+
- Fabric API 0.92.0+1.20.1

To update for different Minecraft versions, edit `gradle.properties`.
