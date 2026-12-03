package net.igobyjake.rosegoldequipment.gametest;

import net.fabricmc.fabric.api.gametest.v1.FabricGameTest;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;

// Fabric runs every @GameTest method listed through the "fabric-gametest" entrypoint
// (src/gametest/resources/fabric.mod.json). The checks themselves are in RoseGoldChecks.
public class RoseGoldGameTests implements FabricGameTest {
    @GameTest(template = EMPTY_STRUCTURE)
    public void trimMaterial(GameTestHelper helper) { RoseGoldChecks.trimMaterial(helper); }

    @GameTest(template = EMPTY_STRUCTURE)
    public void trimSmithing(GameTestHelper helper) { RoseGoldChecks.trimSmithing(helper); }

    @GameTest(template = EMPTY_STRUCTURE)
    public void blockDrops(GameTestHelper helper) { RoseGoldChecks.blockDrops(helper); }

    @GameTest(template = EMPTY_STRUCTURE)
    public void foods(GameTestHelper helper) { RoseGoldChecks.foods(helper); }

}
