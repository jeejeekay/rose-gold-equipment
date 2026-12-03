package net.igobyjake.rosegoldequipment.block;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.igobyjake.rosegoldequipment.rosegoldequipment;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.TrapDoorBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;

import java.util.function.Function;

public class ModBlocks {
    // Copper doors (and their sounds) are 1.20.3+, so the door gets its own set: opens by hand, metal sounds.
    public static final BlockSetType ROSE_GOLD_SET = BlockSetType.register(new BlockSetType("rosegoldequipment_rose_gold", true, SoundType.COPPER,
            SoundEvents.IRON_DOOR_CLOSE, SoundEvents.IRON_DOOR_OPEN, SoundEvents.IRON_TRAPDOOR_CLOSE, SoundEvents.IRON_TRAPDOOR_OPEN,
            SoundEvents.METAL_PRESSURE_PLATE_CLICK_OFF, SoundEvents.METAL_PRESSURE_PLATE_CLICK_ON,
            SoundEvents.STONE_BUTTON_CLICK_OFF, SoundEvents.STONE_BUTTON_CLICK_ON));

    public static final Block ROSE_GOLD_BLOCK = registerBlock("rose_gold_block",
            properties -> new Block(properties.strength(2f).requiresCorrectToolForDrops().sound(SoundType.COPPER)));
    public static final Block RAW_ROSE_GOLD_BLOCK = registerBlock("raw_rose_gold_block",
            properties -> new Block(properties.strength(2f).requiresCorrectToolForDrops().sound(SoundType.COPPER)));
    public static final Block ROSE_GOLD_DOOR = registerBlock("rose_gold_door",
            properties -> new DoorBlock(properties.strength(2f).requiresCorrectToolForDrops().noOcclusion(), ROSE_GOLD_SET));
    public static final Block ROSE_GOLD_TRAPDOOR = registerBlock("rose_gold_trapdoor",
            properties -> new TrapDoorBlock(properties.strength(2f).requiresCorrectToolForDrops().noOcclusion(), ROSE_GOLD_SET));

    private static Block registerBlock(String name, Function<BlockBehaviour.Properties, Block> function) {
        ResourceLocation id = new ResourceLocation(rosegoldequipment.MOD_ID, name);
        Block block = function.apply(BlockBehaviour.Properties.of());
        Registry.register(BuiltInRegistries.ITEM, id, new BlockItem(block, new Item.Properties()));
        return Registry.register(BuiltInRegistries.BLOCK, id, block);
    }

    public static void registerModBlocks() {
        rosegoldequipment.LOGGER.info("Registering blocks for " + rosegoldequipment.MOD_ID);
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.BUILDING_BLOCKS).register(entries -> {
            entries.accept(ROSE_GOLD_BLOCK);
            entries.accept(RAW_ROSE_GOLD_BLOCK);
        });
    }
}
