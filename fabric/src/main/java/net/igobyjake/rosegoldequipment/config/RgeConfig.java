package net.igobyjake.rosegoldequipment.config;

/**
 * Rose Gold Equipment's settings, as plain values the rest of the mod reads.
 *
 * The loader fills these in at the very start of mod loading (NeoForge: the "startup" config,
 * config/rosegoldequipment-startup.toml; Fabric: config/rosegoldequipment.json), before any item
 * is created - so they need a game RESTART to take effect, and a server and its players should
 * use the same values.
 *
 * Vanilla-only (same file on Fabric and NeoForge).
 */
public final class RgeConfig {
    public static final double DEFAULT_BONUS_ATTACK_DAMAGE = 0.0;
    public static final double MIN_BONUS_ATTACK_DAMAGE = 0.0;
    public static final double MAX_BONUS_ATTACK_DAMAGE = 50.0;

    /**
     * Extra attack damage for every rose golden tool (sword, spear jab, pickaxe, shovel, axe, hoe).
     * 0 = normal (sword 6, like iron). 1 = sword 7 (diamond), 2 = sword 8 (netherite).
     */
    public static double bonusAttackDamage = DEFAULT_BONUS_ATTACK_DAMAGE;
    /**
     * "Rose diamonds": rose gold tools and armor get diamond durability (tools 1561 instead of 466,
     * armor x33 instead of x20) and the armor gets diamond protection (3/8/6/3 armor, 2 toughness
     * per piece instead of 3/7/5/2 and 0). Mining level, speed and damage don't change.
     */
    public static boolean roseDiamonds = false;
    /** Not Hungry: true = the rose gold foods are not added to the game at all (no items, recipes or creative tab entries). */
    public static boolean notHungry = false;

    private RgeConfig() {}

    /** Added to the rose gold tool materials' attack bonus, so every tool gets it. */
    public static float bonusAttackDamage() {
        return (float) bonusAttackDamage;
    }

    public static int toolDurability() {
        return roseDiamonds ? 1561 : 466;
    }

    /** Armor durability = this x 11 (helmet), 16 (chestplate), 15 (leggings), 13 (boots). */
    public static int armorDurabilityMultiplier() {
        return roseDiamonds ? 33 : 20;
    }

    /** Armor points per piece: helmet, chestplate, leggings, boots, body (animal armor). */
    public static int[] armorPoints() {
        return roseDiamonds ? new int[]{3, 8, 6, 3, 11} : new int[]{3, 7, 5, 2, 4};
    }

    /** Armor toughness per piece. */
    public static float armorToughness() {
        return roseDiamonds ? 2.0f : 0.0f;
    }
}
