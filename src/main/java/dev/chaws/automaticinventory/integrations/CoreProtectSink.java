package dev.chaws.automaticinventory.integrations;

import net.coreprotect.CoreProtect;
import net.coreprotect.CoreProtectAPI;
import org.bukkit.Location;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.Nullable;

/** The only class that references CoreProtect. See {@link ContainerLog}. */
final class CoreProtectSink implements ContainerLog.Sink {
	// logContainerTransaction exists since API version 6.
	private static final int MIN_API_VERSION = 6;

	private final CoreProtectAPI api;

	private CoreProtectSink(CoreProtectAPI api) {
		this.api = api;
	}

	static @Nullable ContainerLog.Sink create(Plugin plugin) {
		if (!(plugin instanceof CoreProtect coreProtect)) {
			return null;
		}

		var api = coreProtect.getAPI();
		if (api == null || !api.isEnabled() || api.APIVersion() < MIN_API_VERSION) {
			return null;
		}
		return new CoreProtectSink(api);
	}

	@Override
	public void logContainerTransaction(String user, Location location) {
		if (this.api.isEnabled()) {
			this.api.logContainerTransaction(user, location);
		}
	}
}
