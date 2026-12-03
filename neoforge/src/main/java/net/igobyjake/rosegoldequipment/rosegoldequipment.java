package net.igobyjake.rosegoldequipment;

import net.igobyjake.rosegoldequipment.config.ModConfigs;
import com.mojang.logging.LogUtils;
import net.igobyjake.rosegoldequipment.block.ModBlocks;
import net.igobyjake.rosegoldequipment.item.ModCreativeModeTabs;
import net.igobyjake.rosegoldequipment.item.ModItems;
import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.world.item.CreativeModeTabs;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.event.AddPackFindersEvent;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.server.packs.PathPackResources;
import net.neoforged.fml.ModList;
import java.nio.file.Path;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.repository.Pack;
import net.minecraft.server.packs.repository.PackSource;
import org.slf4j.Logger;

// The value here should match an entry in the META-INF/neoforge.mods.toml file
@Mod(rosegoldequipment.MOD_ID)
public class rosegoldequipment {
    public static final String MOD_ID = "rosegoldequipment";
    public static final Logger LOGGER = LogUtils.getLogger();

    public rosegoldequipment(IEventBus modEventBus, ModContainer modContainer) {
        // Settings first: items read them when they are created.
        ModConfigs.register(modContainer);
        ModCreativeModeTabs.register(modEventBus);
        ModItems.register(modEventBus);
        ModBlocks.register(modEventBus);

        modEventBus.addListener(this::addCreative);

        // Optional resource pack shipped inside the jar (src/main/resources/resourcepacks/wooden_handles):
        // rose gold tools with normal brown wooden handles. Off by default; players turn it on in
        // Options -> Resource Packs.
        modEventBus.addListener(AddPackFindersEvent.class, rosegoldequipment::addWoodenHandlesPack);
    }

    private static void addWoodenHandlesPack(AddPackFindersEvent event) {
        if (event.getPackType() != PackType.CLIENT_RESOURCES) return;
        Path path = ModList.get().getModFileById(MOD_ID).getFile().findResource("resourcepacks/wooden_handles");
        Pack pack = Pack.readMetaAndCreate("builtin/" + MOD_ID + "_wooden_handles",
                Component.translatable("resourcepack.rosegoldequipment.wooden_handles"), false,
                new PathPackResources.PathResourcesSupplier(path, true), PackType.CLIENT_RESOURCES, Pack.Position.TOP, PackSource.BUILT_IN);
        if (pack != null) event.addRepositorySource(packs -> packs.accept(pack));
    }

    // Also list the basics in the vanilla tabs (same as the Fabric version).
    private void addCreative(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.INGREDIENTS) {
            event.accept(ModItems.ROSE_GOLD_INGOT);
            event.accept(ModItems.ROSE_GOLD_NUGGET);
            event.accept(ModItems.RAW_ROSE_GOLD);
        }
        if (event.getTabKey() == CreativeModeTabs.BUILDING_BLOCKS) {
            event.accept(ModBlocks.ROSE_GOLD_BLOCK);
            event.accept(ModBlocks.RAW_ROSE_GOLD_BLOCK);
        }
    }

    @Mod.EventBusSubscriber(modid = MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
    public static class ClientModEvents {
        @SubscribeEvent
        public static void onClientSetup(FMLClientSetupEvent event) {
            // Doors/trapdoors have see-through pixels. (From 26.1 on, Minecraft works this out by itself.)
            ItemBlockRenderTypes.setRenderLayer(ModBlocks.ROSE_GOLD_DOOR.get(), RenderType.cutout());
            ItemBlockRenderTypes.setRenderLayer(ModBlocks.ROSE_GOLD_TRAPDOOR.get(), RenderType.cutout());
        }
    }
}
