package com.aquaticstudios.aquaclan.model;

public enum ClanRole {

    MEMBER("Member", 0),
    MODERATOR("Moderator", 1),
    CO_LEADER("Co-Leader", 2),
    LEADER("Leader", 3);

    private final String display;
    private final int weight;

    ClanRole(String display, int weight) {
        this.display = display;
        this.weight = weight;
    }

    public String display() {
        return display;
    }

    public int weight() {
        return weight;
    }

    public boolean atLeast(ClanRole other) {
        return this.weight >= other.weight;
    }

    public ClanRole promoted() {
        switch (this) {
            case MEMBER:
                return MODERATOR;
            case MODERATOR:
                return CO_LEADER;
            default:
                return this;
        }
    }

    public ClanRole demoted() {
        switch (this) {
            case CO_LEADER:
                return MODERATOR;
            case MODERATOR:
                return MEMBER;
            default:
                return this;
        }
    }

    public static ClanRole fromString(String value) {
        if (value == null) {
            return MEMBER;
        }
        try {
            return valueOf(value.toUpperCase());
        } catch (IllegalArgumentException ex) {
            return MEMBER;
        }
    }
}
