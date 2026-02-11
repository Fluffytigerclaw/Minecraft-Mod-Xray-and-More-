# Quick Start Guide

Get up and running with the Client Mod in 5 minutes!

## ⚡ Prerequisites Checklist

- [ ] Minecraft 1.20.1 installed
- [ ] Fabric Loader installed ([Get it here](https://fabricmc.net/use/installer/))
- [ ] Fabric API mod installed ([Download](https://modrinth.com/mod/fabric-api))
- [ ] Java 17+ installed ([Get it here](https://adoptium.net/))

## 🚀 Installation (3 Steps)

### Step 1: Build the Mod
```bash
cd minecraft-mod
./gradlew build
```
*On Windows, use `gradlew.bat build`*

### Step 2: Find Your JAR
```
build/libs/clientmod-1.0.0.jar
```

### Step 3: Install
Copy `clientmod-1.0.0.jar` to your `.minecraft/mods/` folder

**Finding .minecraft folder:**
- **Windows**: Press `Win+R`, type `%appdata%\.minecraft`, press Enter
- **Mac**: `~/Library/Application Support/minecraft`
- **Linux**: `~/.minecraft`

## 🎮 First Use

1. **Launch Minecraft** with Fabric profile
2. **Press Left Shift** to open the mod menu
3. **Choose a tab** (Speed, Xray, Kill Aura, Fly, or Speed Mine)
4. **Toggle the feature** on
5. **Adjust settings** with sliders
6. **Click Done** to save

## 🎯 Recommended First Settings

### For Mining
```
Xray Tab:
✅ Enable Xray
✅ Show Diamonds
✅ Show Emeralds
⬜ Others (optional)

Speed Mine Tab:
✅ Enable Speed Mine
⚙️ Mine Speed: 5.0x
```

### For Exploration
```
Speed Tab:
✅ Enable Speed
⚙️ Speed: 2.0x

Fly Tab:
✅ Enable Fly
⚙️ Fly Speed: 1.5x
```

### For Combat
```
Kill Aura Tab:
✅ Enable Kill Aura
⚙️ Range: 4.0
⚙️ Delay: 10 ticks
✅ Target Mobs
⬜ Target Players (be careful!)
```

## 🔧 Troubleshooting

### "Mod didn't load"
1. Check Fabric Loader is installed
2. Verify Fabric API is in mods folder
3. Check you're using Minecraft 1.20.1

### "GUI won't open"
1. Try rebinding the key in Minecraft Controls
2. Check for conflicts with other mods
3. Make sure mod loaded (check logs)

### "Build failed"
1. Verify Java 17+ is installed: `java -version`
2. Delete `.gradle` folder and try again
3. Run `./gradlew clean` first

## 💡 Pro Tips

1. **Start with low multipliers** (2-3x) to get used to features
2. **Combine features** for maximum efficiency:
   - Xray + Speed Mine = Fast ore gathering
   - Speed + Fly = Quick travel
3. **Check server rules** before using on multiplayer
4. **Bind to different key** if Left Shift conflicts

## 📖 Next Steps

- Read [FEATURES.md](FEATURES.md) for detailed feature explanations
- Check [README.md](README.md) for complete documentation
- See [BUILD_INSTRUCTIONS.md](BUILD_INSTRUCTIONS.md) for development setup

## 🎥 Usage Examples

### Strip Mining Setup
1. Enable Xray
2. Enable Speed Mine (5x)
3. Select diamonds only
4. Dig straight at diamond level

### Speed Running
1. Enable Speed (3x)
2. Enable Fly (2x)
3. Sprint and fly for fast travel

### Mob Farm
1. Enable Kill Aura
2. Set range to 4.0
3. Enable Target Mobs
4. Stand near spawner

## ⚠️ Important Notes

- **Server use**: Always check if allowed
- **Anti-cheat**: May be detected
- **Backups**: Always backup your world
- **Fair play**: Use responsibly

## 🆘 Getting Help

If you encounter issues:
1. Check the troubleshooting section above
2. Read the full README
3. Verify all prerequisites are met
4. Check Minecraft logs for errors

## 📊 Feature Status Icons

In the GUI, you'll see:
- ✅ **Green checkmark** = Feature enabled
- ⬜ **Empty checkbox** = Feature disabled
- 🎚️ **Slider** = Adjustable setting

---

**That's it!** You're ready to use the Client Mod. Have fun and play responsibly! 🎮
