package me.SuperRonanCraft.BetterRTP.player.events;

import io.papermc.paper.threadedregions.scheduler.ScheduledTask;
import me.SuperRonanCraft.BetterRTP.BetterRTP;
import org.bukkit.Bukkit;
import org.bukkit.event.world.WorldLoadEvent;

public class WorldLoad {

  ScheduledTask loader;

  void load(WorldLoadEvent e) {
    // BetterRTP.getInstance().getLogger().info("NEW WORLD!");
    if (loader != null) loader.cancel();
    loader =
        Bukkit.getGlobalRegionScheduler()
            .runDelayed(
                BetterRTP.getInstance(),
                task -> {
                  BetterRTP.debug(
                      "New world `" + e.getWorld().getName() + "` detected! Reloaded Databases!");
                  BetterRTP.getInstance().getDatabaseHandler().load();
                },
                20L * 5);
  }
}
