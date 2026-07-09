package com.aquaticstudios.aquaclan.api.event;

import com.aquaticstudios.aquaclan.api.Clan;
import org.bukkit.event.Event;

public abstract class ClanEvent extends Event {

    private final Clan clan;

    protected ClanEvent(Clan clan) {
        this.clan = clan;
    }

    protected ClanEvent(Clan clan, boolean async) {
        super(async);
        this.clan = clan;
    }

    public Clan getClan() {
        return clan;
    }
}
