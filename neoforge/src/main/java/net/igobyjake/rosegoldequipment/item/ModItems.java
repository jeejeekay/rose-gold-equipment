package net.igobyjake.rosegoldequipment.item;

import net.igobyjake.rosegoldequipment.config.RgeConfig;
import net.igobyjake.rosegoldequipment.rosegoldequipment;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.HoeItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.PickaxeItem;
import net.minecraft.world.item.ShovelItem;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.equipment.ArmorType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.minecraft.world.item.AnimalArmorItem;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(rosegoldequipment.MOD_ID);
    // The foods have their own register, so the not_hungry setting can leave them out of the game entirely.
    // With not_hungry on, the food fields below exist but are never filled in: don't call .get() on them.
    public static final DeferredRegister.Items FOODS = DeferredRegister.createItems(rosegoldequipment.MOD_ID);

    // The ingot is a trim material through data/rosegoldequipment/trim_material/rose_gold.json and #minecraft:trim_materials.
    public static final DeferredItem<Item> ROSE_GOLD_INGOT = ITEMS.registerItem("rose_gold_ingot",
            Item::new);
    public static final DeferredItem<Item> ROSE_GOLD_NUGGET = ITEMS.registerItem("rose_gold_nugget", Item::new);
    public static final DeferredItem<Item> RAW_ROSE_GOLD = ITEMS.registerItem("raw_rose_gold", Item::new);

    // ---- Food ----
    public static final DeferredItem<Item> ROSE_GILDED_BEETROOT = FOODS.registerItem("rose_gilded_beetroot",
            properties -> new Item(properties.food(ModFoodProperties.ROSE_GILDED_BEETROOT, ModFoodProperties.ROSE_GILDED_BEETROOT_EFFECT)));
    public static final DeferredItem<Item> ROSEY_BEETROOT_STEW = FOODS.registerItem("rosey_beetroot_stew",
            properties -> new Item(properties.stacksTo(1).food(ModFoodProperties.ROSEY_BEETROOT_STEW, ModFoodProperties.ROSEY_BEETROOT_STEW_EFFECT)
                    .usingConvertsTo(Items.BOWL)));
    public static final DeferredItem<Item> ROSE_GILDED_COOKIE = FOODS.registerItem("rose_gilded_cookie",
            properties -> new Item(properties.food(ModFoodProperties.ROSE_GILDED_COOKIE, ModFoodProperties.ROSE_GILDED_COOKIE_EFFECT)));
    public static final DeferredItem<Item> ROSE_GILDED_MUSHROOM = FOODS.registerItem("rose_gilded_mushroom",
            properties -> new Item(properties.food(ModFoodProperties.ROSE_GILDED_MUSHROOM, ModFoodProperties.ROSE_GILDED_MUSHROOM_EFFECT)));

    // Omelette -> partial -> crumbs -> bowl (each bite leaves the next stage behind)
    public static final DeferredItem<Item> ROSE_MUSHROOM_CRUMBS = FOODS.registerItem("rose_mushroom_crumbs",
            properties -> new Item(properties.stacksTo(1).food(ModFoodProperties.ROSE_MUSHROOM_CRUMBS, ModFoodProperties.ROSE_MUSHROOM_OMELETTE_EFFECT)
                    .usingConvertsTo(Items.BOWL)));
    public static final DeferredItem<Item> ROSE_MUSHROOM_PARTIAL = FOODS.registerItem("rose_mushroom_partial",
            properties -> new Item(properties.stacksTo(1).food(ModFoodProperties.ROSE_MUSHROOM_PARTIAL, ModFoodProperties.ROSE_MUSHROOM_OMELETTE_EFFECT)
                    .usingConvertsTo(ROSE_MUSHROOM_CRUMBS.get())));
    public static final DeferredItem<Item> ROSE_MUSHROOM_OMELETTE = FOODS.registerItem("rose_mushroom_omelette",
            properties -> new Item(properties.stacksTo(1).food(ModFoodProperties.ROSE_MUSHROOM_OMELETTE, ModFoodProperties.ROSE_MUSHROOM_OMELETTE_EFFECT)
                    .usingConvertsTo(ROSE_MUSHROOM_PARTIAL.get())));

    // Full jelly -> half jelly
    public static final DeferredItem<Item> ROSE_HALF_JELLY = FOODS.registerItem("rose_half_jelly",
            properties -> new Item(properties.stacksTo(1).food(ModFoodProperties.ROSE_HALF_JELLY, ModFoodProperties.ROSE_FULL_JELLY_EFFECT)));
    public static final DeferredItem<Item> ROSE_FULL_JELLY = FOODS.registerItem("rose_full_jelly",
            properties -> new Item(properties.stacksTo(1).food(ModFoodProperties.ROSE_FULL_JELLY, ModFoodProperties.ROSE_FULL_JELLY_EFFECT)
                    .usingConvertsTo(ROSE_HALF_JELLY.get())));

    // ---- Tools ----
    public static final DeferredItem<SwordItem> ROSE_GOLDEN_SWORD = ITEMS.registerItem("rose_golden_sword",
            properties -> new SwordItem(ModToolTiers.ROSE_GOLD, 4.0F, -2.4F, properties));
    public static final DeferredItem<PickaxeItem> ROSE_GOLDEN_PICKAXE = ITEMS.registerItem("rose_golden_pickaxe",
            properties -> new PickaxeItem(ModToolTiers.ROSE_GOLD, 2.0F, -2.8F, properties));
    public static final DeferredItem<ShovelItem> ROSE_GOLDEN_SHOVEL = ITEMS.registerItem("rose_golden_shovel",
            properties -> new ShovelItem(ModToolTiers.ROSE_GOLD, 2.5F, -3.0F, properties));
    public static final DeferredItem<AxeItem> ROSE_GOLDEN_AXE = ITEMS.registerItem("rose_golden_axe",
            properties -> new AxeItem(ModToolTiers.ROSE_GOLD, 7.0F, -3.1F, properties));
    public static final DeferredItem<HoeItem> ROSE_GOLDEN_HOE = ITEMS.registerItem("rose_golden_hoe",
            properties -> new HoeItem(ModToolTiers.ROSE_GOLD, -1.0F, -1.0F, properties));

    // ---- Armor ----
    public static final DeferredItem<ArmorItem> ROSE_GOLDEN_HELMET = ITEMS.registerItem("rose_golden_helmet",
            properties -> new ArmorItem(ModArmorMaterials.ROSE_GOLD_ARMOR_MATERIAL, ArmorType.HELMET, properties));
    public static final DeferredItem<ArmorItem> ROSE_GOLDEN_CHESTPLATE = ITEMS.registerItem("rose_golden_chestplate",
            properties -> new ArmorItem(ModArmorMaterials.ROSE_GOLD_ARMOR_MATERIAL, ArmorType.CHESTPLATE, properties));
    public static final DeferredItem<ArmorItem> ROSE_GOLDEN_LEGGINGS = ITEMS.registerItem("rose_golden_leggings",
            properties -> new ArmorItem(ModArmorMaterials.ROSE_GOLD_ARMOR_MATERIAL, ArmorType.LEGGINGS, properties));
    public static final DeferredItem<ArmorItem> ROSE_GOLDEN_BOOTS = ITEMS.registerItem("rose_golden_boots",
            properties -> new ArmorItem(ModArmorMaterials.ROSE_GOLD_ARMOR_MATERIAL, ArmorType.BOOTS, properties));

    // ---- Horse armor ----
    public static final DeferredItem<AnimalArmorItem> ROSE_GOLDEN_HORSE_ARMOR = ITEMS.registerItem("rose_golden_horse_armor",
            properties -> new AnimalArmorItem(ModArmorMaterials.ROSE_GOLD_BODY_ARMOR_MATERIAL, AnimalArmorItem.BodyType.EQUESTRIAN, properties.stacksTo(1)));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
        if (!RgeConfig.notHungry) {
            FOODS.register(eventBus);
        }
    }
}
