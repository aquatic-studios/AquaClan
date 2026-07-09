# AquaClan API

[![Minecraft](https://img.shields.io/badge/Minecraft-1.8+26.2-dark_green.svg)](https://shields.io/)
[![Java](https://img.shields.io/badge/Java-17-dark_green.svg)](https://shields.io/)
[![Folia](https://img.shields.io/badge/Folia-Supported-blueviolet.svg)](https://papermc.io/software/folia)
[![JitPack](https://jitpack.io/v/aquatic-studios/AquaClan.svg)](https://jitpack.io/#aquatic-studios/AquaClan)
[![License](https://img.shields.io/badge/License-MIT-blue.svg)](LICENSE)

The public developer API for **AquaClan**, a free clan plugin for Spigot / Paper **1.8-26.2**.
Build add-ons that read and modify clans, listen to clan events, and register custom
`/clan` sub-commands, menus and menu actions.

> [!IMPORTANT]
> Add `AquaClan` to your **plugin.yml** so it loads before your add-on:
> ```yaml
> softdepend: [AquaClan]
> ```

> [!NOTE]
> Depend on the API at **compile time only** (`provided` / `compileOnly`).
> The AquaClan plugin already ships the implementation at runtime — do **not** shade it.

## Getting Started

Add the JitPack repository and the API dependency. Use a released tag or a commit hash as the version.

#### Maven

```xml
<repositories>
    <repository>
        <id>jitpack.io</id>
        <url>https://jitpack.io</url>
    </repository>
</repositories>

<dependency>
    <groupId>com.github.aquatic-studios</groupId>
    <artifactId>AquaClan</artifactId>
    <version>VERSION</version>
    <scope>provided</scope>
</dependency>
```

#### Gradle (Kotlin DSL)

```kotlin
repositories {
    maven("https://jitpack.io")
}
dependencies {
    compileOnly("com.github.aquatic-studios:AquaClan:VERSION")
}
```

## Usage

Grab the API through the provider (it is also registered as a Bukkit service):

```java
import com.aquaticstudios.aquaclan.api.AquaClanAPI;
import com.aquaticstudios.aquaclan.api.AquaClanProvider;
import com.aquaticstudios.aquaclan.api.Clan;

AquaClanAPI api = AquaClanProvider.get();
```

**1. Read a player's clan and reward it**

```java
api.getClanByPlayer(player.getUniqueId()).ifPresent(clan -> {
    api.addPoints(clan, 100);                    // fires ClanPointsChangeEvent (+ level up)
    api.deposit(clan, 500.0);                    // clan bank
    api.setMetadata(clan, "kills_today", "42");  // your own persistent data, stored per clan
});
```

**2. Create and set up a clan**

```java
api.createClan("Warriors", leader.getUniqueId()).ifPresent(clan -> {
    api.setTag(clan, "<gradient:#54ADF4:#56FF00>WAR</gradient>"); // legacy, hex or MiniMessage
    api.setHome(clan, "base", leader.getLocation());
    api.setSetting(clan, "open", true);          // anyone can /clan join Warriors
    api.sendMail(clan, leader.getUniqueId(), leader.getName(), "Welcome to the clan!");
});
```

**3. Register a custom placeholder using the level API**

```java
// %aquaclan_progress% -> "1200 / 1500 (300 to go)"
api.registerPlaceholder("progress", (viewer, clan) -> {
    if (clan == null) return "No clan";
    long next = api.getLevelThreshold(clan.level() + 1);
    return clan.points() + " / " + next + " (" + api.getPointsToNext(clan) + " to go)";
});
```

> [!CAUTION]
> All write methods (create, add/remove members, points, bank, relations, metadata…)
> must be called on the **main server thread**. Reads are safe from the cache.

### Events

Every event is fired by the plugin. Cancellable ones can be stopped from an `@EventHandler`.

| Event | Cancellable | Fired when |
|-------|:-----------:|------------|
| `ClanCreateEvent` | ✅ | a clan is created |
| `ClanDisbandEvent` | ✅ | a clan is disbanded |
| `ClanJoinEvent` | ✅ | a player joins a clan |
| `ClanKickEvent` | ✅ | a member is kicked |
| `ClanRenameEvent` | ✅ | a clan is renamed |
| `ClanBankTransactionEvent` | ✅ | a bank deposit / withdraw |
| `ClanChatEvent` | ✅ | a clan chat message is sent |
| `ClanTagChangeEvent` | ✅ | a clan tag is set or cleared |
| `ClanBannerChangeEvent` | ✅ | a clan banner is changed |
| `ClanHomeCreateEvent` | ✅ | a clan home is set |
| `ClanSettingChangeEvent` | ✅ | a clan toggle changes |
| `ClanMailSendEvent` | ✅ | clan mail is sent |
| `ClanLeaveEvent` | ❌ | a player leaves |
| `ClanRoleChangeEvent` | ❌ | a member's role changes |
| `ClanRelationEvent` | ❌ | an ally / rival is added or removed |
| `ClanPointsChangeEvent` | ❌ | clan points change |
| `ClanLevelUpEvent` | ❌ | a clan levels up |

```java
@EventHandler
public void onLevelUp(ClanLevelUpEvent event) {
    Clan clan = event.getClan();
    getLogger().info(clan.name() + " reached level " + event.getNewLevel());
}
```

### Extending /clan

```java
api.registerCommand(new MySubCommand());        // adds /clan <yours>
api.registerMenuSource("my_source", provider);  // custom paginated menu content
api.registerMenuAction("mytoken", action);      // [mytoken] arg inside menu button commands
```

### Module data

Store your own typed data per clan under a module namespace. It is saved inside the clan
(no extra files or database) and survives restarts.

```java
ClanData data = api.getData(clan, "quests");   // namespaced to your module
int done = data.getInt("completed", 0);
data.setInt("completed", done + 1);
api.save(clan);                                 // persist your changes
```

Supported types: `String`, `int`, `long`, `double`, `boolean`. Combine `getData` with
`registerMenuSource` and a menu button to give your module its own tab.

## Commands

Main command: `/clan` — aliases `/aquaclan`, `/aqclan`, `/aqc`.

| Command | Description |
|---------|-------------|
| `/clan` | Open the clan menu |
| `/clan create <name>` | Create a clan |
| `/clan disband [confirm]` | Delete your clan |
| `/clan invite/accept/deny/cancel` | Invitations |
| `/clan join <clan>` | Join an open clan |
| `/clan kick/promote/demote/transfer <player>` | Manage members |
| `/clan member invite/kick/list/search` | Member tools |
| `/clan ally add/remove/accept/deny/list <clan>` | Alliances |
| `/clan rival add/remove/accept/deny/list <clan>` | Rivalries |
| `/clan home create/delete/list/teleport/view` | Clan homes |
| `/clan bank deposit/withdraw/balance` | Clan bank |
| `/clan mail send/read/clear` | Clan mail |
| `/clan banner edit/upload/view/delete` | Clan banner |
| `/clan custom tag <text>` | Custom colored tag |
| `/clan settings view/set/toggle` | Clan toggles |
| `/clan role view/set/sync` | Role permissions |
| `/clan regroup send/accept` | Rally the clan |
| `/clan profile view/set` | Player profile |
| `/clan info/list/top/chat` | Info |
| `/clan description/rename/nickname/ff/ban/unban/logger` | More tools |
| `/clan admin <...>` | Admin tools (migrate, points, slots, changetag…) |
| `/clan reload` | Reload configuration |

## Permissions

| Permission | Default | Description |
|------------|:-------:|-------------|
| `aquaclan.command` … `aquaclan.rival` | `true` | Player commands (create, invite, home, bank, ally, rival…) |
| `aquaclan.clan.tag.custom` | `true` | Use `/clan custom tag` |
| `aquaclan.clan.leader.custom.banner` | `true` | Use the banner editor |
| `aquaclan.limit.vip` / `mvp` / `legend` | — | Higher member limits (configurable) |
| `aquaclan.admin` | `op` | `/clan admin` |
| `aquaclan.reload` | `op` | `/clan reload` |

## PlaceholderAPI

Works in the plugin menus, messages, and anywhere PlaceholderAPI is supported.

| Placeholder | Output |
|-------------|--------|
| `%aquaclan_has_clan%` | `Yes` / `No` |
| `%aquaclan_name%` | Clan name |
| `%aquaclan_tag%` | Clan tag (colored) |
| `%aquaclan_nickname%` | Clan display name |
| `%aquaclan_description%` | Clan description |
| `%aquaclan_leader%` | Leader name |
| `%aquaclan_role%` | Your role in the clan |
| `%aquaclan_level%` · `%aquaclan_points%` · `%aquaclan_points_next%` | Level and points |
| `%aquaclan_members%` · `%aquaclan_online%` · `%aquaclan_max_members%` · `%aquaclan_slots%` | Member counts |
| `%aquaclan_kills%` · `%aquaclan_deaths%` · `%aquaclan_kdr%` | Combat stats |
| `%aquaclan_bank%` | Clan bank balance |
| `%aquaclan_allies%` · `%aquaclan_rivals%` | Relation counts |
| `%aquaclan_friendly_fire%` · `%aquaclan_verified%` · `%aquaclan_has_banner%` | Flags |
| `%aquaclan_mail_unread%` | Unread mail count |
| `%aquaclan_created%` | Creation date |
| `%aquaclan_count%` | Total clans on the server |
| `%aquaclan_setting_<key>%` | A clan toggle as `ON` / `OFF` (`open`, `ally_chat`, `public_home`, `join_notify`) |

## License

Released under the [MIT License](LICENSE). Developed by **Senkex** — Aquatic Studios.
