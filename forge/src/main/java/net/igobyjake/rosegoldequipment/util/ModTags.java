package net.igobyjake.rosegoldequipment.util;

import net.igobyjake.rosegoldequipment.rosegoldequipment;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public class ModTags {
    public static class Blocks {
        /** Blocks rose gold tools can NOT mine (same as iron: anything needing diamond or better). Used from 1.20.5 on. */
        public static final TagKey<Block> INCORRECT_FOR_ROSE_GOLD_TOOL = TagKey.create(Registries.BLOCK, new ResourceLocation(rosegoldequipment.MOD_ID, "incorrect_for_rose_gold_tool"));
    }

    public static class Items {
        /** Items that repair rose gold tools and armor in an anvil. */
        public static final TagKey<Item> ROSE_GOLD_REPAIRABLE = TagKey.create(Registries.ITEM, new ResourceLocation(rosegoldequipment.MOD_ID, "rose_gold_repairable"));
    }
}
