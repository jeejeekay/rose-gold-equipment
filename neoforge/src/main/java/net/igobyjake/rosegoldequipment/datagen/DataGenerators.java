package net.igobyjake.rosegoldequipment.datagen;

import net.igobyjake.rosegoldequipment.rosegoldequipment;
import net.igobyjake.rosegoldequipment.trim.ModTrimMaterials;
import net.minecraft.core.registries.Registries;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.data.event.GatherDataRegistryEntriesEvent;

// Runs when you use the "data" run configuration (./gradlew runData).
@EventBusSubscriber(modid = rosegoldequipment.MOD_ID)
public class DataGenerators {
    // 26.3: datapack registry entries (our trim material) are registered here
    // instead of through a DatapackBuiltinEntriesProvider.
    @SubscribeEvent
    public static void gatherDataRegistryEntries(GatherDataRegistryEntriesEvent event) {
        event.gatherFor(rosegoldequipment.MOD_ID)
                .add(Registries.TRIM_MATERIAL, ModTrimMaterials::bootstrap);
    }

    // GatherDataEvent.Client generates BOTH client assets and server data.
    // 26.4: the event gives each provider its output folder (and the registries, for the tag providers).
    @SubscribeEvent
    public static void gatherClientData(GatherDataEvent.Client event) {
        event.addProvider(ModBlockTagProvider::new);
        event.addProvider(ModItemTagProvider::new);
        event.addProvider(ModModelProvider::new);
    }
}
