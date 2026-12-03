package net.igobyjake.rosegoldequipment.item;

import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

// Before 1.19.3 an item sits in one creative tab, set in its Item.Properties: every rose gold item uses props().
public class ModCreativeModeTabs {
    public static final CreativeModeTab ROSE_GOLD_ITEMS_TAB = new CreativeModeTab("rosegoldequipment.rose_gold_group") {
        @Override
        public ItemStack makeIcon() {
            return new ItemStack(ModItems.ROSE_GOLD_INGOT.get());
        }
    };

    public static Item.Properties props() {
        return new Item.Properties().tab(ROSE_GOLD_ITEMS_TAB);
    }
}
