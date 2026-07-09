package com.aquaticstudios.aquaclan.api.event;

import com.aquaticstudios.aquaclan.api.Clan;
import com.aquaticstudios.aquaclan.model.ClanMail;
import org.bukkit.event.Cancellable;
import org.bukkit.event.HandlerList;

public final class ClanMailSendEvent extends ClanEvent implements Cancellable {

    private static final HandlerList HANDLERS = new HandlerList();

    private final ClanMail mail;
    private boolean cancelled;

    public ClanMailSendEvent(Clan clan, ClanMail mail) {
        super(clan);
        this.mail = mail;
    }

    public ClanMail getMail() {
        return mail;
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
