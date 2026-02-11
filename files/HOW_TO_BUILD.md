# 🎮 COMPLETE GUIDE: Building Your Minecraft Mod JAR

## 📦 What You Have

A complete Fabric mod for **Minecraft 1.21.1** with:
- Speed boost
- Xray vision  
- Kill Aura
- Fly mode
- Speed Mine

**Ready to build into an executable JAR file!**

---

## ⚡ QUICK START (3 Steps)

### Step 1: Install Java 21
Download and install: https://adoptium.net/temurin/releases/?version=21

### Step 2: Build the JAR
```bash
# On Mac/Linux:
cd minecraft-mod
./gradlew build

# On Windows:
cd minecraft-mod
gradlew.bat build
```

### Step 3: Get Your JAR
Your mod is now at: `build/libs/clientmod-1.0.0.jar`

---

## 📖 DETAILED INSTRUCTIONS

### BEFORE YOU BUILD

#### 1. Install Java 21 (Required!)

**Why Java 21?** Minecraft 1.21.1 requires Java 21 or higher.

**Download from**: https://adoptium.net/

**Installation**:
- Windows: Run the .msi installer → Keep defaults → Install
- Mac: Run the .pkg installer → Keep defaults → Install  
- Linux: `sudo apt install openjdk-21-jdk` (Ubuntu/Debian)

**Verify**:
```bash
java -version
```
Should show: `openjdk version "21.x.x"`

#### 2. Extract the Mod Folder

Make sure you've extracted the `minecraft-mod` folder to a location you can access (like your Desktop or Documents).

---

### BUILDING THE JAR

#### On Windows:

1. **Open Command Prompt**:
   - Press `Win + R`
   - Type: `cmd`
   - Press Enter

2. **Navigate to the mod folder**:
   ```cmd
   cd C:\path\to\minecraft-mod
   ```
   Example:
   ```cmd
   cd C:\Users\YourName\Desktop\minecraft-mod
   ```

3. **Build the mod**:
   ```cmd
   gradlew.bat build
   ```

4. **Wait** (first build takes 2-5 minutes to download dependencies)

5. **Success!** You'll see:
   ```
   BUILD SUCCESSFUL in XXs
   ```

#### On Mac:

1. **Open Terminal**:
   - Press `Cmd + Space`
   - Type: `Terminal`
   - Press Enter

2. **Navigate to the mod folder**:
   ```bash
   cd ~/Desktop/minecraft-mod
   ```
   (Adjust path if folder is elsewhere)

3. **Make gradlew executable** (first time only):
   ```bash
   chmod +x gradlew
   ```

4. **Build the mod**:
   ```bash
   ./gradlew build
   ```

5. **Wait** for completion

#### On Linux:

1. **Open Terminal**

2. **Navigate to folder**:
   ```bash
   cd ~/minecraft-mod
   ```

3. **Make gradlew executable**:
   ```bash
   chmod +x gradlew
   ```

4. **Build**:
   ```bash
   ./gradlew build
   ```

---

### 📍 FINDING YOUR JAR FILE

After `BUILD SUCCESSFUL`, your JAR is at:

```
minecraft-mod/
└── build/
    └── libs/
        └── clientmod-1.0.0.jar  ← YOUR MOD!
```

**This is the executable JAR file you need!**

---

## 🎮 INSTALLING THE MOD

### Step 1: Install Fabric

If you haven't already:
1. Download Fabric Installer: https://fabricmc.net/use/installer/
2. Run it
3. Select Minecraft **1.21.1**
4. Click Install

### Step 2: Download Fabric API

1. Go to: https://modrinth.com/mod/fabric-api/versions
2. Find version for **Minecraft 1.21.1**
3. Download the JAR file

### Step 3: Find .minecraft Folder

**Windows**:
- Press `Win + R`
- Type: `%appdata%\.minecraft`
- Press Enter

**Mac**:
- Open Finder
- Press `Cmd + Shift + G`
- Type: `~/Library/Application Support/minecraft`
- Press Enter

**Linux**:
```bash
cd ~/.minecraft
```

### Step 4: Install Both JARs

1. In `.minecraft`, open the `mods` folder (create if missing)
2. Copy these TWO files into the mods folder:
   - `clientmod-1.0.0.jar` (the mod you built)
   - `fabric-api-xxx.jar` (downloaded from Modrinth)

