package net.igobyjake.rosegoldequipment.gametest;

import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.TextColor;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.core.Holder;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.crafting.SmithingRecipeInput;
import net.minecraft.world.item.equipment.trim.TrimMaterial;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;

import java.util.List;

/**
 * The automated version of docs/TESTING.md.
 *
 * Only uses vanilla classes and looks our items up by name, so this exact file
 * works on both Fabric and NeoForge. Each public method is one GameTest; the
 * loader-specific files (RoseGoldGameTests) just hook them up.
 */
public final class RoseGoldChecks {
    private static final String MOD = "rosegoldequipment";
    private static final String[] ARMOR = {"helmet", "chestplate", "leggings", "boots"};

    private RoseGoldChecks() {}

    // Before 1.21.11 the GameTest messages are Components.
    static void check(GameTestHelper h, boolean condition, String message) {
        h.assertTrue(condition, Component.literal(message));
    }

    static Item item(String name) {
        Item item = BuiltInRegistries.ITEM.getValue(ResourceLocation.fromNamespaceAndPath(MOD, name));
        if (item == null || item == Items.AIR) throw new IllegalStateException("missing item " + MOD + ":" + name);
        return item;
    }

    static Block block(String name) {
        Block block = BuiltInRegistries.BLOCK.getValue(ResourceLocation.fromNamespaceAndPath(MOD, name));
        if (block == null || block == Blocks.AIR) throw new IllegalStateException("missing block " + MOD + ":" + name);
        return block;
    }

    // ---------------------------------------------------------------- trims

    /** The trim material is registered and its tooltip text is light rose gold. */
    public static void trimMaterial(GameTestHelper h) {
        ResourceKey<TrimMaterial> key = ResourceKey.create(Registries.TRIM_MATERIAL, ResourceLocation.fromNamespaceAndPath(MOD, "rose_gold"));
        var material = h.getLevel().registryAccess().lookupOrThrow(Registries.TRIM_MATERIAL).get(key);
        check(h, material.isPresent(), "trim material rosegoldequipment:rose_gold is not registered");
        TextColor color = material.get().value().description().getStyle().getColor();
        check(h, color != null && color.getValue() == 0xFFBBB6, "trim text colour should be #FFBBB6 but is " + color);
        h.succeed();
    }

    /** Rose gold works in the smithing table on rose gold AND vanilla armor (incl. leather, turtle). */
    public static void trimSmithing(GameTestHelper h) {
        ItemStack ingot = new ItemStack(item("rose_gold_ingot"));
        check(h, ingot.has(DataComponents.PROVIDES_TRIM_MATERIAL), "rose gold ingot does not provide a trim material");
        check(h, ingot.is(ItemTags.TRIM_MATERIALS), "rose gold ingot is not in #minecraft:trim_materials");

        ItemStack template = new ItemStack(Items.COAST_ARMOR_TRIM_SMITHING_TEMPLATE);
        List<Item> armors = List.of(item("rose_golden_helmet"), item("rose_golden_chestplate"), item("rose_golden_leggings"),
                item("rose_golden_boots"), Items.IRON_CHESTPLATE, Items.GOLDEN_HELMET, Items.DIAMOND_LEGGINGS,
                Items.NETHERITE_BOOTS, Items.CHAINMAIL_HELMET, Items.LEATHER_CHESTPLATE, Items.TURTLE_HELMET);
        for (Item armor : armors) {
            boolean matches = h.getLevel().recipeAccess().getRecipeFor(RecipeType.SMITHING,
                    new SmithingRecipeInput(template, new ItemStack(armor), ingot), h.getLevel(),
                    (ResourceKey<Recipe<?>>) null).isPresent();
            check(h, matches, "no smithing trim recipe for " + armor + " + rose gold ingot");
        }
        // Vanilla materials still trim rose gold armor.
        boolean diamondOnRoseGold = h.getLevel().recipeAccess().getRecipeFor(RecipeType.SMITHING,
                new SmithingRecipeInput(template, new ItemStack(item("rose_golden_chestplate")), new ItemStack(Items.DIAMOND)),
                h.getLevel(), (ResourceKey<Recipe<?>>) null).isPresent();
        check(h, diamondOnRoseGold, "rose gold chestplate can't be trimmed with diamond");
        h.succeed();
    }

    // ---------------------------------------------------------------- armor

    // ---------------------------------------------------------------- tools

    // ---------------------------------------------------------------- blocks

