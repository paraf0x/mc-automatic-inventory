package dev.chaws.automaticinventory.utilities;

import net.kyori.adventure.text.Component;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.Damageable;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.mockbukkit.mockbukkit.MockBukkit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

class ItemUtilitiesTest {
	@BeforeAll
	static void setUp() {
		MockBukkit.mock();
	}

	@AfterAll
	static void tearDown() {
		MockBukkit.unmock();
	}

	@Test
	void stackableSignatureKeepsTheOldShape() {
		// 4.4.0 and earlier produced "<TYPE>.0" for every undamaged stackable item.
		assertEquals("COBBLESTONE.0", ItemUtilities.getSignature(new ItemStack(Material.COBBLESTONE, 12)));
		assertEquals("RED_WOOL.0", ItemUtilities.getSignature(new ItemStack(Material.RED_WOOL)));
	}

	@Test
	void unstackableSignatureHasNoDamagePart() {
		assertEquals("DIAMOND_SWORD", ItemUtilities.getSignature(new ItemStack(Material.DIAMOND_SWORD)));
	}

	@Test
	void namedItemsDifferFromPlainOnes() {
		var named = new ItemStack(Material.COBBLESTONE);
		var meta = named.getItemMeta();
		meta.displayName(Component.text("Keep"));
		named.setItemMeta(meta);
		assertNotEquals(ItemUtilities.getSignature(new ItemStack(Material.COBBLESTONE)), ItemUtilities.getSignature(named));
	}

	@Test
	void damageReadsTheItemMeta() {
		assertEquals(0, ItemUtilities.damage(new ItemStack(Material.DIAMOND_SWORD)));
		var sword = new ItemStack(Material.DIAMOND_SWORD);
		var meta = (Damageable) sword.getItemMeta();
		meta.setDamage(40);
		sword.setItemMeta(meta);
		assertEquals(40, ItemUtilities.damage(sword));
	}
}
