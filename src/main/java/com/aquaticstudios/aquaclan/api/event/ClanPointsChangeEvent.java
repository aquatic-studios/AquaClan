package com.aquaticstudios.aquaclan.api.event;

import com.aquaticstudios.aquaclan.api.Clan;
import org.bukkit.event.HandlerList;

public final class ClanPointsChangeEvent extends ClanEvent {

    private static final HandlerList HANDLERS = new HandlerList();

    private final long oldPoints;
    private final long newPoints;

    public ClanPointsChangeEvent(Clan clan, long oldPoints, long newPoints) {
        super(clan);
        this.oldPoints = oldPoints;
        this.newPoints = newPoints;
    }

    public long getOldPoints() {
        return oldPoints;
    }

    public long getNewPoints() {
        return newPoints;
    }

    public long getDifference() {
        return newPoints - oldPoints;
    }

    @Override
    public HandlerList getHandlers() {
        return HANDLERS;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }
}
