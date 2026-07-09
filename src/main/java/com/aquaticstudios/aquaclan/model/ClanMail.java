package com.aquaticstudios.aquaclan.model;

import java.util.UUID;

public final class ClanMail {

    private final UUID from;
    private final String fromName;
    private final String text;
    private final long sentAt;
    private boolean read;

    public ClanMail(UUID from, String fromName, String text, long sentAt, boolean read) {
        this.from = from;
        this.fromName = fromName;
        this.text = text;
        this.sentAt = sentAt;
        this.read = read;
    }

    public UUID from() {
        return from;
    }

    public String fromName() {
        return fromName;
    }

    public String text() {
        return text;
    }

    public long sentAt() {
        return sentAt;
    }

    public boolean read() {
        return read;
    }

    public void markRead() {
        this.read = true;
    }
}
