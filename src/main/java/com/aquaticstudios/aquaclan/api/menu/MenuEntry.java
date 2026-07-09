package com.aquaticstudios.aquaclan.api.menu;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;

public final class MenuEntry {

    private final Map<String, String> placeholders = new LinkedHashMap<>();
    private UUID head;

    @NotNull
    public MenuEntry set(@NotNull String key, @NotNull String value) {
        placeholders.put(key, value);
        return this;
    }

    @NotNull
    public MenuEntry head(@Nullable UUID uuid) {
        this.head = uuid;
        return this;
    }

    @NotNull
    public Map<String, String> placeholders() {
        return placeholders;
    }

    @Nullable
    public UUID head() {
        return head;
    }
}
