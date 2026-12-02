package dev.chaws.automaticinventory.integrations;

import org.bukkit.Location;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockbukkit.mockbukkit.MockBukkit;
import org.mockbukkit.mockbukkit.ServerMock;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;

class ContainerLogTest {
	private ServerMock server;

	@BeforeEach
	void setUp() {
		server = MockBukkit.mock();
	}

	@AfterEach
	void tearDown() {
		ContainerLog.setSinkForTests(null);
		MockBukkit.unmock();
	}

	@Test
	void withoutCoreProtectNothingHappens() {
		var player = server.addPlayer("Steve");
		var location = new Location(server.addSimpleWorld("world"), 1, 64, 2);
		assertDoesNotThrow(() -> ContainerLog.beforeDeposit(player, location));
	}

	@Test
	void logsUnderTheDepositingPlayer() {
		var calls = new ArrayList<String>();
		ContainerLog.setSinkForTests((user, location) ->
			calls.add(user + "@" + location.getBlockX() + "," + location.getBlockY() + "," + location.getBlockZ()));

		var player = server.addPlayer("Alex");
		var location = new Location(server.addSimpleWorld("world"), 10, 70, -5);
		ContainerLog.beforeDeposit(player, location);

		assertEquals(List.of("Alex@10,70,-5"), calls);
	}
}
