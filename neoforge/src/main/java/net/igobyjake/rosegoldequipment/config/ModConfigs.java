package net.igobyjake.rosegoldequipment.config;

import com.electronwill.nightconfig.core.file.CommentedFileConfig;
import net.igobyjake.rosegoldequipment.rosegoldequipment;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.ModLoadingContext;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.loading.FMLPaths;
import net.neoforged.neoforge.common.ModConfigSpec;

import java.nio.file.Files;
import java.nio.file.Path;

/**
 * NeoForge side of the settings: config/rosegoldequipment-common.toml.
 * This NeoForge version has no "startup" config type, so the file is also read directly here, before
 * any item is created. Changes need a game restart; a server and its players should use the same values.
 */
public final class ModConfigs {
    public static final ModConfigSpec COMMON_SPEC;
    private static final ModConfigSpec.DoubleValue BONUS_ATTACK_DAMAGE;
    private static final ModConfigSpec.BooleanValue NOT_HUNGRY;
    private static final ModConfigSpec.BooleanValue ROSE_DIAMONDS;

    static {
        ModConfigSpec.Builder builder = new ModConfigSpec.Builder();
        BONUS_ATTACK_DAMAGE = builder
                .comment("Rose Gold Equipment Config", "Bonus Attack damage of the rose golden tools.")
                .translation("rosegoldequipment.configuration.bonus_attack_damage")
                .defineInRange("bonus_attack_damage", RgeConfig.DEFAULT_BONUS_ATTACK_DAMAGE,
                        RgeConfig.MIN_BONUS_ATTACK_DAMAGE, RgeConfig.MAX_BONUS_ATTACK_DAMAGE);
        NOT_HUNGRY = builder
                .comment("Not Hungry: set to true to remove all rose gold foods from the game.")
                .translation("rosegoldequipment.configuration.not_hungry")
                .define("not_hungry", false);
        ROSE_DIAMONDS = builder
                .comment("Rose diamonds: give rose gold tools and armor diamond durability and stats.")
                .translation("rosegoldequipment.configuration.rose_diamonds")
                .define("rose_diamonds", false);
        COMMON_SPEC = builder.build();
    }

    private ModConfigs() {}

    /** Call first thing in the mod constructor. */
    public static void register(ModContainer container) {
        ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, COMMON_SPEC);
        Path file = FMLPaths.CONFIGDIR.get().resolve(rosegoldequipment.MOD_ID + "-common.toml");
        if (!Files.exists(file)) return;   // first start: defaults (NeoForge writes the file)
        try (CommentedFileConfig config = CommentedFileConfig.of(file)) {
            config.load();
            Object bonus = config.get("bonus_attack_damage");
            if (bonus instanceof Number n) {
                RgeConfig.bonusAttackDamage = Math.max(RgeConfig.MIN_BONUS_ATTACK_DAMAGE, Math.min(RgeConfig.MAX_BONUS_ATTACK_DAMAGE, n.doubleValue()));
            }
            if (config.get("not_hungry") instanceof Boolean b) RgeConfig.notHungry = b;
            if (config.get("rose_diamonds") instanceof Boolean b) RgeConfig.roseDiamonds = b;
        } catch (Exception e) {
            rosegoldequipment.LOGGER.warn("Couldn't read " + file + ", using defaults", e);
        }
    }
}
