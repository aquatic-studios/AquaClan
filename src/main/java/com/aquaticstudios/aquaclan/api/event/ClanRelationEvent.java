package com.aquaticstudios.aquaclan.api.event;

import com.aquaticstudios.aquaclan.api.Clan;
import org.bukkit.event.HandlerList;

public final class ClanRelationEvent extends ClanEvent {

    public enum Type {
        ALLY,
        RIVAL
    }

    public enum Action {
        ADD,
        REMOVE
    }

    private static final HandlerList HANDLERS = new HandlerList();

    private final Clan other;
    private final Type type;
    private final Action action;

    public ClanRelationEvent(Clan clan, Clan other, Type type, Action action) {
        super(clan);
        this.other = other;
        this.type = type;
        this.action = action;
    }

    public Clan getOther() {
        return other;
    }

    public Type getType() {
        return type;
    }

    public Action getAction() {
        return action;
    }

    @Override
    public HandlerList getHandlers() {
        return HANDLERS;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }
}
