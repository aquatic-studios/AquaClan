package com.aquaticstudios.aquaclan.api;

import org.bukkit.OfflinePlayer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@FunctionalInterface
public interface ClanPlaceholder {

    @NotNull String resolve(@NotNull OfflinePlayer player, @Nullable Clan clan);
}
