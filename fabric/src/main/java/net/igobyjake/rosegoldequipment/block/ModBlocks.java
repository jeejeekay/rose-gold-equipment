package net.igobyjake.rosegoldequipment.block;

import net.igobyjake.rosegoldequipment.rosegoldequipment;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.BlockItem;
import net.igobyjake.rosegoldequipment.item.ModItemGroups;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.TrapDoorBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.Material;

import java.util.function.Function;

public class ModBlocks {

    // Door/trapdoor: HEAVY_METAL, not METAL, because before 1.20 METAL doors can only be opened with redstone.
    public static final Block ROSE_GOLD_BLOCK = registerBlock("rose_gold_block",
            properties -> new Block(properties.strength(2f).requiresCorrectToolForDrops().sound(SoundType.COPPER)));
    public static final Block RAW_ROSE_GOLD_BLOCK = registerBlock("raw_rose_gold_block",
            properties -> new Block(properties.strength(2f).requiresCorrectToolForDrops().sound(SoundType.COPPER)));
    public static final Block ROSE_GOLD_DOOR = registerBlock("rose_gold_door",
            properties -> new DoorBlock(BlockBehaviour.Properties.of(Material.HEAVY_METAL).strength(2f).requiresCorrectToolForDrops().sound(SoundType.COPPER).noOcclusion()));
    public static final Block ROSE_GOLD_TRAPDOOR = registerBlock("rose_gold_trapdoor",
            properties -> new TrapDoorBlock(BlockBehaviour.Properties.of(Material.HEAVY_METAL).strength(2f).requiresCorrectToolForDrops().sound(SoundType.COPPER).noOcclusion()));

    private static Block registerBlock(String name, Function<BlockBehaviour.Properties, Block> function) {
        ResourceLocation id = new ResourceLocation(rosegoldequipment.MOD_ID, name);
        Block block = function.apply(BlockBehaviour.Properties.of(Material.METAL));
        Registry.register(Registry.ITEM, id, new BlockItem(block, ModItemGroups.props()));
        return Registry.register(Registry.BLOCK, id, block);
    }

    public static void registerModBlocks() {
        rosegoldequipment.LOGGER.info("Registering blocks for " + rosegoldequipment.MOD_ID);
    }
}
