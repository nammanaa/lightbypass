package dev.lightbypass;

/** Read by chunk builder threads, so the two values are published together in one volatile. */
public final class LightState {
    private record Config(int belowY, int level) {}

    private static volatile Config config;

    private LightState() {}

    static void enable(int belowY, int level) {
        config = new Config(belowY, level);
    }

    static void disable() {
        config = null;
    }

    /** Minimum block light to apply at this height, or 0 to leave vanilla lighting alone. */
    public static int levelAt(int y) {
        Config c = config;
        return c != null && y < c.belowY() ? c.level() : 0;
    }
}
