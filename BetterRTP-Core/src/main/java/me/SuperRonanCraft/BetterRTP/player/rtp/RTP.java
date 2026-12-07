package me.SuperRonanCraft.BetterRTP.player.rtp;

import java.util.HashMap;
import java.util.List;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import me.SuperRonanCraft.BetterRTP.BetterRTP;
import me.SuperRonanCraft.BetterRTP.references.customEvents.RTP_SettingUpEvent;
import me.SuperRonanCraft.BetterRTP.references.file.FileOther;
import me.SuperRonanCraft.BetterRTP.references.helpers.HelperRTP;
import me.SuperRonanCraft.BetterRTP.references.helpers.HelperRTP_Check;
import me.SuperRonanCraft.BetterRTP.references.rtpinfo.PermissionGroup;
import me.SuperRonanCraft.BetterRTP.references.rtpinfo.worlds.RTPWorld;
import me.SuperRonanCraft.BetterRTP.references.rtpinfo.worlds.WORLD_TYPE;
import me.SuperRonanCraft.BetterRTP.references.rtpinfo.worlds.WorldDefault;
import me.SuperRonanCraft.BetterRTP.references.rtpinfo.worlds.WorldPlayer;

public class RTP {
    final RTPTeleport teleport = new RTPTeleport();
    private final RTPOperationTracker operations = new RTPOperationTracker();
    //Cache
    public final HashMap<String, String> overriden = new HashMap<>();
    List<String> disabledWorlds;
    List<String> blockList;
    int maxAttempts;
    int delayTime;
    boolean cancelOnMove;
    boolean cancelOnDamage;
    public final HashMap<String, WORLD_TYPE> world_type = new HashMap<>();
    //Worlds
    private final WorldDefault RTPdefaultWorld = new WorldDefault();
    private final HashMap<String, RTPWorld> RTPcustomWorld = new HashMap<>();
    private final HashMap<String, RTPWorld> RTPworldLocations = new HashMap<>();
    private final HashMap<String, PermissionGroup> permissionGroups = new HashMap<>();

    public void load() {
        FileOther.FILETYPE config = FileOther.FILETYPE.CONFIG;
        disabledWorlds = config.getStringList("DisabledWorlds");
        maxAttempts = config.getInt("Settings.MaxAttempts");
        delayTime = config.getInt("Settings.Delay.Time");
        cancelOnMove = config.getBoolean("Settings.Delay.CancelOnMove");
        cancelOnDamage = config.getBoolean("Settings.Delay.CancelOnDamage");
        blockList = config.getStringList("BlacklistedBlocks");
        //Overrides
        RTPLoader.loadOverrides(overriden);
        //WorldType
        RTPLoader.loadWorldTypes(world_type);
        //Worlds & CustomWorlds
        loadWorlds();
        //Locations
        loadLocations();
        //Permissions
        loadPermissionGroups();
        teleport.load(); //Load teleporting stuff
    }

    public void loadWorlds() {
        //Keeping this here because of the edit command
        RTPLoader.loadWorlds(RTPdefaultWorld, RTPcustomWorld);
    }

    public void loadLocations() {
        //Keeping this here because of the edit command
        RTPLoader.loadLocations(RTPworldLocations);
    }

    public void loadPermissionGroups() {
        //Keeping this here because of the edit command
        RTPLoader.loadPermissionGroups(permissionGroups);
    }

    public void start(RTPSetupInformation setup_info) {
        start(HelperRTP.getPlayerWorld(setup_info));
    }

    public void start(WorldPlayer pWorld) {
        RTP_SettingUpEvent setup = new RTP_SettingUpEvent(pWorld.getPlayer());
        Bukkit.getPluginManager().callEvent(setup);
        if (setup.isCancelled()) return;
        rtp(pWorld.getSendi(), pWorld, pWorld.getRtp_type());
    }

    private void rtp(CommandSender sendi, WorldPlayer pWorld, RTP_TYPE type) {
        //Cooldown
        Player p = pWorld.getPlayer();
        if (!p.isOnline()) return;
        RTPOperationTracker.Operation operation = operations.start(p.getUniqueId(), p);
        if (operation == null) return;
        //Setup player rtp methods
        RTPPlayer rtpPlayer = new RTPPlayer(p, this, pWorld, type, operation);
        rtpPlayer.runSafely(() -> {
            if (pWorld.getPlayerInfo().applyDelay && HelperRTP_Check.applyDelay(p)) {
                new RTPDelay(sendi, rtpPlayer, delayTime, cancelOnMove, cancelOnDamage);
            } else {
                rtpPlayer.afterPreEvent(teleport.beforeTeleportInstant(sendi, p), () -> rtpPlayer.randomlyTeleport(sendi));
            }
        });
    }

    private BetterRTP getPl() {
        return BetterRTP.getInstance();
    }

    @java.lang.SuppressWarnings("all")
    public RTPTeleport getTeleport() {
        return this.teleport;
    }

    @java.lang.SuppressWarnings("all")
    public RTPOperationTracker getOperations() {
        return this.operations;
    }

    @java.lang.SuppressWarnings("all")
    public List<String> getDisabledWorlds() {
        return this.disabledWorlds;
    }

    @java.lang.SuppressWarnings("all")
    public List<String> getBlockList() {
        return this.blockList;
    }

    @java.lang.SuppressWarnings("all")
    public WorldDefault getRTPdefaultWorld() {
        return this.RTPdefaultWorld;
    }

    @java.lang.SuppressWarnings("all")
    public HashMap<String, RTPWorld> getRTPcustomWorld() {
        return this.RTPcustomWorld;
    }

    @java.lang.SuppressWarnings("all")
    public HashMap<String, RTPWorld> getRTPworldLocations() {
        return this.RTPworldLocations;
    }

    @java.lang.SuppressWarnings("all")
    public HashMap<String, PermissionGroup> getPermissionGroups() {
        return this.permissionGroups;
    }
}
