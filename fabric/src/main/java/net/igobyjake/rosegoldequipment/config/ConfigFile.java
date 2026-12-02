package net.igobyjake.rosegoldequipment.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import net.fabricmc.loader.api.FabricLoader;
import net.igobyjake.rosegoldequipment.rosegoldequipment;

import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Fabric side of the settings: config/rosegoldequipment.json. Loaded at the start of onInitialize
 * (before any item exists); edited in game through Mod Menu + Cloth Config if they're installed
 * (see ClothConfigScreen). Changes need a restart.
 */
public final class ConfigFile {
    private static final Path PATH = FabricLoader.getInstance().getConfigDir().resolve("rosegoldequipment.json");
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();

    private ConfigFile() {}

    public static void load() {
        try {
            if (Files.exists(PATH)) {
                JsonObject json = JsonParser.parseString(Files.readString(PATH)).getAsJsonObject();
                if (json.has("bonus_attack_damage")) {
                    RgeConfig.bonusAttackDamage = Math.max(RgeConfig.MIN_BONUS_ATTACK_DAMAGE,
                            Math.min(RgeConfig.MAX_BONUS_ATTACK_DAMAGE, json.get("bonus_attack_damage").getAsDouble()));
                }
                if (json.has("rose_diamonds")) {
                    RgeConfig.roseDiamonds = json.get("rose_diamonds").getAsBoolean();
                } else if (json.has("diamond_durability")) {   // the old name of this setting (before 1.11.0)
                    RgeConfig.roseDiamonds = json.get("diamond_durability").getAsBoolean();
                }
                if (json.has("food_effects")) RgeConfig.foodEffects = json.get("food_effects").getAsBoolean();
            }
        } catch (Exception e) {
            rosegoldequipment.LOGGER.warn("Couldn't read " + PATH + ", using defaults", e);
        }
        save();   // writes the file the first time, and adds any settings that are missing
    }

    public static void save() {
        JsonObject json = new JsonObject();
        json.addProperty("_comment", "Rose Gold Equipment Config. Restart Minecraft after changing it.");
        json.addProperty("_bonus_attack_damage", "Bonus Attack damage of the rose golden tools. Default: 0.0, range 0.0 ~ 50.0");
        json.addProperty("bonus_attack_damage", RgeConfig.bonusAttackDamage);
        json.addProperty("_food_effects", "Rose gold foods give their potion effects. Off = they only fill hunger.");
        json.addProperty("food_effects", RgeConfig.foodEffects);
        json.addProperty("_rose_diamonds", "Rose diamonds: give rose gold tools and armor diamond durability and stats.");
        json.addProperty("rose_diamonds", RgeConfig.roseDiamonds);
        try {
            Files.createDirectories(PATH.getParent());
            Files.writeString(PATH, GSON.toJson(json));
        } catch (Exception e) {
            rosegoldequipment.LOGGER.warn("Couldn't write " + PATH, e);
        }
    }
}