### Step 5: Play!

1. Open Minecraft Launcher
2. Select **Fabric 1.21.1** profile
3. Click Play
4. **In-game**: Press **Left Shift** to open the mod menu!

---

## 🎯 FILE STRUCTURE

```
minecraft-mod/                    ← Download folder
├── src/main/java/               ← Source code (4 files)
│   └── com/example/clientmod/
│       ├── ClientMod.java       ← Main mod (all features)
│       └── mixin/               ← Minecraft integration
│           ├── BlockMixin.java
│           ├── ClientPlayerEntityMixin.java
│           └── GameRendererMixin.java
├── src/main/resources/          ← Config files
├── build.gradle                 ← Build configuration
├── gradlew                      ← Build script (Mac/Linux)
├── gradlew.bat                  ← Build script (Windows)
└── BUILD_README.md              ← This file

After building:
└── build/libs/
    └── clientmod-1.0.0.jar      ← YOUR EXECUTABLE JAR! 🎉
```

---

## 🔧 TROUBLESHOOTING

### ❌ "Java version too low"
**Solution**: Install Java 21 from https://adoptium.net/

### ❌ "Permission denied: ./gradlew"
**Solution**: Run `chmod +x gradlew` first

### ❌ "gradlew is not recognized"
**Solution**: Use `gradlew.bat` on Windows, `./gradlew` on Mac/Linux

### ❌ Build fails with errors
**Solution**: 
1. Delete `.gradle` folder in minecraft-mod
2. Run `./gradlew clean`
3. Try `./gradlew build` again

### ❌ "Cannot find symbol" errors
**Solution**: Make sure you have Java 21 (not 17 or 8)

### ❌ Mod doesn't load in Minecraft
**Solution**:
- Check Minecraft version is 1.21.1
- Verify Fabric Loader is installed
- Ensure Fabric API is in mods folder
- Check logs at `.minecraft/logs/latest.log`

---

## 💡 USEFUL COMMANDS

```bash
# Build the mod
./gradlew build

# Clean before building
./gradlew clean build

# Test mod in Minecraft directly
./gradlew runClient

# See all available tasks
./gradlew tasks

# Get Gradle version
./gradlew --version
```

---

## 📊 WHAT'S IN THE JAR?

Your `clientmod-1.0.0.jar` contains:

✅ **All Features**:
- Speed (1x-10x multiplier)
- Xray (configurable ores)
- Kill Aura (range + delay settings)
- Fly (0.5x-5x speed)
- Speed Mine (1x-10x)

✅ **GUI System**:
- Tab-based interface
- Checkboxes and sliders
- Auto-save configuration

✅ **Configuration**:
- Saves to `.minecraft/config/clientmod.json`
- Persistent settings

✅ **Keybinding**:
- Left Shift to open menu
- Rebindable in Minecraft controls

---

## 🎉 SUCCESS CHECKLIST

After building, you should have:

- [x] `BUILD SUCCESSFUL` message
- [x] File at `build/libs/clientmod-1.0.0.jar`
- [x] JAR file is about 50-100 KB
- [x] Java 21 installed
- [x] Fabric installed for MC 1.21.1
- [x] Fabric API downloaded
- [x] Both JARs in `.minecraft/mods/`
- [x] Can launch Minecraft
- [x] Left Shift opens mod menu in-game

---

## 🚀 QUICK REFERENCE CARD

```
JAVA VERSION:  21+
MC VERSION:    1.21.1
FABRIC:        0.16.9+
BUILD CMD:     ./gradlew build (Mac/Linux)
               gradlew.bat build (Windows)
JAR LOCATION:  build/libs/clientmod-1.0.0.jar
INSTALL TO:    .minecraft/mods/
OPEN MENU:     Left Shift (in-game)
```

---

## 📞 FINAL TIPS

1. **First build is slow** - Downloads dependencies
2. **Subsequent builds are fast** - ~30 seconds
3. **Clean if issues** - `./gradlew clean build`
4. **Two JARs needed** - Your mod + Fabric API
5. **Check versions** - Must match: MC 1.21.1, Fabric for 1.21.1
6. **Backup worlds** - Before using any mod
7. **Server use** - Check rules before using on servers

---

**That's it! You now have a working executable JAR file!** 🎮✨

Copy `clientmod-1.0.0.jar` to `.minecraft/mods/` and enjoy your mod!
