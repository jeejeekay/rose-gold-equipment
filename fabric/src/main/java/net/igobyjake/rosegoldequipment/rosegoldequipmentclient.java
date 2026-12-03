package net.igobyjake.rosegoldequipment;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.igobyjake.rosegoldequipment.block.ModBlocks;
import net.minecraft.client.renderer.RenderType;

public class rosegoldequipmentclient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        // Doors/trapdoors have see-through pixels. (From 26.1 on, Minecraft works this out by itself.)
        BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.ROSE_GOLD_DOOR, RenderType.cutout());
        BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.ROSE_GOLD_TRAPDOOR, RenderType.cutout());
    }
}
