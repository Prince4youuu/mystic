package org.levimc.launcher.core.discord;

import android.app.Application;

/** Discord integration is removed in this build; kept as a no-op so callers stay unchanged. */
public final class DiscordPresence {
    private DiscordPresence() {}

    public static void initialize(Application application) {}

    public static boolean isConfigured() { return false; }

    public static void refresh() {}

    public static void shutdown() {}
}
