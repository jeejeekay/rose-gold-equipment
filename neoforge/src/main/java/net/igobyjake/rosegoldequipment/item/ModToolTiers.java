package net.igobyjake.rosegoldequipment.item;

import net.igobyjake.rosegoldequipment.config.RgeConfig;
import net.igobyjake.rosegoldequipment.util.ModTags;
import net.minecraft.world.item.ToolMaterial;

public class ModToolTiers {
    public static final ToolMaterial ROSE_GOLD = new ToolMaterial(ModTags.Blocks.INCORRECT_FOR_ROSE_GOLD_TOOL,
            RgeConfig.toolDurability(), 10.0f, 1.0f + RgeConfig.bonusAttackDamage(), 45, ModTags.Items.ROSE_GOLD_REPAIRABLE);
}
