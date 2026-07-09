package com.aquaticstudios.aquaclan.api;

import com.aquaticstudios.aquaclan.model.ClanHome;
import com.aquaticstudios.aquaclan.model.ClanMail;
import com.aquaticstudios.aquaclan.model.ClanRole;
import com.aquaticstudios.aquaclan.model.RolePermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

public interface Clan {

    @NotNull UUID id();

    @NotNull String name();

    @NotNull String display();

    @NotNull String nickname();

    @NotNull String description();

    @NotNull UUID leader();

    @NotNull Map<UUID, ClanRole> members();

    @NotNull Set<UUID> memberIds();

    int size();

    boolean isMember(@NotNull UUID uuid);

    @Nullable ClanRole roleOf(@NotNull UUID uuid);

    boolean hasPermission(@NotNull ClanRole role, @NotNull RolePermission permission);

    @NotNull Map<String, ClanHome> homes();

    @Nullable ClanHome home(@NotNull String name);

    @NotNull Set<UUID> bans();

    boolean isBanned(@NotNull UUID uuid);

    @NotNull Set<String> allies();

    @NotNull Set<String> rivals();

    @NotNull Set<String> allyRequests();

    @NotNull Set<String> rivalRequests();

    boolean isAlly(@NotNull String clanKey);

    boolean isRival(@NotNull String clanKey);

    @NotNull List<ClanMail> mail();

    int unreadMail();

    @NotNull List<String> log();

    @NotNull Map<String, String> metadata();

    @Nullable String metadata(@NotNull String key);

    boolean setting(@NotNull String key, boolean fallback);

    @Nullable String tag();

    boolean hasTag();

    int slots(int configDefault);

    boolean hasBanner();

    @Nullable String banner();

    int rawSlots();

    long kills();

    long deaths();

    double kdr();

    double bank();

    long points();

    int level();

    boolean friendlyFire();

    long createdAt();
}
