package net.igobyjake.rosegoldequipment.item;

import net.igobyjake.rosegoldequipment.config.RgeConfig;
import net.igobyjake.rosegoldequipment.util.ModTags;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.crafting.Ingredient;

public class ModArmorMaterials {
    public static final ArmorMaterial ROSE_GOLD = new ArmorMaterial() {
        /** Durability: x20 (x33 with rose_diamonds) times 11/16/15/13 for helmet/chestplate/leggings/boots. */
        @Override public int getDurabilityForType(ArmorItem.Type type) {
            int base = switch (type) {
                case HELMET -> 11;
                case CHESTPLATE -> 16;
                case LEGGINGS -> 15;
                case BOOTS -> 13;
            };
            return base * RgeConfig.armorDurabilityMultiplier();
        }
        /** 3/7/5/2 armor; diamond's 3/8/6/3 with the rose_diamonds setting. */
        @Override public int getDefenseForType(ArmorItem.Type type) {
            int[] points = RgeConfig.armorPoints();
            return switch (type) {
                case HELMET -> points[0];
                case CHESTPLATE -> points[1];
                case LEGGINGS -> points[2];
                case BOOTS -> points[3];
            };
        }
        @Override public int getEnchantmentValue() { return 45; }
        @Override public SoundEvent getEquipSound() { return SoundEvents.ARMOR_EQUIP_GOLD; }
        @Override public Ingredient getRepairIngredient() { return Ingredient.of(ModTags.Items.ROSE_GOLD_REPAIRABLE); }
        // Armor textures: assets/minecraft/textures/models/armor/rose_gold_layer_1.png / _layer_2.png
        // (vanilla can only look for armor textures in the minecraft namespace before 1.20.5)
        @Override public String getName() { return "rose_gold"; }
        @Override public float getToughness() { return RgeConfig.armorToughness(); }   // 0 (2 with rose_diamonds)
        @Override public float getKnockbackResistance() { return 0; }
    };
}
