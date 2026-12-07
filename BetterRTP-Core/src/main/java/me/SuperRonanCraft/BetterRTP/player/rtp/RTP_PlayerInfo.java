package me.SuperRonanCraft.BetterRTP.player.rtp;

public class RTP_PlayerInfo {
    boolean applyDelay;
    boolean applyCooldown;
    boolean checkCooldown;
    boolean takeMoney;
    boolean takeHunger;

    public RTP_PlayerInfo() {
        this(true, true, true, true, true);
    }

    public RTP_PlayerInfo(boolean applyDelay, boolean applyCooldown) {
        this(applyDelay, applyCooldown, true);
    }

    public RTP_PlayerInfo(boolean applyDelay, boolean applyCooldown, boolean checkCooldown) {
        this(applyDelay, applyCooldown, checkCooldown, true, true);
    }

    public RTP_PlayerInfo(boolean applyDelay, boolean applyCooldown, boolean checkCooldown, boolean takeMoney, boolean takeHunger) {
        this.applyDelay = applyDelay;
        this.applyCooldown = applyCooldown;
        this.checkCooldown = checkCooldown;
        this.takeMoney = takeMoney;
        this.takeHunger = takeHunger;
    }


    public enum RTP_PLAYERINFO_FLAG {
        NODELAY, NOCOOLDOWN, IGNORECOOLDOWN, IGNOREMONEY, IGNOREHUNGER;
    }

    @java.lang.SuppressWarnings("all")
    public boolean isApplyDelay() {
        return this.applyDelay;
    }

    @java.lang.SuppressWarnings("all")
    public boolean isApplyCooldown() {
        return this.applyCooldown;
    }

    @java.lang.SuppressWarnings("all")
    public boolean isCheckCooldown() {
        return this.checkCooldown;
    }

    @java.lang.SuppressWarnings("all")
    public boolean isTakeMoney() {
        return this.takeMoney;
    }

    @java.lang.SuppressWarnings("all")
    public boolean isTakeHunger() {
        return this.takeHunger;
    }

    @java.lang.SuppressWarnings("all")
    public void setApplyDelay(final boolean applyDelay) {
        this.applyDelay = applyDelay;
    }

    @java.lang.SuppressWarnings("all")
    public void setApplyCooldown(final boolean applyCooldown) {
        this.applyCooldown = applyCooldown;
    }

    @java.lang.SuppressWarnings("all")
    public void setCheckCooldown(final boolean checkCooldown) {
        this.checkCooldown = checkCooldown;
    }

    @java.lang.SuppressWarnings("all")
    public void setTakeMoney(final boolean takeMoney) {
        this.takeMoney = takeMoney;
    }

    @java.lang.SuppressWarnings("all")
    public void setTakeHunger(final boolean takeHunger) {
        this.takeHunger = takeHunger;
    }
}
