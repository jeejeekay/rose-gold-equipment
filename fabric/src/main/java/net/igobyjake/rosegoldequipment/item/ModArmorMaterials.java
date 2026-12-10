package net.igobyjake.rosegoldequipment.item;

import net.igobyjake.rosegoldequipment.rosegoldequipment;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ArmorMaterial;

public class ModArmorMaterials {
    // Stats are in ArmorStats (same on NeoForge).
    public static final Holder<ArmorMaterial> ROSE_GOLD = Registry.registerForHolder(BuiltInRegistries.ARMOR_MATERIAL,
            ResourceLocation.fromNamespaceAndPath(rosegoldequipment.MOD_ID, "rose_gold"), ArmorStats.roseGold());
    public static final Holder<ArmorMaterial> ROSE_GOLD_BODY = Registry.registerForHolder(BuiltInRegistries.ARMOR_MATERIAL,
            ResourceLocation.fromNamespaceAndPath(rosegoldequipment.MOD_ID, "rose_gold_body"), ArmorStats.roseGoldBody());
}
