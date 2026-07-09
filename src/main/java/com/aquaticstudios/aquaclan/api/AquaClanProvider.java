package com.aquaticstudios.aquaclan.api;

public final class AquaClanProvider {

    private static AquaClanAPI api;

    public static AquaClanAPI get() {
        if (api == null) {
            throw new IllegalStateException("AquaClan API is not loaded yet. Add AquaClan to softdepend/depend (plugin.yml).");
        }
        return api;
    }

    public static boolean isAvailable() {
        return api != null;
    }

    public static void register(AquaClanAPI instance) {
        api = instance;
    }

    public static void unregister() {
        api = null;
    }
}
