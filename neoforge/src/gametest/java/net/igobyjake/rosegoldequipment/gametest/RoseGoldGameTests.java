package net.igobyjake.rosegoldequipment.gametest;

import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.neoforged.neoforge.gametest.GameTestHolder;
import net.neoforged.neoforge.gametest.PrefixGameTestTemplate;

// NeoForge finds this class through @GameTestHolder. Each test runs in an empty 1x1x1 structure
// (src/gametest/resources/data/rosegoldequipment/structure/empty.nbt). Run with ./gradlew runGameTestServer.
// The checks themselves are in RoseGoldChecks.
@GameTestHolder("rosegoldequipment")
@PrefixGameTestTemplate(false)
public class RoseGoldGameTests {
    @GameTest(template = "empty")
    public static void trimMaterial(GameTestHelper helper) { RoseGoldChecks.trimMaterial(helper); }

    @GameTest(template = "empty")
    public static void trimSmithing(GameTestHelper helper) { RoseGoldChecks.trimSmithing(helper); }

    @GameTest(template = "empty")
    public static void blockDrops(GameTestHelper helper) { RoseGoldChecks.blockDrops(helper); }

    @GameTest(template = "empty")
    public static void foods(GameTestHelper helper) { RoseGoldChecks.foods(helper); }

}
