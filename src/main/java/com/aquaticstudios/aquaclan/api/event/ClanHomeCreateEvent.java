package com.aquaticstudios.aquaclan.api.event;

import com.aquaticstudios.aquaclan.api.Clan;
import com.aquaticstudios.aquaclan.model.ClanHome;
import org.bukkit.event.Cancellable;
import org.bukkit.event.HandlerList;

public final class ClanHomeCreateEvent extends ClanEvent implements Cancellable {

    private static final HandlerList HANDLERS = new HandlerList();

    private final String homeName;
    private final ClanHome home;
    private boolean cancelled;

    public ClanHomeCreateEvent(Clan clan, String homeName, ClanHome home) {
        super(clan);
        this.homeName = homeName;
        this.home = home;
    }

    public String getHomeName() {
        return homeName;
    }

    public ClanHome getHome() {
        return home;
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
