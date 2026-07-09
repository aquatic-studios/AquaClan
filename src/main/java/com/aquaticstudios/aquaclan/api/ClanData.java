package com.aquaticstudios.aquaclan.api;

import org.jetbrains.annotations.NotNull;

import java.util.Set;

public interface ClanData {

    @NotNull String getString(@NotNull String key, @NotNull String def);

    void setString(@NotNull String key, @NotNull String value);

    int getInt(@NotNull String key, int def);

    void setInt(@NotNull String key, int value);

    long getLong(@NotNull String key, long def);

    void setLong(@NotNull String key, long value);

    double getDouble(@NotNull String key, double def);

    void setDouble(@NotNull String key, double value);

    boolean getBoolean(@NotNull String key, boolean def);

    void setBoolean(@NotNull String key, boolean value);

    boolean has(@NotNull String key);

    void remove(@NotNull String key);

    void clear();

    @NotNull Set<String> keys();
}
