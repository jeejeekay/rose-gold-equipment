package net.igobyjake.rosegoldequipment.item;

import net.igobyjake.rosegoldequipment.config.RgeConfig;
import net.igobyjake.rosegoldequipment.rosegoldequipment;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.DiggerItem;
import net.minecraft.world.item.HoeItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.PickaxeItem;
import net.minecraft.world.item.ShovelItem;
import net.minecraft.world.item.SwordItem;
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
    public static final DeferredItem<Item> ROSE_GOLD_INGOT = ITEMS.registerSimpleItem("rose_gold_ingot");
    public static final DeferredItem<Item> ROSE_GOLD_NUGGET = ITEMS.registerSimpleItem("rose_gold_nugget");
    public static final DeferredItem<Item> RAW_ROSE_GOLD = ITEMS.registerSimpleItem("raw_rose_gold");

    // ---- Food ----
    public static final DeferredItem<Item> ROSE_GILDED_BEETROOT = FOODS.registerItem("rose_gilded_beetroot",
            properties -> new Item(properties.food(ModFoodProperties.ROSE_GILDED_BEETROOT)));
    public static final DeferredItem<Item> ROSEY_BEETROOT_STEW = FOODS.registerItem("rosey_beetroot_stew",
            properties -> new LeftoverFoodItem(properties.stacksTo(1).food(ModFoodProperties.ROSEY_BEETROOT_STEW), () -> Items.BOWL));
    public static final DeferredItem<Item> ROSE_GILDED_COOKIE = FOODS.registerItem("rose_gilded_cookie",
            properties -> new Item(properties.food(ModFoodProperties.ROSE_GILDED_COOKIE)));
    public static final DeferredItem<Item> ROSE_GILDED_MUSHROOM = FOODS.registerItem("rose_gilded_mushroom",
            properties -> new Item(properties.food(ModFoodProperties.ROSE_GILDED_MUSHROOM)));
    // Omelette -> partial -> crumbs -> bowl (each bite leaves the next stage behind)
    public static final DeferredItem<Item> ROSE_MUSHROOM_CRUMBS = FOODS.registerItem("rose_mushroom_crumbs",
            properties -> new LeftoverFoodItem(properties.stacksTo(1).food(ModFoodProperties.OMELETTE), () -> Items.BOWL));
    public static final DeferredItem<Item> ROSE_MUSHROOM_PARTIAL = FOODS.registerItem("rose_mushroom_partial",
            properties -> new LeftoverFoodItem(properties.stacksTo(1).food(ModFoodProperties.OMELETTE), ROSE_MUSHROOM_CRUMBS));
    public static final DeferredItem<Item> ROSE_MUSHROOM_OMELETTE = FOODS.registerItem("rose_mushroom_omelette",
            properties -> new LeftoverFoodItem(properties.stacksTo(1).food(ModFoodProperties.OMELETTE), ROSE_MUSHROOM_PARTIAL));
    // Full jelly -> half jelly
    public static final DeferredItem<Item> ROSE_HALF_JELLY = FOODS.registerItem("rose_half_jelly",
            properties -> new Item(properties.stacksTo(1).food(ModFoodProperties.JELLY)));
    public static final DeferredItem<Item> ROSE_FULL_JELLY = FOODS.registerItem("rose_full_jelly",
            properties -> new LeftoverFoodItem(properties.stacksTo(1).food(ModFoodProperties.JELLY), ROSE_HALF_JELLY));

    // ---- Tools ----
    public static final DeferredItem<SwordItem> ROSE_GOLDEN_SWORD = ITEMS.registerItem("rose_golden_sword",
            properties -> new SwordItem(ModToolTiers.ROSE_GOLD, properties.attributes(SwordItem.createAttributes(ModToolTiers.ROSE_GOLD, 4, -2.4F))));
    public static final DeferredItem<PickaxeItem> ROSE_GOLDEN_PICKAXE = ITEMS.registerItem("rose_golden_pickaxe",
            properties -> new PickaxeItem(ModToolTiers.ROSE_GOLD, properties.attributes(DiggerItem.createAttributes(ModToolTiers.ROSE_GOLD, 2.0F, -2.8F))));
    public static final DeferredItem<ShovelItem> ROSE_GOLDEN_SHOVEL = ITEMS.registerItem("rose_golden_shovel",
            properties -> new ShovelItem(ModToolTiers.ROSE_GOLD, properties.attributes(DiggerItem.createAttributes(ModToolTiers.ROSE_GOLD, 2.5F, -3.0F))));
    public static final DeferredItem<AxeItem> ROSE_GOLDEN_AXE = ITEMS.registerItem("rose_golden_axe",
            properties -> new AxeItem(ModToolTiers.ROSE_GOLD, properties.attributes(DiggerItem.createAttributes(ModToolTiers.ROSE_GOLD, 7.0F, -3.1F))));
    public static final DeferredItem<HoeItem> ROSE_GOLDEN_HOE = ITEMS.registerItem("rose_golden_hoe",
            properties -> new HoeItem(ModToolTiers.ROSE_GOLD, properties.attributes(DiggerItem.createAttributes(ModToolTiers.ROSE_GOLD, -1.0F, -1.0F))));

    // ---- Armor ----
    public static final DeferredItem<ArmorItem> ROSE_GOLDEN_HELMET = armor("rose_golden_helmet", ArmorItem.Type.HELMET);
    public static final DeferredItem<ArmorItem> ROSE_GOLDEN_CHESTPLATE = armor("rose_golden_chestplate", ArmorItem.Type.CHESTPLATE);
    public static final DeferredItem<ArmorItem> ROSE_GOLDEN_LEGGINGS = armor("rose_golden_leggings", ArmorItem.Type.LEGGINGS);
    public static final DeferredItem<ArmorItem> ROSE_GOLDEN_BOOTS = armor("rose_golden_boots", ArmorItem.Type.BOOTS);

    // ---- Horse armor ----
    public static final DeferredItem<AnimalArmorItem> ROSE_GOLDEN_HORSE_ARMOR = ITEMS.registerItem("rose_golden_horse_armor",
            properties -> new AnimalArmorItem(ModArmorMaterials.ROSE_GOLD_BODY, AnimalArmorItem.BodyType.EQUESTRIAN, false, properties.stacksTo(1)));

    private static DeferredItem<ArmorItem> armor(String name, ArmorItem.Type type) {
        return ITEMS.registerItem(name, properties -> new ArmorItem(ModArmorMaterials.ROSE_GOLD, type,
                properties.durability(ArmorStats.durability(type))));
    }

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
        if (!RgeConfig.notHungry) {
            FOODS.register(eventBus);
        }
    }
}
