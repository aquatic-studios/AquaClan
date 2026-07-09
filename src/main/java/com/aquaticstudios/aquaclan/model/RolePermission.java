package com.aquaticstudios.aquaclan.model;

import java.util.EnumSet;
import java.util.Locale;
import java.util.Set;

public enum RolePermission {

    INVITE,
    KICK,
    PROMOTE,
    DEMOTE,
    MANAGE_HOMES,
    MANAGE_RELATIONS,
    MANAGE_SETTINGS,
    MANAGE_ROLES,
    MANAGE_BANK,
    SEND_MAIL,
    BAN,
    DESCRIPTION,
    FRIENDLY_FIRE,
    REGROUP,
    BANNER;

    public static Set<RolePermission> defaults(ClanRole role) {
        switch (role) {
            case LEADER:
                return EnumSet.allOf(RolePermission.class);
            case CO_LEADER:
                return EnumSet.of(INVITE, KICK, PROMOTE, DEMOTE, MANAGE_HOMES, MANAGE_RELATIONS,
                        MANAGE_SETTINGS, MANAGE_ROLES, MANAGE_BANK, SEND_MAIL, BAN, DESCRIPTION,
                        FRIENDLY_FIRE, REGROUP, BANNER);
            case MODERATOR:
                return EnumSet.of(INVITE, KICK, MANAGE_HOMES, SEND_MAIL, BAN, DESCRIPTION, REGROUP, BANNER);
            default:
                return EnumSet.noneOf(RolePermission.class);
        }
    }

    public static RolePermission fromString(String value) {
        try {
            return valueOf(value.toUpperCase(Locale.ROOT));
        } catch (IllegalArgumentException ex) {
            return null;
        }
    }

    public String key() {
        return name().toLowerCase(Locale.ROOT);
    }
}
