package net.igobyjake.rosegoldequipment.item;

import net.igobyjake.rosegoldequipment.config.RgeConfig;
import net.igobyjake.rosegoldequipment.rosegoldequipment;
import net.igobyjake.rosegoldequipment.util.ModTags;
import net.minecraft.Util;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.crafting.Ingredient;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

/** The rose gold armor material (registered by ModArmorMaterials). Textures: textures/models/armor/rose_gold_layer_1/2.png */
public class ArmorStats {
    public static ArmorMaterial roseGold() {
        return new ArmorMaterial(Util.make(new EnumMap<>(ArmorItem.Type.class), attribute -> {
                    // 3/7/5/2 armor; diamond's 3/8/6/3 with the rose_diamonds setting
                    int[] points = RgeConfig.armorPoints();
                    attribute.put(ArmorItem.Type.HELMET, points[0]);
                    attribute.put(ArmorItem.Type.CHESTPLATE, points[1]);
                    attribute.put(ArmorItem.Type.LEGGINGS, points[2]);
                    attribute.put(ArmorItem.Type.BOOTS, points[3]);
                    attribute.put(ArmorItem.Type.BODY, points[4]);
                }), 45, SoundEvents.ARMOR_EQUIP_GOLD, () -> Ingredient.of(ModTags.Items.ROSE_GOLD_REPAIRABLE),
                List.of(new ArmorMaterial.Layer(ResourceLocation.fromNamespaceAndPath(rosegoldequipment.MOD_ID, "rose_gold"))),
                RgeConfig.armorToughness(), 0);   // toughness 0 (2 with rose_diamonds)
    }

    /** Durability: x20 (x33 with rose_diamonds) times 11/16/15/13 for helmet/chestplate/leggings/boots. */
    public static int durability(ArmorItem.Type type) {
        return type.getDurability(RgeConfig.armorDurabilityMultiplier());
    }

    /** Horse armor: 10 armor, no toughness (rose_diamonds doesn't change it). Texture: textures/entity/horse/armor/horse_armor_rose_gold_body.png */
    public static ArmorMaterial roseGoldBody() {
        return new ArmorMaterial(Map.of(ArmorItem.Type.BODY, 10), 45, SoundEvents.ARMOR_EQUIP_GOLD,
                () -> Ingredient.of(ModTags.Items.ROSE_GOLD_REPAIRABLE), List.of(), 0, 0);
    }
}
