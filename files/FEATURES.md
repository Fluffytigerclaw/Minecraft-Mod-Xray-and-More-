# Feature Documentation

## Table of Contents
1. [Speed](#speed)
2. [Xray](#xray)
3. [Kill Aura](#kill-aura)
4. [Fly](#fly)
5. [Speed Mine](#speed-mine)

---

## Speed

### Description
Increases your player's movement speed beyond normal limits.

### Settings
- **Enable Speed**: Toggle the speed boost on/off
- **Speed Multiplier**: Adjust how fast you move (1.0x - 10.0x)
  - 1.0x = Normal speed
  - 2.0x = Double speed (default)
  - 10.0x = 10 times normal speed

### How It Works
- Modifies the player's movement speed attribute
- Works with walking, sprinting, and swimming
- Stacks with speed potions
- Changes take effect immediately

### Tips
- Start with lower values (2-3x) for better control
- Higher values may make it harder to navigate precisely
- Works in all game modes

---

## Xray

### Description
Allows you to see through blocks to locate valuable ores, chests, and spawners.

### Settings
- **Enable Xray**: Toggle xray vision on/off
- **Show Ores**: Master toggle for all ore visibility
- **Individual Ore Toggles**:
  - Show Diamonds
  - Show Emeralds
  - Show Gold
  - Show Iron
  - Show Coal
  - Show Redstone
  - Show Lapis

### Additional Features
- Fullbright: Automatically enabled with xray for better visibility
- Always shows: Chests, Trapped Chests, Ender Chests, Spawners

### How It Works
- Hides all non-valuable blocks from rendering
- Selected ores and special blocks remain visible
- Uses mixins to modify block rendering behavior
- Includes night vision effect for darker areas

### Tips
- Toggle off "Show Ores" to disable all ores at once
- Disable specific ores you're not looking for to reduce visual clutter
- Works best in caves and underground
- Remember to turn it off in bases to see normal blocks

### Supported Ores
All variants are supported:
- Regular ore blocks (stone-based)
- Deepslate ore blocks
- Nether variants (gold)

---

## Kill Aura

### Description
Automatically attacks nearby entities within a specified range.

### Settings
- **Enable Kill Aura**: Toggle automatic attacking on/off
- **Range**: Attack distance in blocks (1.0 - 6.0)
- **Delay**: Time between attacks in ticks (0 - 20)
  - Lower = Faster attacks
  - Higher = Slower, more controlled attacks
- **Target Players**: Include other players as targets
- **Target Mobs**: Include hostile mobs as targets

### How It Works
- Scans for entities within range every tick
- Automatically faces and attacks the closest valid target
- Respects attack cooldown based on delay setting
- Checks for living entities only (ignores dead/dying)

### Tips
- Keep range moderate (3-4 blocks) for best results
- Use a delay of 8-12 ticks to match weapon cooldown
- Disable "Target Players" when on friendly servers
- Enable "Target Mobs" for automated mob grinding
- Works with any weapon in your hand

### Combat Mechanics
- Automatically swings weapon
- Faces target for accurate hits
- Calculates optimal yaw and pitch
- Triggers normal attack damage

### Safety Notes
- Be careful with "Target Players" enabled on servers
- May be detected by anti-cheat plugins
- Can accidentally hit friendly mobs if enabled

---

## Fly

### Description
Enables creative-mode style flight in any game mode.

### Settings
- **Enable Fly**: Toggle flight mode on/off
- **Fly Speed**: Movement speed while flying (0.5x - 5.0x)
  - 0.5x = Slow, precise flight
  - 1.0x = Normal creative speed (default)
  - 5.0x = Very fast flight

### Controls
- **Space**: Ascend (fly up)
- **Shift**: Descend (fly down)
- **W/A/S/D**: Move forward/left/backward/right
- **Mouse**: Look around

### How It Works
- Enables player flight ability
- Modifies velocity for custom speed
- Overrides gravity when active
- Independent of game mode

### Tips
- Lower speeds (0.5-1.5x) for building and precise placement
- Higher speeds (3-5x) for exploring and traveling
- Double-tap jump to start flying (vanilla behavior)
- Toggle off before landing to avoid fall damage
- Works in survival, adventure, and spectator modes

### Flight Modes
When enabled, you can:
- Hover in place
- Move in any direction
- Fly through blocks (in spectator mode)
- Maintain altitude without input

---

## Speed Mine

### Description
Dramatically increases the speed at which you break blocks.

### Settings
- **Enable Speed Mine**: Toggle fast mining on/off
- **Mine Speed**: Breaking speed multiplier (1.0x - 10.0x)
  - 1.0x = Normal mining speed
  - 5.0x = 5 times faster (default)
  - 10.0x = Instant break on most blocks

### How It Works
- Multiplies block breaking speed
- Works with any tool or bare hands
- Affects all breakable blocks
- Stacks with efficiency enchantments

### Tips
- Use 3-5x for balanced mining
- 10x makes most blocks instant break
- Excellent for clearing large areas
- Combine with Efficiency V for maximum speed
- Works on any block type (stone, dirt, ores, etc.)

### Mining Mechanics
- Respects tool requirements (still need pickaxe for ores)
- Faster breaking = faster item drops
- Works with fortune/silk touch enchantments
- Doesn't affect block drop rates

### Best Practices
- Lower values for survival legitimacy
- Higher values for creative building
- Combine with xray for efficient strip mining
- Great for terraforming projects

---

## General Tips

### Combining Features
Features work well together:
- **Xray + Speed Mine**: Fast ore mining
- **Speed + Fly**: Quick exploration
- **Kill Aura + Speed**: Combat mobility
- **All Features**: Ultimate efficiency (use carefully!)

### Performance
- Xray may reduce FPS in dense areas
- Kill Aura checks are lightweight
- Other features have minimal performance impact

### Server Compatibility
- All features are client-side only
- May be detected by anti-cheat systems
- Always check server rules before using
- Some features may not work on heavily protected servers

### Configuration Persistence
- All settings are saved automatically
- Config file: `.minecraft/config/clientmod.json`
- Settings persist between sessions
- Can be edited manually if needed

### Keybindings
- **Left Shift**: Open mod GUI (default)
- Rebind in Minecraft controls menu if needed
- Check for conflicts with other mods

### Troubleshooting Features

**Feature doesn't work:**
1. Check it's enabled in GUI
2. Verify settings are configured
3. Restart Minecraft
4. Check logs for errors

**Settings not saving:**
1. Ensure config directory is writable
2. Check for file permission issues
3. Manually verify config file exists

**GUI won't open:**
1. Check keybind isn't conflicting
2. Try rebinding the key
3. Check mod is loaded (F3 + C in-game)
