package net.igobyjake.rosegoldequipment.config;

import com.electronwill.nightconfig.core.file.CommentedFileConfig;
import net.igobyjake.rosegoldequipment.rosegoldequipment;
import net.minecraftforge.common.ForgeConfigSpec;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.loading.FMLPaths;

import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Forge side of the settings: config/rosegoldequipment-common.toml.
 * The file is read here, at the very start of loading and before any item is created, so changes
 * need a game restart. A server and its players should use the same values.
 */
public final class ModConfigs {
    public static final ForgeConfigSpec COMMON_SPEC;

    static {
        ForgeConfigSpec.Builder builder = new ForgeConfigSpec.Builder();
        builder.comment("Rose Gold Equipment Config", "Bonus Attack damage of the rose golden tools.")
                .defineInRange("bonus_attack_damage", RgeConfig.DEFAULT_BONUS_ATTACK_DAMAGE,
                        RgeConfig.MIN_BONUS_ATTACK_DAMAGE, RgeConfig.MAX_BONUS_ATTACK_DAMAGE);
        builder.comment("Not Hungry: set to true to remove all rose gold foods from the game.")
                .define("not_hungry", false);
        builder.comment("Rose diamonds: give rose gold tools and armor diamond durability and stats.")
                .define("rose_diamonds", false);
        COMMON_SPEC = builder.build();
    }

    private ModConfigs() {}

    /** Call first thing in the mod constructor. */
    public static void register() {
        ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, COMMON_SPEC);
        Path file = FMLPaths.CONFIGDIR.get().resolve(rosegoldequipment.MOD_ID + "-common.toml");
        if (!Files.exists(file)) return;   // first start: defaults (Forge writes the file)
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
