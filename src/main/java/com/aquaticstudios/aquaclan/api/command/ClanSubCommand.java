package com.aquaticstudios.aquaclan.api.command;

import org.bukkit.command.CommandSender;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Collections;
import java.util.List;

public interface ClanSubCommand {

    @NotNull String name();

    @NotNull
    default List<String> aliases() {
        return Collections.emptyList();
    }

    @Nullable
    default String permission() {
        return null;
    }

    default boolean playerOnly() {
        return true;
    }

    void execute(@NotNull CommandSender sender, @NotNull String[] args);

    @NotNull
    default List<String> tabComplete(@NotNull CommandSender sender, @NotNull String[] args) {
        return Collections.emptyList();
    }
}
