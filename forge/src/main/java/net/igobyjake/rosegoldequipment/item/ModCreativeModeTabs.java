package net.igobyjake.rosegoldequipment.item;

import net.igobyjake.rosegoldequipment.block.ModBlocks;
import net.igobyjake.rosegoldequipment.config.RgeConfig;
import net.igobyjake.rosegoldequipment.rosegoldequipment;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.CreativeModeTabEvent;
import net.minecraftforge.eventbus.api.IEventBus;

public class ModCreativeModeTabs {
    private static void registerTab(CreativeModeTabEvent.Register event) {
        event.registerCreativeModeTab(new ResourceLocation(rosegoldequipment.MOD_ID, "rose_gold_items_tab"), builder -> builder
                .icon(() -> new ItemStack(ModItems.ROSE_GOLD_INGOT.get()))
                .title(Component.translatable("itemgroup.rosegoldequipment.rose_gold_group"))
                .displayItems((parameters, output) -> {
                        output.accept(ModItems.ROSE_GOLD_INGOT.get());
                        output.accept(ModItems.ROSE_GOLD_NUGGET.get());
                        output.accept(ModItems.RAW_ROSE_GOLD.get());
                        if (!RgeConfig.notHungry) {   // the not_hungry setting leaves the foods out
                            output.accept(ModItems.ROSE_GILDED_BEETROOT.get());
                            output.accept(ModItems.ROSE_GILDED_COOKIE.get());
                            output.accept(ModItems.ROSE_GILDED_MUSHROOM.get());
                            output.accept(ModItems.ROSEY_BEETROOT_STEW.get());
                            output.accept(ModItems.ROSE_MUSHROOM_OMELETTE.get());
                            output.accept(ModItems.ROSE_FULL_JELLY.get());
                        }
                        output.accept(ModItems.ROSE_GOLDEN_SWORD.get());
                        output.accept(ModItems.ROSE_GOLDEN_PICKAXE.get());
                        output.accept(ModItems.ROSE_GOLDEN_SHOVEL.get());
                        output.accept(ModItems.ROSE_GOLDEN_AXE.get());
                        output.accept(ModItems.ROSE_GOLDEN_HOE.get());
                        output.accept(ModItems.ROSE_GOLDEN_HELMET.get());
                        output.accept(ModItems.ROSE_GOLDEN_CHESTPLATE.get());
                        output.accept(ModItems.ROSE_GOLDEN_LEGGINGS.get());
                        output.accept(ModItems.ROSE_GOLDEN_BOOTS.get());
                        output.accept(ModItems.ROSE_GOLDEN_HORSE_ARMOR.get());
                        output.accept(ModBlocks.ROSE_GOLD_BLOCK.get());
                        output.accept(ModBlocks.RAW_ROSE_GOLD_BLOCK.get());
                        output.accept(ModBlocks.ROSE_GOLD_DOOR.get());
                        output.accept(ModBlocks.ROSE_GOLD_TRAPDOOR.get());
                }));
    }

    // Also list the basics in the vanilla tabs (same as the Fabric version).
    private static void addToVanillaTabs(CreativeModeTabEvent.BuildContents event) {
        if (event.getTab() == CreativeModeTabs.INGREDIENTS) {
            event.accept(ModItems.ROSE_GOLD_INGOT);
            event.accept(ModItems.ROSE_GOLD_NUGGET);
            event.accept(ModItems.RAW_ROSE_GOLD);
        }
        if (event.getTab() == CreativeModeTabs.BUILDING_BLOCKS) {
            event.accept(ModBlocks.ROSE_GOLD_BLOCK);
            event.accept(ModBlocks.RAW_ROSE_GOLD_BLOCK);
        }
    }

    public static void register(IEventBus eventBus) {
        eventBus.addListener(ModCreativeModeTabs::registerTab);
        eventBus.addListener(ModCreativeModeTabs::addToVanillaTabs);
    }
}
