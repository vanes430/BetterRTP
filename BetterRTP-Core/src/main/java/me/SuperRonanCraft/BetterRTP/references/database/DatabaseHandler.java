package me.SuperRonanCraft.BetterRTP.references.database;

import me.SuperRonanCraft.BetterRTP.BetterRTP;
import org.bukkit.Bukkit;

public class DatabaseHandler {
    private final DatabasePlayers databasePlayers = new DatabasePlayers();
    private final DatabaseCooldowns databaseCooldowns = new DatabaseCooldowns();
    private final DatabaseQueue databaseQueue = new DatabaseQueue();
    private final DatabaseChunkData databaseChunks = new DatabaseChunkData();

    public void load() {
        Bukkit.getAsyncScheduler().runNow(BetterRTP.getInstance(), task -> {
            databasePlayers.load();
            databaseCooldowns.load();
            databaseQueue.load();
            databaseChunks.load();
        });
    }

    public static DatabasePlayers getPlayers() {
        return BetterRTP.getInstance().getDatabaseHandler().getDatabasePlayers();
    }

    public static DatabaseCooldowns getCooldowns() {
        return BetterRTP.getInstance().getDatabaseHandler().getDatabaseCooldowns();
    }

    public static DatabaseQueue getQueue() {
        return BetterRTP.getInstance().getDatabaseHandler().getDatabaseQueue();
    }

    @java.lang.SuppressWarnings("all")
    public DatabasePlayers getDatabasePlayers() {
        return this.databasePlayers;
    }

    @java.lang.SuppressWarnings("all")
    public DatabaseCooldowns getDatabaseCooldowns() {
        return this.databaseCooldowns;
    }

    @java.lang.SuppressWarnings("all")
    public DatabaseQueue getDatabaseQueue() {
        return this.databaseQueue;
    }

    @java.lang.SuppressWarnings("all")
    public DatabaseChunkData getDatabaseChunks() {
        return this.databaseChunks;
    }
    //public static DatabaseChunkData getChunks() {
    //    return BetterRTP.getInstance().getDatabaseHandler().getDatabaseChunks();
    //}
}
