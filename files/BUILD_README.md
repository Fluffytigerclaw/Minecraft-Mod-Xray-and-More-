# How to Build the Executable JAR File

## 📋 Prerequisites

### 1. Install Java 21
- **Download**: https://adoptium.net/temurin/releases/?version=21
- Select Java 21 (LTS)
- Install for your operating system
- **Verify installation**:
  ```bash
  java -version
  ```
  Should show: `openjdk version "21..."`

### 2. Have Minecraft 1.21.1 with Fabric
- Install Fabric Loader: https://fabricmc.net/use/installer/
- Select Minecraft version **1.21.1**
- Download Fabric API: https://modrinth.com/mod/fabric-api/versions (get 1.21.1 version)

## 🔨 Building the JAR

### On Windows:
1. Open Command Prompt
2. Navigate to the minecraft-mod folder:
   ```cmd
   cd path\to\minecraft-mod
   ```
3. Run the build command:
   ```cmd
   gradlew.bat build
   ```

### On Mac/Linux:
1. Open Terminal
2. Navigate to the folder:
   ```bash
   cd path/to/minecraft-mod
   ```
3. Make gradlew executable (first time only):
   ```bash
   chmod +x gradlew
   ```
4. Run the build:
   ```bash
   ./gradlew build
   ```

### What Happens:
- Gradle downloads dependencies (first time takes 2-5 minutes)
- Compiles all Java code
- Processes resources
- Applies mixins
- Creates the final JAR file

### Success Message:
```
BUILD SUCCESSFUL in XXs
```

## 📦 Finding Your JAR File

After successful build, your mod JAR will be at:
```
minecraft-mod/build/libs/clientmod-1.0.0.jar
```

This is your **EXECUTABLE JAR FILE**! 🎉

## 🎮 Installing the Mod

### Step 1: Find .minecraft folder

**Windows**:
- Press `Win + R`
- Type: `%appdata%\.minecraft`
- Press Enter

**Mac**:
- Open Finder
- Press `Cmd + Shift + G`
- Type: `~/Library/Application Support/minecraft`

**Linux**:
- Navigate to: `~/.minecraft`

### Step 2: Install

1. Go to the `mods` folder (create if it doesn't exist)
2. Copy these files into the mods folder:
   - `clientmod-1.0.0.jar` (the mod you just built)
   - `fabric-api-xxx.jar` (downloaded separately)

### Step 3: Launch

1. Open Minecraft Launcher
2. Select the **Fabric 1.21.1** profile
3. Click **Play**
4. Once in-game, press **Left Shift** to open the mod menu!

## 🎯 Quick Reference

### File Locations:
```
Your Build:
minecraft-mod/build/libs/clientmod-1.0.0.jar

Installation:
.minecraft/mods/clientmod-1.0.0.jar
.minecraft/mods/fabric-api-xxx.jar
```

### Commands:
```bash
# Build the mod
./gradlew build             # Mac/Linux
gradlew.bat build          # Windows

# Clean before building
./gradlew clean build      # Mac/Linux
gradlew.bat clean build   # Windows

# Run Minecraft with mod for testing
./gradlew runClient        # Mac/Linux
gradlew.bat runClient     # Windows
```

## 🐛 Troubleshooting

### "Java version is too low"
- Install Java 21 from https://adoptium.net/
- Make sure JAVA_HOME is set correctly

### "Build failed"
- Delete the `.gradle` folder in the project
- Run `./gradlew clean` then `./gradlew build`
- Check your internet connection

### "Mod doesn't load"
- Verify you're using Minecraft 1.21.1
- Ensure Fabric Loader is installed
- Check Fabric API is in the mods folder
- Look at logs in `.minecraft/logs/latest.log`

### "Cannot find symbol" errors
- Make sure you have Java 21 (not 17 or 8)
- Run `./gradlew clean build --refresh-dependencies`

## 📝 What's Included

Your JAR file contains:
- ✅ All mod features (Speed, Xray, Kill Aura, Fly, Speed Mine)
- ✅ GUI with settings
- ✅ Configuration system
- ✅ All necessary mixins
- ✅ Keybinding (Left Shift)

## 🎉 Success!

Once you see `BUILD SUCCESSFUL`, you have your executable JAR file!

The JAR is at: `build/libs/clientmod-1.0.0.jar`

Copy it to `.minecraft/mods/` and enjoy! 🚀

---

## 📚 Additional Commands

```bash
# View all available tasks
./gradlew tasks

# Build without running tests
./gradlew build -x test

# Generate sources for IDE
./gradlew genSources

# Create distribution ZIP
./gradlew build
# ZIP will be in build/distributions/
```

## 🆘 Need More Help?

1. Check Java version: `java -version`
2. Verify Gradle wrapper: `./gradlew --version`
3. Clean build: `./gradlew clean build`
4. Check logs in `build/` folder

---

**Minecraft Version**: 1.21.1  
**Fabric Loader**: 0.16.9+  
**Java**: 21+  
**Mod Version**: 1.0.0
