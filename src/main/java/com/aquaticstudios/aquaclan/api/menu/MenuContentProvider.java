package com.aquaticstudios.aquaclan.api.menu;

import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public interface MenuContentProvider {

    @NotNull List<MenuEntry> provide(@NotNull Player viewer);
}
