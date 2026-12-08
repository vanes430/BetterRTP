package me.SuperRonanCraft.BetterRTP.references.customEvents;

import me.SuperRonanCraft.BetterRTP.player.rtp.RTPPlayer;
import me.SuperRonanCraft.BetterRTP.references.rtpinfo.worlds.RTPWorld;
import org.bukkit.entity.Player;

// Called when an rtp is finding a valid location
public class RTP_FailedEvent extends RTPEvent {
  Player p;
  RTPWorld world;
  int attempts;

  public RTP_FailedEvent(RTPPlayer rtpPlayer) {
    this.p = rtpPlayer.getPlayer();
    this.world = rtpPlayer.getWorldPlayer();
    this.attempts = rtpPlayer.getAttempts();
  }

  @java.lang.SuppressWarnings("all")
  public Player getP() {
    return this.p;
  }

  @java.lang.SuppressWarnings("all")
  public RTPWorld getWorld() {
    return this.world;
  }

  @java.lang.SuppressWarnings("all")
  public int getAttempts() {
    return this.attempts;
  }
}
