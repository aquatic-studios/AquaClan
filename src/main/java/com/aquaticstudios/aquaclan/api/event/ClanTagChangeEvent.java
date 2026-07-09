package com.aquaticstudios.aquaclan.api.event;

import com.aquaticstudios.aquaclan.api.Clan;
import org.bukkit.event.Cancellable;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.Nullable;

public final class ClanTagChangeEvent extends ClanEvent implements Cancellable {

    private static final HandlerList HANDLERS = new HandlerList();

    private final String oldTag;
    private final String newTag;
    private boolean cancelled;

    public ClanTagChangeEvent(Clan clan, @Nullable String oldTag, @Nullable String newTag) {
        super(clan);
        this.oldTag = oldTag;
        this.newTag = newTag;
    }

    @Nullable
    public String getOldTag() {
        return oldTag;
    }

    @Nullable
    public String getNewTag() {
        return newTag;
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
