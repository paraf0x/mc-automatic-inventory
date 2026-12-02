package dev.chaws.automaticinventory.tasks;

import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.Damageable;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.mockbukkit.mockbukkit.MockBukkit;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class StackComparatorTest {
	@BeforeAll
	static void setUp() {
		MockBukkit.mock();
	}

	@AfterAll
	static void tearDown() {
		MockBukkit.unmock();
	}

	private static ItemStack sword(int damage) {
		var sword = new ItemStack(Material.IRON_SWORD);
		var meta = (Damageable) sword.getItemMeta();
		meta.setDamage(damage);
		sword.setItemMeta(meta);
		return sword;
	}

	@Test
	void sameTypeSortsByDamageHighestFirst() {
		var items = new ArrayList<>(List.of(sword(5), sword(100), sword(0)));
		items.sort(new InventorySorter.StackComparator());
		assertEquals(List.of(100, 5, 0), items.stream().map(i -> ((Damageable) i.getItemMeta()).getDamage()).toList());
	}

	@Test
	void sameTypeAndDamageSortsByAmountLargestFirst() {
		var items = new ArrayList<>(List.of(new ItemStack(Material.DIRT, 3), new ItemStack(Material.DIRT, 64)));
		items.sort(new InventorySorter.StackComparator());
		assertEquals(List.of(64, 3), items.stream().map(ItemStack::getAmount).toList());
	}
}
