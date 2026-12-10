package net.igobyjake.rosegoldequipment.item;

import net.igobyjake.rosegoldequipment.config.RgeConfig;
import net.igobyjake.rosegoldequipment.rosegoldequipment;
import net.igobyjake.rosegoldequipment.util.ModTags;
import net.minecraft.core.Registry;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Util;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraft.world.item.equipment.EquipmentAsset;

import java.util.EnumMap;
import java.util.Map;

public class ModArmorMaterials {
    public static final ResourceKey<? extends Registry<EquipmentAsset>> ROOT_ID = ResourceKey.createRegistryKey(Identifier.withDefaultNamespace("equipment_asset"));
    public static final ResourceKey<EquipmentAsset> ROSE_GOLD = ResourceKey.create(ROOT_ID, Identifier.fromNamespaceAndPath(rosegoldequipment.MOD_ID, "rose_gold"));

    public static final ArmorMaterial ROSE_GOLD_ARMOR_MATERIAL = new ArmorMaterial(RgeConfig.armorDurabilityMultiplier(),   // 20 (33 with rose_diamonds)
           
            Util.make(new EnumMap<>(ArmorType.class), attribute -> {
                // 3/7/5/2 armor; diamond's 3/8/6/3 with the rose_diamonds setting
                int[] points = RgeConfig.armorPoints();
                attribute.put(ArmorType.HELMET, points[0]);
                attribute.put(ArmorType.CHESTPLATE, points[1]);
                attribute.put(ArmorType.LEGGINGS, points[2]);
                attribute.put(ArmorType.BOOTS, points[3]);
                attribute.put(ArmorType.BODY, points[4]);
            }), 45, SoundEvents.ARMOR_EQUIP_GOLD,
            RgeConfig.armorToughness(), 0, ModTags.Items.ROSE_GOLD_REPAIRABLE, ROSE_GOLD);   // toughness 0 (2 with rose_diamonds)

    // Horse and nautilus armor: 10 armor, no toughness (rose_diamonds doesn't change these).
    // Same textures as the rest (equipment/rose_gold.json: horse_body and nautilus_body layers).
    public static final ArmorMaterial ROSE_GOLD_BODY_ARMOR_MATERIAL = new ArmorMaterial(RgeConfig.armorDurabilityMultiplier(),
            Map.of(ArmorType.BODY, 10), 45, SoundEvents.ARMOR_EQUIP_GOLD, 0, 0, ModTags.Items.ROSE_GOLD_REPAIRABLE, ROSE_GOLD);
}
