package com.aquaticstudios.aquaclan.api.event;

import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;

import java.util.UUID;

public final class ClanCreateEvent extends Event implements Cancellable {

    private static final HandlerList HANDLERS = new HandlerList();

    private final String name;
    private final UUID leader;
    private boolean cancelled;

    public ClanCreateEvent(String name, UUID leader) {
        this.name = name;
        this.leader = leader;
    }

    public String getName() {
        return name;
    }

    public UUID getLeader() {
        return leader;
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
