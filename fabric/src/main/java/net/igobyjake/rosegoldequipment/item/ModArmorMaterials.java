package net.igobyjake.rosegoldequipment.item;

import net.igobyjake.rosegoldequipment.config.RgeConfig;
import net.igobyjake.rosegoldequipment.util.ModTags;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.crafting.Ingredient;

public class ModArmorMaterials {
    public static final ArmorMaterial ROSE_GOLD = new ArmorMaterial() {
        /** Durability: x20 (x33 with rose_diamonds) times 11/16/15/13 for helmet/chestplate/leggings/boots. */
        @Override public int getDurabilityForSlot(EquipmentSlot slot) {
            int base = switch (slot) {
                case HEAD -> 11;
                case CHEST -> 16;
                case LEGS -> 15;
                default -> 13;
            };
            return base * RgeConfig.armorDurabilityMultiplier();
        }
        /** 3/7/5/2 armor; diamond's 3/8/6/3 with the rose_diamonds setting. */
        @Override public int getDefenseForSlot(EquipmentSlot slot) {
            int[] points = RgeConfig.armorPoints();
            return switch (slot) {
                case HEAD -> points[0];
                case CHEST -> points[1];
                case LEGS -> points[2];
                default -> points[3];
            };
        }
        @Override public int getEnchantmentValue() { return 45; }
        @Override public SoundEvent getEquipSound() { return SoundEvents.ARMOR_EQUIP_GOLD; }
        @Override public Ingredient getRepairIngredient() { return Ingredient.of(ModTags.Items.ROSE_GOLD_REPAIRABLE); }
        // Armor textures: assets/minecraft/textures/models/armor/rose_gold_layer_1.png / _layer_2.png
        // (vanilla only looks for armor textures in the minecraft namespace before 1.20.5)
        @Override public String getName() { return "rose_gold"; }
        @Override public float getToughness() { return RgeConfig.armorToughness(); }   // 0 (2 with rose_diamonds)
        @Override public float getKnockbackResistance() { return 0; }
    };
}
