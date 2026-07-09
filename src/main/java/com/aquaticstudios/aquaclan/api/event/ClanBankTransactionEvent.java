package com.aquaticstudios.aquaclan.api.event;

import com.aquaticstudios.aquaclan.api.Clan;
import org.bukkit.event.Cancellable;
import org.bukkit.event.HandlerList;

import java.util.UUID;

public final class ClanBankTransactionEvent extends ClanEvent implements Cancellable {

    public enum Type {
        DEPOSIT,
        WITHDRAW
    }

    private static final HandlerList HANDLERS = new HandlerList();

    private final UUID player;
    private final Type type;
    private final double amount;
    private boolean cancelled;

    public ClanBankTransactionEvent(Clan clan, UUID player, Type type, double amount) {
        super(clan);
        this.player = player;
        this.type = type;
        this.amount = amount;
    }

    public UUID getPlayer() {
        return player;
    }

    public Type getType() {
        return type;
    }

    public double getAmount() {
        return amount;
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
