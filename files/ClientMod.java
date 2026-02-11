package com.example.clientmod;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.CheckboxWidget;
import net.minecraft.client.gui.widget.SliderWidget;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.mob.Monster;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.BlockView;
import org.lwjgl.glfw.GLFW;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;

/**
 * MINECRAFT CLIENT MOD - ALL-IN-ONE VERSION
 * 
 * A comprehensive Fabric mod for Minecraft 1.21.1 featuring:
 * - Speed Boost (adjustable multiplier)
 * - Xray Vision (see ores through blocks)
 * - Kill Aura (auto-attack nearby entities)
 * - Fly Mode (creative-style flight)
 * - Speed Mine (faster block breaking)
 * 
 * Press LEFT SHIFT to open the GUI menu
 * 
 * @author ClientMod
 * @version 1.0.0
 */
public class ClientMod implements ClientModInitializer {
    public static final String MOD_ID = "clientmod";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
    
    private static ClientMod instance;
    
    private ModConfig config;
    private SpeedFeature speedFeature;
    private XrayFeature xrayFeature;
    private KillAuraFeature killAuraFeature;
    private FlyFeature flyFeature;
    private SpeedMineFeature speedMineFeature;
    
    private KeyBinding openGuiKey;
    
    @Override
    public void onInitializeClient() {
        instance = this;
        LOGGER.info("Initializing Client Mod v1.0.0");
        
        // Initialize config
        config = new ModConfig();
        config.load();
        
        // Initialize features
        speedFeature = new SpeedFeature(config);
        xrayFeature = new XrayFeature(config);
        killAuraFeature = new KillAuraFeature(config);
        flyFeature = new FlyFeature(config);
        speedMineFeature = new SpeedMineFeature(config);
        
        // Register keybinding for GUI (Left Shift)
        openGuiKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
            "key.clientmod.open_gui",
            InputUtil.Type.KEYSYM,
            GLFW.GLFW_KEY_LEFT_SHIFT,
            "category.clientmod"
        ));
        
        // Register tick event
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.player == null) return;
            
            // Check if GUI key is pressed
            if (openGuiKey.wasPressed()) {
                client.setScreen(new ModScreen());
            }
            
            // Update features
            speedFeature.tick(client);
            killAuraFeature.tick(client);
            flyFeature.tick(client);
            speedMineFeature.tick(client);
        });
        
        LOGGER.info("Client Mod initialized successfully!");
    }
    
    public static ClientMod getInstance() {
        return instance;
    }
    
    public ModConfig getConfig() {
        return config;
    }
    
    public SpeedFeature getSpeedFeature() {
        return speedFeature;
    }
    
    public XrayFeature getXrayFeature() {
        return xrayFeature;
    }
    
    public KillAuraFeature getKillAuraFeature() {
        return killAuraFeature;
    }
    
    public FlyFeature getFlyFeature() {
        return flyFeature;
    }
    
    public SpeedMineFeature getSpeedMineFeature() {
        return speedMineFeature;
    }
    
    // ==================== CONFIGURATION CLASS ====================
    
    /**
     * Configuration class that handles saving and loading settings
     */
    public static class ModConfig {
        private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
        private static final Path CONFIG_PATH = FabricLoader.getInstance()
                .getConfigDir().resolve("clientmod.json");
        
        // Speed settings
        public boolean speedEnabled = false;
        public float speedMultiplier = 2.0f;
        
        // Xray settings
        public boolean xrayEnabled = false;
        public boolean showOres = true;
        public boolean showDiamonds = true;
        public boolean showEmeralds = true;
        public boolean showGold = true;
        public boolean showIron = true;
        public boolean showCoal = true;
        public boolean showRedstone = true;
        public boolean showLapis = true;
        
        // Kill Aura settings
        public boolean killAuraEnabled = false;
        public float killAuraRange = 4.0f;
        public int killAuraDelay = 10; // ticks
        public boolean killAuraPlayers = false;
        public boolean killAuraMobs = true;
        
        // Fly settings
        public boolean flyEnabled = false;
        public float flySpeed = 1.0f;
        
        // Speed Mine settings
        public boolean speedMineEnabled = false;
        public float speedMineMultiplier = 5.0f;
        
        public void load() {
            if (!Files.exists(CONFIG_PATH)) {
                save();
                return;
            }
            
            try (Reader reader = Files.newBufferedReader(CONFIG_PATH)) {
                ModConfig loaded = GSON.fromJson(reader, ModConfig.class);
                if (loaded != null) {
                    copyFrom(loaded);
                }
            } catch (IOException e) {
                LOGGER.error("Failed to load config: " + e.getMessage());
            }
        }
        
        public void save() {
            try {
                Files.createDirectories(CONFIG_PATH.getParent());
                try (Writer writer = Files.newBufferedWriter(CONFIG_PATH)) {
                    GSON.toJson(this, writer);
                }
            } catch (IOException e) {
                LOGGER.error("Failed to save config: " + e.getMessage());
            }
        }
        
        private void copyFrom(ModConfig other) {
            this.speedEnabled = other.speedEnabled;
            this.speedMultiplier = other.speedMultiplier;
            
            this.xrayEnabled = other.xrayEnabled;
            this.showOres = other.showOres;
            this.showDiamonds = other.showDiamonds;
            this.showEmeralds = other.showEmeralds;
            this.showGold = other.showGold;
            this.showIron = other.showIron;
            this.showCoal = other.showCoal;
            this.showRedstone = other.showRedstone;
            this.showLapis = other.showLapis;
            
            this.killAuraEnabled = other.killAuraEnabled;
            this.killAuraRange = other.killAuraRange;
            this.killAuraDelay = other.killAuraDelay;
            this.killAuraPlayers = other.killAuraPlayers;
            this.killAuraMobs = other.killAuraMobs;
            
            this.flyEnabled = other.flyEnabled;
            this.flySpeed = other.flySpeed;
            
            this.speedMineEnabled = other.speedMineEnabled;
            this.speedMineMultiplier = other.speedMineMultiplier;
        }
    }
    
    // ==================== SPEED FEATURE ====================
    
    /**
     * Speed feature - increases player movement speed
     */
    public static class SpeedFeature {
        private static final UUID SPEED_MODIFIER_UUID = UUID.fromString("8e8e8e8e-8e8e-8e8e-8e8e-8e8e8e8e8e8e");
        private final ModConfig config;
        private boolean wasEnabled = false;
        
        public SpeedFeature(ModConfig config) {
            this.config = config;
        }
        
        public void tick(MinecraftClient client) {
            if (client.player == null) return;
            
            if (config.speedEnabled && !wasEnabled) {
                applySpeed(client);
                wasEnabled = true;
            } else if (!config.speedEnabled && wasEnabled) {
                removeSpeed(client);
                wasEnabled = false;
            } else if (config.speedEnabled) {
                updateSpeed(client);
            }
        }
        
        private void applySpeed(MinecraftClient client) {
            var attribute = client.player.getAttributeInstance(EntityAttributes.GENERIC_MOVEMENT_SPEED);
            if (attribute != null) {
                attribute.removeModifier(SPEED_MODIFIER_UUID);
                attribute.addTemporaryModifier(new EntityAttributeModifier(
                    SPEED_MODIFIER_UUID,
                    config.speedMultiplier - 1.0,
                    EntityAttributeModifier.Operation.ADD_MULTIPLIED_TOTAL
                ));
            }
        }
        
        private void removeSpeed(MinecraftClient client) {
            var attribute = client.player.getAttributeInstance(EntityAttributes.GENERIC_MOVEMENT_SPEED);
            if (attribute != null) {
                attribute.removeModifier(SPEED_MODIFIER_UUID);
            }
        }
        
        private void updateSpeed(MinecraftClient client) {
            var attribute = client.player.getAttributeInstance(EntityAttributes.GENERIC_MOVEMENT_SPEED);
            if (attribute != null) {
                var modifier = attribute.getModifier(SPEED_MODIFIER_UUID);
                if (modifier != null) {
                    double expectedValue = config.speedMultiplier - 1.0;
                    if (Math.abs(modifier.value() - expectedValue) > 0.001) {
                        attribute.removeModifier(SPEED_MODIFIER_UUID);
                        attribute.addTemporaryModifier(new EntityAttributeModifier(
                            SPEED_MODIFIER_UUID,
                            expectedValue,
                            EntityAttributeModifier.Operation.ADD_MULTIPLIED_TOTAL
                        ));
                    }
                }
            }
        }
    }
    
    // ==================== XRAY FEATURE ====================
    
    /**
     * Xray feature - allows seeing through blocks to find ores
     */
    public static class XrayFeature {
        private final ModConfig config;
        private final Set<Block> xrayBlocks = new HashSet<>();
        
        public XrayFeature(ModConfig config) {
            this.config = config;
            updateXrayBlocks();
        }
        
        public void updateXrayBlocks() {
            xrayBlocks.clear();
            
            if (!config.xrayEnabled || !config.showOres) {
                return;
            }
            
            if (config.showDiamonds) {
                xrayBlocks.add(Blocks.DIAMOND_ORE);
                xrayBlocks.add(Blocks.DEEPSLATE_DIAMOND_ORE);
            }
            
            if (config.showEmeralds) {
                xrayBlocks.add(Blocks.EMERALD_ORE);
                xrayBlocks.add(Blocks.DEEPSLATE_EMERALD_ORE);
            }
            
            if (config.showGold) {
                xrayBlocks.add(Blocks.GOLD_ORE);
                xrayBlocks.add(Blocks.DEEPSLATE_GOLD_ORE);
                xrayBlocks.add(Blocks.NETHER_GOLD_ORE);
            }
            
            if (config.showIron) {
                xrayBlocks.add(Blocks.IRON_ORE);
                xrayBlocks.add(Blocks.DEEPSLATE_IRON_ORE);
            }
            
            if (config.showCoal) {
                xrayBlocks.add(Blocks.COAL_ORE);
                xrayBlocks.add(Blocks.DEEPSLATE_COAL_ORE);
            }
            
            if (config.showRedstone) {
                xrayBlocks.add(Blocks.REDSTONE_ORE);
                xrayBlocks.add(Blocks.DEEPSLATE_REDSTONE_ORE);
            }
            
            if (config.showLapis) {
                xrayBlocks.add(Blocks.LAPIS_ORE);
                xrayBlocks.add(Blocks.DEEPSLATE_LAPIS_ORE);
            }
            
            // Always show these for navigation
            xrayBlocks.add(Blocks.CHEST);
            xrayBlocks.add(Blocks.TRAPPED_CHEST);
            xrayBlocks.add(Blocks.ENDER_CHEST);
            xrayBlocks.add(Blocks.SPAWNER);
        }
        
        public boolean shouldShowBlock(Block block) {
            return xrayBlocks.contains(block);
        }
        
        public boolean isEnabled() {
            return config.xrayEnabled;
        }
    }
    
    // ==================== KILL AURA FEATURE ====================
    
    /**
     * Kill Aura feature - automatically attacks nearby entities
     */
    public static class KillAuraFeature {
        private final ModConfig config;
        private int tickCounter = 0;
        
        public KillAuraFeature(ModConfig config) {
            this.config = config;
        }
        
        public void tick(MinecraftClient client) {
            if (!config.killAuraEnabled || client.player == null || client.world == null) {
                return;
            }
            
            tickCounter++;
            
            if (tickCounter < config.killAuraDelay) {
                return;
            }
            
            tickCounter = 0;
            
            Entity target = findTarget(client);
            
            if (target != null) {
                // Face the target
                double deltaX = target.getX() - client.player.getX();
                double deltaZ = target.getZ() - client.player.getZ();
                double deltaY = target.getY() + target.getEyeHeight(target.getPose()) 
                              - (client.player.getY() + client.player.getEyeHeight(client.player.getPose()));
                
                double distance = Math.sqrt(deltaX * deltaX + deltaZ * deltaZ);
                float yaw = (float) (Math.atan2(deltaZ, deltaX) * 180.0 / Math.PI) - 90.0f;
                float pitch = (float) -(Math.atan2(deltaY, distance) * 180.0 / Math.PI);
                
                client.player.setYaw(yaw);
                client.player.setPitch(pitch);
                
                // Attack the target
                client.interactionManager.attackEntity(client.player, target);
                client.player.swingHand(Hand.MAIN_HAND);
            }
        }
        
        private Entity findTarget(MinecraftClient client) {
            Entity closest = null;
            double closestDistance = config.killAuraRange * config.killAuraRange;
            
            for (Entity entity : client.world.getEntities()) {
                if (entity == client.player) continue;
                if (!(entity instanceof LivingEntity livingEntity)) continue;
                if (livingEntity.isDead() || livingEntity.getHealth() <= 0) continue;
                
                boolean isValidTarget = false;
                
                if (config.killAuraPlayers && entity instanceof PlayerEntity) {
                    isValidTarget = true;
                }
                
                if (config.killAuraMobs && entity instanceof Monster) {
                    isValidTarget = true;
                }
                
                if (!isValidTarget) continue;
                
                double distance = client.player.squaredDistanceTo(entity);
                
                if (distance < closestDistance) {
                    closestDistance = distance;
                    closest = entity;
                }
            }
            
            return closest;
        }
    }
    
    // ==================== FLY FEATURE ====================
    
    /**
     * Fly feature - enables creative-style flight
     */
    public static class FlyFeature {
        private final ModConfig config;
        private boolean wasEnabled = false;
        
        public FlyFeature(ModConfig config) {
            this.config = config;
        }
        
        public void tick(MinecraftClient client) {
            if (client.player == null) return;
            
            if (config.flyEnabled) {
                if (!wasEnabled) {
                    wasEnabled = true;
                }
                
                client.player.getAbilities().flying = true;
                client.player.getAbilities().allowFlying = true;
                
                if (client.player.getAbilities().flying) {
                    Vec3d velocity = client.player.getVelocity();
                    
                    float forward = 0;
                    float strafe = 0;
                    
                    if (client.options.forwardKey.isPressed()) forward += 1;
                    if (client.options.backKey.isPressed()) forward -= 1;
                    if (client.options.leftKey.isPressed()) strafe += 1;
                    if (client.options.rightKey.isPressed()) strafe -= 1;
                    
                    if (forward != 0 || strafe != 0) {
                        float length = (float) Math.sqrt(forward * forward + strafe * strafe);
                        forward /= length;
                        strafe /= length;
                        
                        float yaw = client.player.getYaw();
                        float yawRad = yaw * ((float) Math.PI / 180f);
                        
                        double motionX = (strafe * Math.cos(yawRad) - forward * Math.sin(yawRad)) * config.flySpeed * 0.05;
                        double motionZ = (forward * Math.cos(yawRad) + strafe * Math.sin(yawRad)) * config.flySpeed * 0.05;
                        
                        client.player.setVelocity(motionX, velocity.y, motionZ);
                    }
                    
                    if (client.options.jumpKey.isPressed()) {
                        client.player.setVelocity(velocity.x, config.flySpeed * 0.05, velocity.z);
                    } else if (client.options.sneakKey.isPressed()) {
                        client.player.setVelocity(velocity.x, -config.flySpeed * 0.05, velocity.z);
                    }
                }
            } else if (wasEnabled) {
                if (!client.player.isCreative() && !client.player.isSpectator()) {
                    client.player.getAbilities().flying = false;
                    client.player.getAbilities().allowFlying = false;
                }
                wasEnabled = false;
            }
        }
    }
    
    // ==================== SPEED MINE FEATURE ====================
    
    /**
     * Speed Mine feature - increases block breaking speed
     */
    public static class SpeedMineFeature {
        private final ModConfig config;
        
        public SpeedMineFeature(ModConfig config) {
            this.config = config;
        }
        
        public void tick(MinecraftClient client) {
            // Handled through mixins
        }
        
        public boolean isEnabled() {
            return config.speedMineEnabled;
        }
        
        public float getMultiplier() {
            return config.speedMineMultiplier;
        }
    }
    
    // ==================== GUI SCREEN ====================
    
    /**
     * Main GUI screen with tabs for each feature
     */
    public static class ModScreen extends Screen {
        private final ModConfig config;
        private final List<CheckboxWidget> checkboxes = new ArrayList<>();
        private final List<SliderWidget> sliders = new ArrayList<>();
        
        private int currentTab = 0;
        
        public ModScreen() {
            super(Text.literal("Client Mod Menu"));
            this.config = ClientMod.getInstance().getConfig();
        }
        
        @Override
        protected void init() {
            checkboxes.clear();
            sliders.clear();
            
            int centerX = this.width / 2;
            int startY = 60;
            
            // Tab buttons
            int tabWidth = 80;
            int tabY = 30;
            this.addDrawableChild(ButtonWidget.builder(Text.literal("Speed"), button -> {
                currentTab = 0;
                clearAndReinit();
            }).dimensions(centerX - 200, tabY, tabWidth, 20).build());
            
            this.addDrawableChild(ButtonWidget.builder(Text.literal("Xray"), button -> {
                currentTab = 1;
                clearAndReinit();
            }).dimensions(centerX - 110, tabY, tabWidth, 20).build());
            
            this.addDrawableChild(ButtonWidget.builder(Text.literal("Kill Aura"), button -> {
                currentTab = 2;
                clearAndReinit();
            }).dimensions(centerX - 20, tabY, tabWidth, 20).build());
            
            this.addDrawableChild(ButtonWidget.builder(Text.literal("Fly"), button -> {
                currentTab = 3;
                clearAndReinit();
            }).dimensions(centerX + 70, tabY, tabWidth, 20).build());
            
            this.addDrawableChild(ButtonWidget.builder(Text.literal("Speed Mine"), button -> {
                currentTab = 4;
                clearAndReinit();
            }).dimensions(centerX + 160, tabY, tabWidth, 20).build());
            
            // Content based on current tab
            switch (currentTab) {
                case 0: initSpeedTab(centerX, startY); break;
                case 1: initXrayTab(centerX, startY); break;
                case 2: initKillAuraTab(centerX, startY); break;
                case 3: initFlyTab(centerX, startY); break;
                case 4: initSpeedMineTab(centerX, startY); break;
            }
            
            // Done button
            this.addDrawableChild(ButtonWidget.builder(Text.literal("Done"), button -> {
                config.save();
                this.close();
            }).dimensions(centerX - 100, this.height - 30, 200, 20).build());
        }
        
        private void initSpeedTab(int centerX, int startY) {
            CheckboxWidget enabledCheckbox = CheckboxWidget.builder(Text.literal("Enable Speed"), this.textRenderer)
                .pos(centerX - 100, startY)
                .checked(config.speedEnabled)
                .callback((checkbox, checked) -> config.speedEnabled = checked)
                .build();
            this.addDrawableChild(enabledCheckbox);
            checkboxes.add(enabledCheckbox);
            
            SliderWidget speedSlider = new SliderWidget(
                centerX - 100, startY + 30,
                200, 20,
                Text.literal("Speed: " + String.format("%.1f", config.speedMultiplier)),
                (config.speedMultiplier - 1.0) / 9.0
            ) {
                @Override
                protected void updateMessage() {
                    double value = 1.0 + this.value * 9.0;
                    config.speedMultiplier = (float) value;
                    this.setMessage(Text.literal("Speed: " + String.format("%.1f", value)));
                }
                
                @Override
                protected void applyValue() {
                    double value = 1.0 + this.value * 9.0;
                    config.speedMultiplier = (float) value;
                }
            };
            this.addDrawableChild(speedSlider);
            sliders.add(speedSlider);
        }
        
        private void initXrayTab(int centerX, int startY) {
            int y = startY;
            
            CheckboxWidget enabledCheckbox = CheckboxWidget.builder(Text.literal("Enable Xray"), this.textRenderer)
                .pos(centerX - 100, y)
                .checked(config.xrayEnabled)
                .callback((checkbox, checked) -> config.xrayEnabled = checked)
                .build();
            this.addDrawableChild(enabledCheckbox);
            checkboxes.add(enabledCheckbox);
            y += 25;
            
            CheckboxWidget showOresCheckbox = CheckboxWidget.builder(Text.literal("Show Ores"), this.textRenderer)
                .pos(centerX - 100, y)
                .checked(config.showOres)
                .callback((checkbox, checked) -> config.showOres = checked)
                .build();
            this.addDrawableChild(showOresCheckbox);
            checkboxes.add(showOresCheckbox);
            y += 25;
            
            CheckboxWidget diamondsCheckbox = CheckboxWidget.builder(Text.literal("Show Diamonds"), this.textRenderer)
                .pos(centerX - 100, y)
                .checked(config.showDiamonds)
                .callback((checkbox, checked) -> config.showDiamonds = checked)
                .build();
            this.addDrawableChild(diamondsCheckbox);
            checkboxes.add(diamondsCheckbox);
            y += 25;
            
            CheckboxWidget emeraldsCheckbox = CheckboxWidget.builder(Text.literal("Show Emeralds"), this.textRenderer)
                .pos(centerX - 100, y)
                .checked(config.showEmeralds)
                .callback((checkbox, checked) -> config.showEmeralds = checked)
                .build();
            this.addDrawableChild(emeraldsCheckbox);
            checkboxes.add(emeraldsCheckbox);
            y += 25;
            
            CheckboxWidget goldCheckbox = CheckboxWidget.builder(Text.literal("Show Gold"), this.textRenderer)
                .pos(centerX - 100, y)
                .checked(config.showGold)
                .callback((checkbox, checked) -> config.showGold = checked)
                .build();
            this.addDrawableChild(goldCheckbox);
            checkboxes.add(goldCheckbox);
            y += 25;
            
            CheckboxWidget ironCheckbox = CheckboxWidget.builder(Text.literal("Show Iron"), this.textRenderer)
                .pos(centerX - 100, y)
                .checked(config.showIron)
                .callback((checkbox, checked) -> config.showIron = checked)
                .build();
            this.addDrawableChild(ironCheckbox);
            checkboxes.add(ironCheckbox);
            y += 25;
            
            CheckboxWidget coalCheckbox = CheckboxWidget.builder(Text.literal("Show Coal"), this.textRenderer)
                .pos(centerX - 100, y)
                .checked(config.showCoal)
                .callback((checkbox, checked) -> config.showCoal = checked)
                .build();
            this.addDrawableChild(coalCheckbox);
            checkboxes.add(coalCheckbox);
        }
        
        private void initKillAuraTab(int centerX, int startY) {
            int y = startY;
            
            CheckboxWidget enabledCheckbox = CheckboxWidget.builder(Text.literal("Enable Kill Aura"), this.textRenderer)
                .pos(centerX - 100, y)
                .checked(config.killAuraEnabled)
                .callback((checkbox, checked) -> config.killAuraEnabled = checked)
                .build();
            this.addDrawableChild(enabledCheckbox);
            checkboxes.add(enabledCheckbox);
            y += 30;
            
            SliderWidget rangeSlider = new SliderWidget(
                centerX - 100, y,
                200, 20,
                Text.literal("Range: " + String.format("%.1f", config.killAuraRange)),
                (config.killAuraRange - 1.0) / 5.0
            ) {
                @Override
                protected void updateMessage() {
                    double value = 1.0 + this.value * 5.0;
                    config.killAuraRange = (float) value;
                    this.setMessage(Text.literal("Range: " + String.format("%.1f", value)));
                }
                
                @Override
                protected void applyValue() {
                    double value = 1.0 + this.value * 5.0;
                    config.killAuraRange = (float) value;
                }
            };
            this.addDrawableChild(rangeSlider);
            sliders.add(rangeSlider);
            y += 30;
            
            SliderWidget delaySlider = new SliderWidget(
                centerX - 100, y,
                200, 20,
                Text.literal("Delay: " + config.killAuraDelay + " ticks"),
                config.killAuraDelay / 20.0
            ) {
                @Override
                protected void updateMessage() {
                    int value = (int) (this.value * 20);
                    config.killAuraDelay = value;
                    this.setMessage(Text.literal("Delay: " + value + " ticks"));
                }
                
                @Override
                protected void applyValue() {
                    config.killAuraDelay = (int) (this.value * 20);
                }
            };
            this.addDrawableChild(delaySlider);
            sliders.add(delaySlider);
            y += 30;
            
            CheckboxWidget playersCheckbox = CheckboxWidget.builder(Text.literal("Target Players"), this.textRenderer)
                .pos(centerX - 100, y)
                .checked(config.killAuraPlayers)
                .callback((checkbox, checked) -> config.killAuraPlayers = checked)
                .build();
            this.addDrawableChild(playersCheckbox);
            checkboxes.add(playersCheckbox);
            y += 25;
            
            CheckboxWidget mobsCheckbox = CheckboxWidget.builder(Text.literal("Target Mobs"), this.textRenderer)
                .pos(centerX - 100, y)
                .checked(config.killAuraMobs)
                .callback((checkbox, checked) -> config.killAuraMobs = checked)
                .build();
            this.addDrawableChild(mobsCheckbox);
            checkboxes.add(mobsCheckbox);
        }
        
        private void initFlyTab(int centerX, int startY) {
            CheckboxWidget enabledCheckbox = CheckboxWidget.builder(Text.literal("Enable Fly"), this.textRenderer)
                .pos(centerX - 100, startY)
                .checked(config.flyEnabled)
                .callback((checkbox, checked) -> config.flyEnabled = checked)
                .build();
            this.addDrawableChild(enabledCheckbox);
            checkboxes.add(enabledCheckbox);
            
            SliderWidget speedSlider = new SliderWidget(
                centerX - 100, startY + 30,
                200, 20,
                Text.literal("Fly Speed: " + String.format("%.1f", config.flySpeed)),
                (config.flySpeed - 0.5) / 4.5
            ) {
                @Override
                protected void updateMessage() {
                    double value = 0.5 + this.value * 4.5;
                    config.flySpeed = (float) value;
                    this.setMessage(Text.literal("Fly Speed: " + String.format("%.1f", value)));
                }
                
                @Override
                protected void applyValue() {
                    double value = 0.5 + this.value * 4.5;
                    config.flySpeed = (float) value;
                }
            };
            this.addDrawableChild(speedSlider);
            sliders.add(speedSlider);
        }
        
        private void initSpeedMineTab(int centerX, int startY) {
            CheckboxWidget enabledCheckbox = CheckboxWidget.builder(Text.literal("Enable Speed Mine"), this.textRenderer)
                .pos(centerX - 100, startY)
                .checked(config.speedMineEnabled)
                .callback((checkbox, checked) -> config.speedMineEnabled = checked)
                .build();
            this.addDrawableChild(enabledCheckbox);
            checkboxes.add(enabledCheckbox);
            
            SliderWidget speedSlider = new SliderWidget(
                centerX - 100, startY + 30,
                200, 20,
                Text.literal("Mine Speed: " + String.format("%.1f", config.speedMineMultiplier)),
                (config.speedMineMultiplier - 1.0) / 9.0
            ) {
                @Override
                protected void updateMessage() {
                    double value = 1.0 + this.value * 9.0;
                    config.speedMineMultiplier = (float) value;
                    this.setMessage(Text.literal("Mine Speed: " + String.format("%.1f", value)));
                }
                
                @Override
                protected void applyValue() {
                    double value = 1.0 + this.value * 9.0;
                    config.speedMineMultiplier = (float) value;
                }
            };
            this.addDrawableChild(speedSlider);
            sliders.add(speedSlider);
        }
        
        private void clearAndReinit() {
            this.clearChildren();
            this.init();
        }
        
        @Override
        public void render(DrawContext context, int mouseX, int mouseY, float delta) {
            super.render(context, mouseX, mouseY, delta);
            context.drawCenteredTextWithShadow(this.textRenderer, this.title, this.width / 2, 10, 0xFFFFFF);
        }
        
        @Override
        public void removed() {
            if (currentTab == 1) {
                ClientMod.getInstance().getXrayFeature().updateXrayBlocks();
            }
            config.save();
            super.removed();
        }
        
        @Override
        public boolean shouldPause() {
            return false;
        }
    }
    
    // ==================== MIXINS ====================
    
    /**
     * Mixin for block rendering to enable Xray
     */
    @Mixin(Block.class)
    public static class BlockMixin {
        @Inject(method = "shouldDrawSide", at = @At("HEAD"), cancellable = true)
        private static void shouldDrawSide(BlockState state, BlockView world, BlockPos pos, Direction side, BlockPos otherPos, CallbackInfoReturnable<Boolean> cir) {
            if (ClientMod.getInstance() != null && ClientMod.getInstance().getXrayFeature().isEnabled()) {
                Block block = state.getBlock();
                if (ClientMod.getInstance().getXrayFeature().shouldShowBlock(block)) {
                    cir.setReturnValue(true);
                } else {
                    cir.setReturnValue(false);
                }
            }
        }
    }
    
    /**
     * Mixin for player to enable Speed Mine
     */
    @Mixin(net.minecraft.client.network.ClientPlayerEntity.class)
    public static class ClientPlayerEntityMixin {
        @Inject(method = "getBlockBreakingSpeed", at = @At("RETURN"), cancellable = true)
        private void modifyBlockBreakingSpeed(CallbackInfoReturnable<Float> cir) {
            if (ClientMod.getInstance() != null && ClientMod.getInstance().getSpeedMineFeature().isEnabled()) {
                float originalSpeed = cir.getReturnValue();
                float multiplier = ClientMod.getInstance().getSpeedMineFeature().getMultiplier();
                cir.setReturnValue(originalSpeed * multiplier);
            }
        }
    }
    
    /**
     * Mixin for game renderer to add fullbright for Xray
     */
    @Mixin(net.minecraft.client.render.GameRenderer.class)
    public static class GameRendererMixin {
        @Inject(method = "getNightVisionStrength", at = @At("HEAD"), cancellable = true)
        private static void getNightVisionStrength(CallbackInfoReturnable<Float> cir) {
            if (ClientMod.getInstance() != null && ClientMod.getInstance().getXrayFeature().isEnabled()) {
                cir.setReturnValue(1.0f);
            }
        }
    }
}
