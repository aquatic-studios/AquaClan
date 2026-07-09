package com.aquaticstudios.aquaclan.api.event;

import com.aquaticstudios.aquaclan.api.Clan;
import org.bukkit.event.Cancellable;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.Nullable;

public final class ClanBannerChangeEvent extends ClanEvent implements Cancellable {

    private static final HandlerList HANDLERS = new HandlerList();

    private final String banner;
    private boolean cancelled;

    public ClanBannerChangeEvent(Clan clan, @Nullable String banner) {
        super(clan);
        this.banner = banner;
    }

    @Nullable
    public String getBanner() {
        return banner;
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
