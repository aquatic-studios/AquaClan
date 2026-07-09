package com.aquaticstudios.aquaclan.api;

import com.aquaticstudios.aquaclan.api.command.ClanSubCommand;
import com.aquaticstudios.aquaclan.api.menu.MenuAction;
import com.aquaticstudios.aquaclan.api.menu.MenuContentProvider;
import com.aquaticstudios.aquaclan.model.ClanRole;
import com.aquaticstudios.aquaclan.model.RolePermission;
import org.bukkit.Location;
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
import java.util.Set;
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

    @NotNull Set<String> getAllyRequests(@NotNull Clan clan);

    @NotNull Set<String> getRivalRequests(@NotNull Clan clan);

    void setNickname(@NotNull Clan clan, @Nullable String nickname);

    void setTag(@NotNull Clan clan, @Nullable String tag);

    void setBanner(@NotNull Clan clan, @Nullable String base64Banner);

    void setFriendlyFire(@NotNull Clan clan, boolean value);

    void setSlots(@NotNull Clan clan, int slots);

    void setHome(@NotNull Clan clan, @NotNull String name, @NotNull Location location);

    void deleteHome(@NotNull Clan clan, @NotNull String name);

    boolean getSetting(@NotNull Clan clan, @NotNull String key, boolean fallback);

    void setSetting(@NotNull Clan clan, @NotNull String key, boolean value);

    void setPermission(@NotNull Clan clan, @NotNull ClanRole role, @NotNull RolePermission permission, boolean value);

    void sendMail(@NotNull Clan clan, @NotNull UUID from, @NotNull String fromName, @NotNull String text);

    void clearMail(@NotNull Clan clan);

    void addLog(@NotNull Clan clan, @NotNull String text);

    void save(Clan clan);

    long getPlayerKills(UUID uuid);

    long getPlayerDeaths(UUID uuid);

    double getPlayerKdr(UUID uuid);

    void setPlayerKills(@NotNull UUID uuid, long kills);

    void setPlayerDeaths(@NotNull UUID uuid, long deaths);

    void addPlayerKill(@NotNull UUID uuid);

    void addPlayerDeath(@NotNull UUID uuid);

    @Nullable String getMetadata(@NotNull Clan clan, @NotNull String key);

    void setMetadata(@NotNull Clan clan, @NotNull String key, @Nullable String value);

    @NotNull Map<String, String> getMetadata(@NotNull Clan clan);

    @NotNull ClanData getData(@NotNull Clan clan, @NotNull String moduleId);

    int getMaxLevel();

    long getLevelThreshold(int level);

    long getPointsToNext(@NotNull Clan clan);

    int getLevelExtraHomes(int level);

    int getLevelExtraSlots(int level);

    int getLevelExtraAllies(int level);

    void registerCommand(@NotNull ClanSubCommand command);

    void registerMenuSource(@NotNull String id, @NotNull MenuContentProvider provider);

    void registerMenuAction(@NotNull String token, @NotNull MenuAction action);

    void registerPlaceholder(@NotNull String id, @NotNull ClanPlaceholder resolver);

    boolean openMenu(@NotNull Player player, @NotNull String menu);

    @NotNull String colorize(@NotNull String text);

    void sendMessage(@NotNull CommandSender target, @NotNull String message);

    @NotNull Plugin getPlugin();
}
