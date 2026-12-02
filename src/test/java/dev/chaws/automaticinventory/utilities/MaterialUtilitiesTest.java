package dev.chaws.automaticinventory.utilities;

import org.bukkit.Material;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;
import org.mockbukkit.mockbukkit.MockBukkit;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class MaterialUtilitiesTest {
	@BeforeAll
	static void setUp() {
		MockBukkit.mock();
	}

	@AfterAll
	static void tearDown() {
		MockBukkit.unmock();
	}

	@ParameterizedTest
	@EnumSource(value = Material.class, names = {
		"COPPER_CHEST", "EXPOSED_COPPER_CHEST", "WEATHERED_COPPER_CHEST", "OXIDIZED_COPPER_CHEST",
		"WAXED_COPPER_CHEST", "WAXED_EXPOSED_COPPER_CHEST", "WAXED_WEATHERED_COPPER_CHEST",
		"WAXED_OXIDIZED_COPPER_CHEST"
	})
	void copperChestsAreDepositTargetsAndPassable(Material material) {
		assertTrue(MaterialUtilities.isChest(material), material + " should be a deposit target");
		assertTrue(MaterialUtilities.isPassable(material), material + " should let the search pass");
	}

	@ParameterizedTest
	@EnumSource(value = Material.class, names = {"CHEST", "TRAPPED_CHEST", "BARREL", "RED_SHULKER_BOX"})
	void existingContainersStillCount(Material material) {
		assertTrue(MaterialUtilities.isChest(material));
	}

	@ParameterizedTest
	@EnumSource(value = Material.class, names = {"COPPER_BLOCK", "STONE", "HOPPER", "FURNACE"})
	void otherBlocksAreNotDepositTargets(Material material) {
		assertFalse(MaterialUtilities.isChest(material));
	}
}
