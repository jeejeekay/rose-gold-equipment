package net.igobyjake.rosegoldequipment.config;

import net.igobyjake.rosegoldequipment.rosegoldequipment;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.common.ModConfigSpec;

/**
 * NeoForge side of the settings: config/rosegoldequipment-startup.toml, also editable in game from
 * Mods -> Rose Gold Equipment -> Config (NeoForge draws that screen for us). "Startup" type = read
 * before items are created, so NeoForge's screen will say a restart is needed after changing them.
 */
public final class ModConfigs {
    public static final ModConfigSpec STARTUP_SPEC;
    private static final ModConfigSpec.DoubleValue BONUS_ATTACK_DAMAGE;
    private static final ModConfigSpec.BooleanValue FOOD_EFFECTS;
    private static final ModConfigSpec.BooleanValue ROSE_DIAMONDS;

    static {
        ModConfigSpec.Builder builder = new ModConfigSpec.Builder();
        BONUS_ATTACK_DAMAGE = builder
                .comment("Rose Gold Equipment Config", "Bonus Attack damage of the rose golden tools.")
                .translation("rosegoldequipment.configuration.bonus_attack_damage")
                .defineInRange("bonus_attack_damage", RgeConfig.DEFAULT_BONUS_ATTACK_DAMAGE,
                        RgeConfig.MIN_BONUS_ATTACK_DAMAGE, RgeConfig.MAX_BONUS_ATTACK_DAMAGE);
        FOOD_EFFECTS = builder
                .comment("Rose gold foods give their potion effects. Off = they only fill hunger.")
                .translation("rosegoldequipment.configuration.food_effects")
                .define("food_effects", true);
        ROSE_DIAMONDS = builder
                .comment("Rose diamonds: give rose gold tools and armor diamond durability and stats.")
                .translation("rosegoldequipment.configuration.rose_diamonds")
                .define("rose_diamonds", false);
        STARTUP_SPEC = builder.build();
    }

    private ModConfigs() {}

    /** Call first thing in the mod constructor: startup configs are read the moment they're registered. */
    public static void register(ModContainer container) {
        container.registerConfig(ModConfig.Type.STARTUP, STARTUP_SPEC);
        try {
            RgeConfig.bonusAttackDamage = BONUS_ATTACK_DAMAGE.get();
            RgeConfig.foodEffects = FOOD_EFFECTS.get();
            RgeConfig.roseDiamonds = ROSE_DIAMONDS.get();
        } catch (IllegalStateException e) {
            rosegoldequipment.LOGGER.warn("Couldn't read the Rose Gold Equipment config, using defaults", e);
        }
    }
}
