package com.aquaticstudios.aquaclan.api.event;

import com.aquaticstudios.aquaclan.api.Clan;
import org.bukkit.event.HandlerList;

import java.util.UUID;

public final class ClanLeaveEvent extends ClanEvent {

    private static final HandlerList HANDLERS = new HandlerList();

    private final UUID player;

    public ClanLeaveEvent(Clan clan, UUID player) {
        super(clan);
        this.player = player;
    }

    public UUID getPlayer() {
        return player;
    }

    @Override
    public HandlerList getHandlers() {
        return HANDLERS;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }
}
