package me.SuperRonanCraft.BetterRTP.references.rtpinfo;

import java.util.UUID;

public class CooldownData {
    private final UUID uuid;
    private Long time;

    public CooldownData(UUID uuid, Long time) {
        this.uuid = uuid;
        this.time = time;
    }

    @java.lang.SuppressWarnings("all")
    public UUID getUuid() {
        return this.uuid;
    }

    @java.lang.SuppressWarnings("all")
    public Long getTime() {
        return this.time;
    }

    @java.lang.SuppressWarnings("all")
    public void setTime(final Long time) {
        this.time = time;
    }
}
