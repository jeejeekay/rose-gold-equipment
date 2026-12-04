package net.igobyjake.rosegoldequipment.config;

import com.electronwill.nightconfig.core.file.CommentedFileConfig;
import net.igobyjake.rosegoldequipment.rosegoldequipment;
import net.minecraftforge.common.ForgeConfigSpec;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.loading.FMLEnvironment;
import net.minecraftforge.fml.loading.FMLPaths;
import net.minecraftforge.client.ConfigScreenHandler;

import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Forge side of the settings: config/rosegoldequipment-startup.toml (same file as on newer versions).
 * In game: Mods -> Rose Gold Equipment -> Config, when Cloth Config is installed (optional).
 * The file is read at the very start, before any item is created, so changes need a game restart.
 * A server and its players should use the same values.
 */
public final class ModConfigs {
    public static final String FILE_NAME = rosegoldequipment.MOD_ID + "-startup.toml";
    public static final ForgeConfigSpec SPEC;
    private static final ForgeConfigSpec.DoubleValue BONUS_ATTACK_DAMAGE;
    private static final ForgeConfigSpec.BooleanValue NOT_HUNGRY;
    private static final ForgeConfigSpec.BooleanValue ROSE_DIAMONDS;

    static {
        ForgeConfigSpec.Builder builder = new ForgeConfigSpec.Builder();
        BONUS_ATTACK_DAMAGE = builder
                .comment("Rose Gold Equipment Config", "Bonus Attack damage of the rose golden tools.")
                .defineInRange("bonus_attack_damage", RgeConfig.DEFAULT_BONUS_ATTACK_DAMAGE,
                        RgeConfig.MIN_BONUS_ATTACK_DAMAGE, RgeConfig.MAX_BONUS_ATTACK_DAMAGE);
        NOT_HUNGRY = builder
                .comment("Not Hungry: set to true to remove all rose gold foods from the game.")
                .define("not_hungry", false);
        ROSE_DIAMONDS = builder
                .comment("Rose diamonds: give rose gold tools and armor diamond durability and stats.")
                .define("rose_diamonds", false);
        SPEC = builder.build();
    }

    private ModConfigs() {}

    /** Call first thing in the mod constructor. */
    public static void register() {
        ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, SPEC, FILE_NAME);
        if (FMLEnvironment.dist.isClient() && ModList.get().isLoaded("cloth_config")) {
            ModLoadingContext.get().registerExtensionPoint(ConfigScreenHandler.ConfigScreenFactory.class,
                    () -> new ConfigScreenHandler.ConfigScreenFactory((minecraft, parent) -> ClothConfigScreen.create(parent)));
        }
        Path file = FMLPaths.CONFIGDIR.get().resolve(FILE_NAME);
        if (!Files.exists(file)) return;   // first start: defaults (the file gets written)
        try (CommentedFileConfig config = CommentedFileConfig.of(file)) {
            config.load();
            if (config.get("bonus_attack_damage") instanceof Number n) {
                RgeConfig.bonusAttackDamage = Math.max(RgeConfig.MIN_BONUS_ATTACK_DAMAGE, Math.min(RgeConfig.MAX_BONUS_ATTACK_DAMAGE, n.doubleValue()));
            }
            if (config.get("not_hungry") instanceof Boolean b) RgeConfig.notHungry = b;
            if (config.get("rose_diamonds") instanceof Boolean b) RgeConfig.roseDiamonds = b;
        } catch (Exception e) {
            rosegoldequipment.LOGGER.warn("Couldn't read " + file + ", using defaults", e);
        }
    }

    /** Writes what the settings screen changed back to the file. */
    public static void save() {
        BONUS_ATTACK_DAMAGE.set(RgeConfig.bonusAttackDamage);
        NOT_HUNGRY.set(RgeConfig.notHungry);
        ROSE_DIAMONDS.set(RgeConfig.roseDiamonds);
        SPEC.save();
    }
}
