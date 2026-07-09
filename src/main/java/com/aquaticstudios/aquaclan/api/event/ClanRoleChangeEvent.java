package com.aquaticstudios.aquaclan.api.event;

import com.aquaticstudios.aquaclan.api.Clan;
import com.aquaticstudios.aquaclan.model.ClanRole;
import org.bukkit.event.HandlerList;

import java.util.UUID;

public final class ClanRoleChangeEvent extends ClanEvent {

    private static final HandlerList HANDLERS = new HandlerList();

    private final UUID target;
    private final ClanRole oldRole;
    private final ClanRole newRole;

    public ClanRoleChangeEvent(Clan clan, UUID target, ClanRole oldRole, ClanRole newRole) {
        super(clan);
        this.target = target;
        this.oldRole = oldRole;
        this.newRole = newRole;
    }

    public UUID getTarget() {
        return target;
    }

    public ClanRole getOldRole() {
        return oldRole;
    }

    public ClanRole getNewRole() {
        return newRole;
    }

    @Override
    public HandlerList getHandlers() {
        return HANDLERS;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }
}
