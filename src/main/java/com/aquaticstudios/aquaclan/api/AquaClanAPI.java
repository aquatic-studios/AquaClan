package com.aquaticstudios.aquaclan.api;

import com.aquaticstudios.aquaclan.api.command.ClanSubCommand;
import com.aquaticstudios.aquaclan.api.menu.MenuAction;
import com.aquaticstudios.aquaclan.api.menu.MenuContentProvider;
import com.aquaticstudios.aquaclan.model.ClanRole;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

public interface AquaClanAPI {

    String getVersion();

    Optional<Clan> getClan(String name);

    Optional<Clan> getClanByPlayer(UUID uuid);

    Optional<Clan> getClanByPlayer(OfflinePlayer player);

    Collection<Clan> getClans();

    boolean hasClan(UUID uuid);

    boolean clanExists(String name);

    int getClanCount();

    List<Clan> getTopClans(int limit);

    Optional<Clan> createClan(String name, UUID leader);

    boolean disbandClan(Clan clan, UUID actor);

    boolean addMember(Clan clan, UUID uuid);

    void removeMember(Clan clan, UUID uuid);

    void setRole(Clan clan, UUID uuid, ClanRole role);

    void setDescription(Clan clan, String description);

    void addPoints(Clan clan, long amount);

    void setPoints(Clan clan, long points);

    boolean deposit(Clan clan, double amount);

    boolean withdraw(Clan clan, double amount);

    void ban(Clan clan, UUID uuid);

    void unban(Clan clan, UUID uuid);

    void addAlly(Clan first, Clan second);

    void removeAlly(Clan first, Clan second);

    void addRival(Clan first, Clan second);

    void removeRival(Clan first, Clan second);

    void save(Clan clan);

    long getPlayerKills(UUID uuid);

    long getPlayerDeaths(UUID uuid);

    double getPlayerKdr(UUID uuid);

    @Nullable String getMetadata(@NotNull Clan clan, @NotNull String key);

    void setMetadata(@NotNull Clan clan, @NotNull String key, @Nullable String value);

    @NotNull Map<String, String> getMetadata(@NotNull Clan clan);

    void registerCommand(@NotNull ClanSubCommand command);

    void registerMenuSource(@NotNull String id, @NotNull MenuContentProvider provider);

    void registerMenuAction(@NotNull String token, @NotNull MenuAction action);

    boolean openMenu(@NotNull Player player, @NotNull String menu);

    @NotNull String colorize(@NotNull String text);

    void sendMessage(@NotNull CommandSender target, @NotNull String message);

    @NotNull Plugin getPlugin();
}
