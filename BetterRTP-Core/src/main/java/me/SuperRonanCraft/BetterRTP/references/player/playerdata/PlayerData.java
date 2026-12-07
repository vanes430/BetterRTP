package me.SuperRonanCraft.BetterRTP.references.player.playerdata;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.World;
import org.bukkit.entity.Player;
import me.SuperRonanCraft.BetterRTP.references.rtpinfo.CooldownData;

public class PlayerData {
    public volatile boolean cooldownsLoaded;
    public volatile boolean loading; //Is this players data loading?
    public final Player player;
    //Menus
    final PlayerData_Menus menu = new PlayerData_Menus();
    //Player Data
    final Map<World, CooldownData> cooldowns = new ConcurrentHashMap<>();
    //@Getter @Setter CooldownData globalCooldown;
    boolean rtping;
    int rtpCount;
    long globalCooldown;
    long invincibleEndTime;

    PlayerData(Player player) {
        this.player = player;
    }

    public void load(boolean joined) {
        //Setup Defaults
        //new TaskDownloadPlayerData(this, joined).start();
    }

    @java.lang.SuppressWarnings("all")
    public PlayerData_Menus getMenu() {
        return this.menu;
    }

    @java.lang.SuppressWarnings("all")
    public Map<World, CooldownData> getCooldowns() {
        return this.cooldowns;
    }

    @java.lang.SuppressWarnings("all")
    public boolean isRtping() {
        return this.rtping;
    }

    @java.lang.SuppressWarnings("all")
    public void setRtping(final boolean rtping) {
        this.rtping = rtping;
    }

    @java.lang.SuppressWarnings("all")
    public int getRtpCount() {
        return this.rtpCount;
    }

    @java.lang.SuppressWarnings("all")
    public void setRtpCount(final int rtpCount) {
        this.rtpCount = rtpCount;
    }

    @java.lang.SuppressWarnings("all")
    public long getGlobalCooldown() {
        return this.globalCooldown;
    }

    @java.lang.SuppressWarnings("all")
    public void setGlobalCooldown(final long globalCooldown) {
        this.globalCooldown = globalCooldown;
    }

    @java.lang.SuppressWarnings("all")
    public long getInvincibleEndTime() {
        return this.invincibleEndTime;
    }

    @java.lang.SuppressWarnings("all")
    public void setInvincibleEndTime(final long invincibleEndTime) {
        this.invincibleEndTime = invincibleEndTime;
    }
}
