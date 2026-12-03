package net.igobyjake.rosegoldequipment.item;

import net.igobyjake.rosegoldequipment.config.RgeConfig;
import net.igobyjake.rosegoldequipment.util.ModTags;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.block.Block;

public class ModToolTiers {
    // durability 466 (1561 with the rose_diamonds setting), mining speed 10, +1 attack, enchantability 45
    public static final Tier ROSE_GOLD = new Tier() {
        @Override public int getUses() { return RgeConfig.toolDurability(); }
        @Override public float getSpeed() { return 10.0f; }
        @Override public float getAttackDamageBonus() { return 1.0f + RgeConfig.bonusAttackDamage(); }
        @Override public TagKey<Block> getIncorrectBlocksForDrops() { return ModTags.Blocks.INCORRECT_FOR_ROSE_GOLD_TOOL; }
        @Override public int getEnchantmentValue() { return 45; }
        @Override public Ingredient getRepairIngredient() { return Ingredient.of(ModTags.Items.ROSE_GOLD_REPAIRABLE); }
    };
}
