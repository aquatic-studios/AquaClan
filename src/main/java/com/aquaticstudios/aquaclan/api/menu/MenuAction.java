package com.aquaticstudios.aquaclan.api.menu;

import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public interface MenuAction {

    void run(@NotNull Player player, @NotNull String argument);
}
