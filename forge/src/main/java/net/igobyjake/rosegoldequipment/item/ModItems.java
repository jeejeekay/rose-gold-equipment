package net.igobyjake.rosegoldequipment.item;

import net.igobyjake.rosegoldequipment.config.RgeConfig;
import net.igobyjake.rosegoldequipment.rosegoldequipment;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.HoeItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.PickaxeItem;
import net.minecraft.world.item.ShovelItem;
import net.minecraft.world.item.SwordItem;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.minecraft.world.item.HorseArmorItem;
import net.minecraft.resources.ResourceLocation;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, rosegoldequipment.MOD_ID);
    // The foods have their own register, so the not_hungry setting can leave them out of the game entirely.
    // With not_hungry on, the food fields below exist but are never filled in: don't call .get() on them.
    public static final DeferredRegister<Item> FOODS = DeferredRegister.create(ForgeRegistries.ITEMS, rosegoldequipment.MOD_ID);

    // The ingot is a trim material through data/rosegoldequipment/trim_material/rose_gold.json and #minecraft:trim_materials.
    public static final RegistryObject<Item> ROSE_GOLD_INGOT = ITEMS.register("rose_gold_ingot", () -> new Item(ModCreativeModeTabs.props()));
    public static final RegistryObject<Item> ROSE_GOLD_NUGGET = ITEMS.register("rose_gold_nugget", () -> new Item(ModCreativeModeTabs.props()));
    public static final RegistryObject<Item> RAW_ROSE_GOLD = ITEMS.register("raw_rose_gold", () -> new Item(ModCreativeModeTabs.props()));

    // ---- Food ----
    public static final RegistryObject<Item> ROSE_GILDED_BEETROOT = FOODS.register("rose_gilded_beetroot",
            () -> new Item(ModCreativeModeTabs.props().food(ModFoodProperties.ROSE_GILDED_BEETROOT)));
    public static final RegistryObject<Item> ROSEY_BEETROOT_STEW = FOODS.register("rosey_beetroot_stew",
            () -> new LeftoverFoodItem(ModCreativeModeTabs.props().stacksTo(1).food(ModFoodProperties.ROSEY_BEETROOT_STEW), () -> Items.BOWL));
    public static final RegistryObject<Item> ROSE_GILDED_COOKIE = FOODS.register("rose_gilded_cookie",
            () -> new Item(ModCreativeModeTabs.props().food(ModFoodProperties.ROSE_GILDED_COOKIE)));
    public static final RegistryObject<Item> ROSE_GILDED_MUSHROOM = FOODS.register("rose_gilded_mushroom",
            () -> new Item(ModCreativeModeTabs.props().food(ModFoodProperties.ROSE_GILDED_MUSHROOM)));
    // Omelette -> partial -> crumbs -> bowl (each bite leaves the next stage behind)
    public static final RegistryObject<Item> ROSE_MUSHROOM_CRUMBS = FOODS.register("rose_mushroom_crumbs",
            () -> new LeftoverFoodItem(ModCreativeModeTabs.props().stacksTo(1).food(ModFoodProperties.OMELETTE), () -> Items.BOWL));
    public static final RegistryObject<Item> ROSE_MUSHROOM_PARTIAL = FOODS.register("rose_mushroom_partial",
            () -> new LeftoverFoodItem(ModCreativeModeTabs.props().stacksTo(1).food(ModFoodProperties.OMELETTE), ROSE_MUSHROOM_CRUMBS));
    public static final RegistryObject<Item> ROSE_MUSHROOM_OMELETTE = FOODS.register("rose_mushroom_omelette",
            () -> new LeftoverFoodItem(ModCreativeModeTabs.props().stacksTo(1).food(ModFoodProperties.OMELETTE), ROSE_MUSHROOM_PARTIAL));
    // Full jelly -> half jelly
    public static final RegistryObject<Item> ROSE_HALF_JELLY = FOODS.register("rose_half_jelly",
            () -> new Item(ModCreativeModeTabs.props().stacksTo(1).food(ModFoodProperties.JELLY)));
    public static final RegistryObject<Item> ROSE_FULL_JELLY = FOODS.register("rose_full_jelly",
            () -> new LeftoverFoodItem(ModCreativeModeTabs.props().stacksTo(1).food(ModFoodProperties.JELLY), ROSE_HALF_JELLY));

    // ---- Tools ----
    public static final RegistryObject<SwordItem> ROSE_GOLDEN_SWORD = ITEMS.register("rose_golden_sword",
            () -> new SwordItem(ModToolTiers.ROSE_GOLD, 4, -2.4F, ModCreativeModeTabs.props()));
    public static final RegistryObject<PickaxeItem> ROSE_GOLDEN_PICKAXE = ITEMS.register("rose_golden_pickaxe",
            () -> new PickaxeItem(ModToolTiers.ROSE_GOLD, 2, -2.8F, ModCreativeModeTabs.props()));
    public static final RegistryObject<ShovelItem> ROSE_GOLDEN_SHOVEL = ITEMS.register("rose_golden_shovel",
            () -> new ShovelItem(ModToolTiers.ROSE_GOLD, 2.5F, -3.0F, ModCreativeModeTabs.props()));
    public static final RegistryObject<AxeItem> ROSE_GOLDEN_AXE = ITEMS.register("rose_golden_axe",
            () -> new AxeItem(ModToolTiers.ROSE_GOLD, 7.0F, -3.1F, ModCreativeModeTabs.props()));
    public static final RegistryObject<HoeItem> ROSE_GOLDEN_HOE = ITEMS.register("rose_golden_hoe",
            () -> new HoeItem(ModToolTiers.ROSE_GOLD, -1, -1.0F, ModCreativeModeTabs.props()) {});

    // ---- Armor ----
    public static final RegistryObject<ArmorItem> ROSE_GOLDEN_HELMET = armor("rose_golden_helmet", EquipmentSlot.HEAD);
    public static final RegistryObject<ArmorItem> ROSE_GOLDEN_CHESTPLATE = armor("rose_golden_chestplate", EquipmentSlot.CHEST);
    public static final RegistryObject<ArmorItem> ROSE_GOLDEN_LEGGINGS = armor("rose_golden_leggings", EquipmentSlot.LEGS);
    public static final RegistryObject<ArmorItem> ROSE_GOLDEN_BOOTS = armor("rose_golden_boots", EquipmentSlot.FEET);

    // ---- Horse armor ----
    public static final RegistryObject<HorseArmorItem> ROSE_GOLDEN_HORSE_ARMOR = ITEMS.register("rose_golden_horse_armor",
            () -> new HorseArmorItem(10, "rose_gold", ModCreativeModeTabs.props().stacksTo(1)) {
                // vanilla looks for horse armor textures in the minecraft namespace, so point it at ours
                @Override public ResourceLocation getTexture() { return new ResourceLocation(rosegoldequipment.MOD_ID, "textures/entity/horse/armor/horse_armor_rose_gold.png"); }
            });

    private static RegistryObject<ArmorItem> armor(String name, EquipmentSlot type) {
        return ITEMS.register(name, () -> new ArmorItem(ModArmorMaterials.ROSE_GOLD, type, ModCreativeModeTabs.props()));
    }

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
        if (!RgeConfig.notHungry) {
            FOODS.register(eventBus);
        }
    }
}
