package com.aquaticstudios.aquaclan.api.event;

import com.aquaticstudios.aquaclan.api.Clan;
import org.bukkit.event.Cancellable;
import org.bukkit.event.HandlerList;

import java.util.UUID;

public final class ClanJoinEvent extends ClanEvent implements Cancellable {

    private static final HandlerList HANDLERS = new HandlerList();

    private final UUID player;
    private boolean cancelled;

    public ClanJoinEvent(Clan clan, UUID player) {
        super(clan);
        this.player = player;
    }

    public UUID getPlayer() {
        return player;
    }

    @Override
    public boolean isCancelled() {
        return cancelled;
    }

    @Override
    public void setCancelled(boolean cancelled) {
        this.cancelled = cancelled;
    }

    @Override
    public HandlerList getHandlers() {
        return HANDLERS;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }
}
