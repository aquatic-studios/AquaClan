package com.aquaticstudios.aquaclan.api.event;

import com.aquaticstudios.aquaclan.api.Clan;
import org.bukkit.event.Cancellable;
import org.bukkit.event.HandlerList;

public final class ClanSettingChangeEvent extends ClanEvent implements Cancellable {

    private static final HandlerList HANDLERS = new HandlerList();

    private final String key;
    private final boolean value;
    private boolean cancelled;

    public ClanSettingChangeEvent(Clan clan, String key, boolean value) {
        super(clan);
        this.key = key;
        this.value = value;
    }

    public String getKey() {
        return key;
    }

    public boolean getValue() {
        return value;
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
