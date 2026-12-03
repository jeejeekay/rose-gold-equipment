package net.igobyjake.rosegoldequipment.item;

import net.fabricmc.fabric.api.client.itemgroup.FabricItemGroupBuilder;
import net.igobyjake.rosegoldequipment.rosegoldequipment;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

// Before 1.19.3 an item sits in one creative tab, set in its Item.Properties: every rose gold item uses props().
public class ModItemGroups {
    public static final CreativeModeTab ROSE_GOLD_ITEMS_GROUP = FabricItemGroupBuilder.build(
            new ResourceLocation(rosegoldequipment.MOD_ID, "rose_gold_group"), () -> new ItemStack(ModItems.ROSE_GOLD_INGOT));

    public static Item.Properties props() {
        return new Item.Properties().tab(ROSE_GOLD_ITEMS_GROUP);
    }

    public static void registerItemGroups() {
        rosegoldequipment.LOGGER.info("Registering creative tab for " + rosegoldequipment.MOD_ID);
    }
}
