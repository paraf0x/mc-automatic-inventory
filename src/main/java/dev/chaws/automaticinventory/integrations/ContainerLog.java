package dev.chaws.automaticinventory.integrations;

import dev.chaws.automaticinventory.AutomaticInventory;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.Nullable;

/**
 * Tells a block logger which player put items into a container.
 *
 * <p>/depositall and quick deposit move items without the player opening the container, so
 * CoreProtect never sees a transaction. Calling {@link #beforeDeposit} right before the items move
 * lets CoreProtect snapshot the container and file the difference under the player's name.
 *
 * <p>CoreProtect is optional. Every reference to its classes lives in {@link CoreProtectSink}, which
 * is only loaded once the plugin is present, so servers without it never touch those classes.
 * The lookup is lazy because this plugin loads at STARTUP and CoreProtect at POSTWORLD.
 */
public final class ContainerLog {
	public interface Sink {
		void logContainerTransaction(String user, Location location);
	}

	private static @Nullable Sink sink;
	private static boolean linkageFailed;

	private ContainerLog() {
	}

	/** Call on the main thread, before the container's contents change. */
	public static void beforeDeposit(Player player, Location location) {
		var resolved = resolve();
		if (resolved != null) {
			resolved.logContainerTransaction(player.getName(), location);
		}
	}

	private static @Nullable Sink resolve() {
		if (sink != null || linkageFailed) {
			return sink;
		}

		var plugin = Bukkit.getPluginManager().getPlugin("CoreProtect");
		if (plugin == null || !plugin.isEnabled()) {
			return null;
		}

		try {
			sink = CoreProtectSink.create(plugin);
		} catch (LinkageError e) {
			linkageFailed = true;
			AutomaticInventory.log.warning("CoreProtect is installed but its API could not be loaded: " + e);
			return null;
		}

		if (sink != null) {
			AutomaticInventory.log.info("Logging deposits to CoreProtect under the depositing player");
		}
		return sink;
	}

	/** Replaces the CoreProtect lookup. Tests only; {@code null} restores the lookup. */
	static void setSinkForTests(@Nullable Sink testSink) {
		sink = testSink;
		linkageFailed = false;
	}
}
