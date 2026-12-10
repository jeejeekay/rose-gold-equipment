package net.igobyjake.rosegoldequipment.item;

import net.igobyjake.rosegoldequipment.rosegoldequipment;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.ArmorMaterial;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModArmorMaterials {
    public static final DeferredRegister<ArmorMaterial> ARMOR_MATERIALS = DeferredRegister.create(Registries.ARMOR_MATERIAL, rosegoldequipment.MOD_ID);

    // Stats are in ArmorStats (same on Fabric).
    public static final DeferredHolder<ArmorMaterial, ArmorMaterial> ROSE_GOLD = ARMOR_MATERIALS.register("rose_gold", ArmorStats::roseGold);
    public static final DeferredHolder<ArmorMaterial, ArmorMaterial> ROSE_GOLD_BODY = ARMOR_MATERIALS.register("rose_gold_body", ArmorStats::roseGoldBody);

    public static void register(IEventBus eventBus) {
        ARMOR_MATERIALS.register(eventBus);
    }
}
