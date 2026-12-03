package net.igobyjake.rosegoldequipment.trim;

import net.igobyjake.rosegoldequipment.rosegoldequipment;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.equipment.trim.TrimMaterial;

// The rose gold trim material: data/rosegoldequipment/trim_material/rose_gold.json (text colour #FFBBB6).
public class ModTrimMaterials {
    public static final ResourceKey<TrimMaterial> ROSE_GOLD =
            ResourceKey.create(Registries.TRIM_MATERIAL, ResourceLocation.fromNamespaceAndPath(rosegoldequipment.MOD_ID, "rose_gold"));
}
