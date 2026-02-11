# How to Download and Use This Mod

## 📥 Step 1: Download the Mod Files

You have the mod folder available above. Here's how to get it:

### Option A: Download the Entire Folder
1. Look for the **download button** or **folder icon** above
2. Click on the `minecraft-mod` folder
3. Download it as a ZIP file
4. Extract the ZIP to your desired location

### Option B: Download Individual Files (if needed)
1. Click on the `minecraft-mod` folder above
2. Navigate through the files
3. Download each file manually (not recommended - use Option A)

## 🛠️ Step 2: Install Prerequisites

Before building, you need:

### 1. Install Java 17 or Higher
- **Download**: https://adoptium.net/
- **Install** the appropriate version for your OS
- **Verify**: Open terminal/command prompt and type:
  ```bash
  java -version
  ```
  Should show version 17 or higher

### 2. Install Minecraft with Fabric
- Download Fabric Installer: https://fabricmc.net/use/installer/
- Run the installer
- Select Minecraft version **1.21.1**
- Click Install
- Launch Minecraft once to create the profile

### 3. Install Fabric API
- Go to: https://modrinth.com/mod/fabric-api
- Download the version for **Minecraft 1.21.1**
- Place the downloaded JAR in `.minecraft/mods/` folder

## 🔨 Step 3: Build the Mod

### On Windows:
1. Open Command Prompt
2. Navigate to the extracted folder:
   ```cmd
   cd path\to\minecraft-mod
   ```
3. Run the build:
   ```cmd
   gradlew.bat build
   ```

### On Mac/Linux:
1. Open Terminal
2. Navigate to the folder:
   ```bash
   cd path/to/minecraft-mod
   ```
3. Make gradlew executable:
   ```bash
   chmod +x gradlew
   ```
4. Run the build:
   ```bash
   ./gradlew build
   ```

### Wait for Build
- First build takes 2-5 minutes (downloads dependencies)
- You'll see "BUILD SUCCESSFUL" when done

## 📦 Step 4: Find Your Mod

After successful build:
1. Go to `minecraft-mod/build/libs/`
2. Find `clientmod-1.0.0.jar`
3. This is your compiled mod!

## 🎮 Step 5: Install the Mod

### Find Your .minecraft Folder:

**Windows**:
- Press `Windows Key + R`
- Type: `%appdata%\.minecraft`
- Press Enter

**Mac**:
- Open Finder
- Press `Cmd + Shift + G`
- Type: `~/Library/Application Support/minecraft`
- Press Go

**Linux**:
- Open file manager
- Go to: `~/.minecraft`

### Install:
1. Open the `mods` folder (create it if it doesn't exist)
2. Copy `clientmod-1.0.0.jar` into the `mods` folder
3. Make sure Fabric API is also in this folder

## 🚀 Step 6: Launch and Play!

1. Open Minecraft Launcher
2. Select the **Fabric 1.21.1** profile
3. Click Play
4. Once in-game, press **Left Shift** to open the mod menu!

## 🎯 Quick File Locations Summary

```
Downloads/
└── minecraft-mod/              (The folder you downloaded)
    └── build/
        └── libs/
            └── clientmod-1.0.0.jar  (After building)

.minecraft/
└── mods/
    ├── fabric-api-xxx.jar      (Download separately)
    └── clientmod-1.0.0.jar     (Copy here)
```

## ❓ Troubleshooting Download Issues

### "Can't find the download button"
- Look for the folder/file icon above in the chat
- It should have a download or save option
- If using mobile, switch to desktop mode

### "Files won't extract"
- Windows: Use built-in extractor or 7-Zip
- Mac: Double-click the ZIP
- Linux: `unzip minecraft-mod.zip`

### "Build fails"
- Verify Java 17+ is installed
- Make sure you're in the correct folder
- Check internet connection (needs to download dependencies)
- Delete `.gradle` folder and try again

### "Mod doesn't load in game"
- Verify Minecraft version is 1.21.1
- Check Fabric Loader is installed
- Ensure Fabric API mod is in mods folder
- Check Minecraft logs for errors

## 🎓 What You Downloaded

- **Complete source code** - All Java files
- **Build system** - Gradle configuration
- **Documentation** - 6 guide files
- **Ready to build** - No additional setup needed

## 📋 Checklist

Before you start:
- [ ] Downloaded the minecraft-mod folder
- [ ] Extracted to a location you can find
- [ ] Java 17+ installed and verified
- [ ] Fabric Loader installed for MC 1.21.1
- [ ] Fabric API downloaded

Building:
- [ ] Opened terminal/command prompt
- [ ] Navigated to minecraft-mod folder
- [ ] Ran gradlew build command
- [ ] Build completed successfully

Installing:
- [ ] Found .minecraft folder
- [ ] Located mods folder
- [ ] Copied JAR file to mods folder
- [ ] Fabric API also in mods folder

Playing:
- [ ] Launched Minecraft with Fabric profile
- [ ] Mod shows in mod list
- [ ] Pressed Left Shift in-game
- [ ] Mod GUI opened successfully

## 🆘 Still Need Help?

1. Read QUICKSTART.md for faster setup
2. Check BUILD_INSTRUCTIONS.md for detailed building
3. See FEATURES.md to learn how to use features
4. Review logs in `.minecraft/logs/latest.log`

## 🎉 Success!

If you can open the mod menu with Left Shift, you're all set! 

Start with the Speed or Xray features to test it out!

---

**Note**: This mod is for Minecraft 1.21.1 with Fabric Loader. Make sure all versions match!