    /** Each block drops itself with an iron pickaxe, nothing with a stone one; the door drops exactly one. */
    public static void blockDrops(GameTestHelper h) {
        ItemStack iron = new ItemStack(Items.IRON_PICKAXE);
        ItemStack stone = new ItemStack(Items.STONE_PICKAXE);
        BlockPos pos = h.absolutePos(BlockPos.ZERO);   // loot tables don't need the block to be placed
        for (String name : new String[]{"rose_gold_block", "raw_rose_gold_block", "rose_gold_trapdoor"}) {
            Block block = block(name);
            BlockState state = block.defaultBlockState();
            check(h, iron.isCorrectToolForDrops(state), name + ": iron pickaxe is not the correct tool");
            List<ItemStack> drops = Block.getDrops(state, h.getLevel(), pos, null, null, iron);
            check(h, drops.size() == 1 && drops.get(0).is(block.asItem()), name + " should drop itself, dropped " + drops);
            if (!name.contains("trapdoor")) {
                h.assertFalse(stone.isCorrectToolForDrops(state), name + " should need an iron pickaxe");
            }
        }
        Block door = block("rose_gold_door");
        BlockState lower = door.defaultBlockState().setValue(DoorBlock.HALF, DoubleBlockHalf.LOWER);
        BlockState upper = door.defaultBlockState().setValue(DoorBlock.HALF, DoubleBlockHalf.UPPER);
        check(h, iron.isCorrectToolForDrops(lower), "door: iron pickaxe is not the correct tool");
        List<ItemStack> lowerDrops = Block.getDrops(lower, h.getLevel(), pos, null, null, iron);
        List<ItemStack> upperDrops = Block.getDrops(upper, h.getLevel(), pos.above(), null, null, iron);
        check(h, lowerDrops.size() == 1 && lowerDrops.get(0).getCount() == 1, "door bottom should drop 1 door, dropped " + lowerDrops);
        check(h, upperDrops.isEmpty(), "door top should drop nothing, dropped " + upperDrops);
        h.succeed();
    }

    // ---------------------------------------------------------------- foods

    private static ItemStack eat(GameTestHelper h, Player player, String food) {
        ItemStack stack = new ItemStack(item(food));
        FoodProperties props = stack.get(DataComponents.FOOD);
        check(h, props != null && props.canAlwaysEat(), food + " should be edible even when full");
        return stack.finishUsingItem(h.getLevel(), player);
    }

    private static void effect(GameTestHelper h, Player player, Holder<MobEffect> effect, int amplifier, String food) {
        MobEffectInstance inst = player.getEffect(effect);
        check(h, inst != null && inst.getAmplifier() == amplifier,
                food + " should give " + effect.getRegisteredName() + " level " + (amplifier + 1) + ", got " + inst);
    }

    /** Every food: right effects, right leftover item. */
    public static void foods(GameTestHelper h) {
        if (net.igobyjake.rosegoldequipment.config.RgeConfig.notHungry) {
            // not_hungry on: the food items don't exist.
            for (String food : new String[]{"rose_gilded_beetroot", "rosey_beetroot_stew", "rose_gilded_cookie", "rose_gilded_mushroom",
                    "rose_mushroom_omelette", "rose_mushroom_partial", "rose_mushroom_crumbs", "rose_full_jelly", "rose_half_jelly"}) {
                check(h, !BuiltInRegistries.ITEM.containsKey(ResourceLocation.fromNamespaceAndPath(MOD, food)), "not_hungry is on but " + food + " exists");
            }
            h.succeed();
            return;
        }
        Player p = h.makeMockPlayer(GameType.SURVIVAL);
        ItemStack left;

        eat(h, p, "rose_gilded_beetroot");
        effect(h, p, MobEffects.STRENGTH, 0, "rose_gilded_beetroot");
        p.removeAllEffects();

        left = eat(h, p, "rosey_beetroot_stew");
        effect(h, p, MobEffects.STRENGTH, 1, "rosey_beetroot_stew");
        effect(h, p, MobEffects.HASTE, 1, "rosey_beetroot_stew");
        effect(h, p, MobEffects.REGENERATION, 1, "rosey_beetroot_stew");
        check(h, left.is(Items.BOWL), "stew should leave a bowl, left " + left);
        p.removeAllEffects();

        left = eat(h, p, "rose_mushroom_omelette");
        effect(h, p, MobEffects.HASTE, 1, "rose_mushroom_omelette");
        check(h, left.is(item("rose_mushroom_partial")), "omelette should leave a partial omelette, left " + left);
        left = eat(h, p, "rose_mushroom_partial");
        check(h, left.is(item("rose_mushroom_crumbs")), "partial should leave crumbs, left " + left);
        left = eat(h, p, "rose_mushroom_crumbs");
        check(h, left.is(Items.BOWL), "crumbs should leave a bowl, left " + left);
        p.removeAllEffects();

        left = eat(h, p, "rose_full_jelly");
        effect(h, p, MobEffects.SPEED, 1, "rose_full_jelly");
        check(h, left.is(item("rose_half_jelly")), "full jelly should leave half jelly, left " + left);
        p.removeAllEffects();

        eat(h, p, "rose_gilded_cookie");
        effect(h, p, MobEffects.SPEED, 0, "rose_gilded_cookie");
        eat(h, p, "rose_gilded_mushroom");
        eat(h, p, "rose_half_jelly");
        h.succeed();
    }

    // ---------------------------------------------------------------- dev tools

}
