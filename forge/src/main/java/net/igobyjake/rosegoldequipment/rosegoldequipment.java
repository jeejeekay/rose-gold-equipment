package net.igobyjake.rosegoldequipment;

import com.mojang.logging.LogUtils;
import net.igobyjake.rosegoldequipment.block.ModBlocks;
import net.igobyjake.rosegoldequipment.config.ModConfigs;
import net.igobyjake.rosegoldequipment.item.ModCreativeModeTabs;
import net.igobyjake.rosegoldequipment.item.ModItems;
import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.network.chat.Component;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.PathPackResources;
import net.minecraft.server.packs.repository.Pack;
import net.minecraft.server.packs.repository.PackSource;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.event.AddPackFindersEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;

import java.nio.file.Path;

// The value here should match an entry in the META-INF/mods.toml file
@Mod(rosegoldequipment.MOD_ID)
public class rosegoldequipment {
    public static final String MOD_ID = "rosegoldequipment";
    public static final Logger LOGGER = LogUtils.getLogger();

    public rosegoldequipment() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();
        // Settings first: items read them when they are created.
        ModConfigs.register();
        ModCreativeModeTabs.register(modEventBus);
        ModItems.register(modEventBus);
        ModBlocks.register(modEventBus);

        // Optional resource pack shipped inside the jar (src/main/resources/resourcepacks/wooden_handles):
        // rose gold tools with normal brown wooden handles. Off by default; players turn it on in
        // Options -> Resource Packs.
        modEventBus.addListener(rosegoldequipment::addWoodenHandlesPack);
    }

    private static void addWoodenHandlesPack(AddPackFindersEvent event) {
        if (event.getPackType() != PackType.CLIENT_RESOURCES) return;
        Path path = ModList.get().getModFileById(MOD_ID).getFile().findResource("resourcepacks/wooden_handles");
        Pack pack = Pack.readMetaAndCreate("builtin/" + MOD_ID + "_wooden_handles",
                Component.translatable("resourcepack.rosegoldequipment.wooden_handles"), false,
                id -> new PathPackResources(id, path, true), PackType.CLIENT_RESOURCES, Pack.Position.TOP, PackSource.BUILT_IN);
        if (pack != null) event.addRepositorySource(packs -> packs.accept(pack));
    }

    @Mod.EventBusSubscriber(modid = MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
    public static class ClientModEvents {
        @SubscribeEvent
        public static void onClientSetup(FMLClientSetupEvent event) {
            // Doors/trapdoors have see-through pixels.
            ItemBlockRenderTypes.setRenderLayer(ModBlocks.ROSE_GOLD_DOOR.get(), RenderType.cutout());
            ItemBlockRenderTypes.setRenderLayer(ModBlocks.ROSE_GOLD_TRAPDOOR.get(), RenderType.cutout());
        }
    }
}
