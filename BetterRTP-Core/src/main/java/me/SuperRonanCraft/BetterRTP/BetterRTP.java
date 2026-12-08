package me.SuperRonanCraft.BetterRTP;

import com.ronanplugins.bettersync.editor.EditorClient;
import com.ronanplugins.bettersync.editor.EditorSchema;
import java.util.List;
import me.SuperRonanCraft.BetterRTP.player.PlayerInfo;
import me.SuperRonanCraft.BetterRTP.player.commands.Commands;
import me.SuperRonanCraft.BetterRTP.player.events.EventListener;
import me.SuperRonanCraft.BetterRTP.player.rtp.RTP;
import me.SuperRonanCraft.BetterRTP.references.Permissions;
import me.SuperRonanCraft.BetterRTP.references.RTPLogger;
import me.SuperRonanCraft.BetterRTP.references.WarningHandler;
import me.SuperRonanCraft.BetterRTP.references.database.DatabaseHandler;
import me.SuperRonanCraft.BetterRTP.references.depends.DepEconomy;
import me.SuperRonanCraft.BetterRTP.references.depends.DepPlaceholderAPI;
import me.SuperRonanCraft.BetterRTP.references.file.Files;
import me.SuperRonanCraft.BetterRTP.references.invs.RTPInventories;
import me.SuperRonanCraft.BetterRTP.references.messages.Message_RTP;
import me.SuperRonanCraft.BetterRTP.references.messages.MessagesCore;
import me.SuperRonanCraft.BetterRTP.references.player.playerdata.PlayerDataManager;
import me.SuperRonanCraft.BetterRTP.references.rtpinfo.CooldownHandler;
import me.SuperRonanCraft.BetterRTP.references.rtpinfo.QueueHandler;
import me.SuperRonanCraft.BetterRTP.references.settings.Settings;
import me.SuperRonanCraft.BetterRTP.references.web.Metrics;
import me.SuperRonanCraft.BetterRTP.references.web.Updater;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.plugin.java.JavaPlugin;

public class BetterRTP extends JavaPlugin {
  private final Permissions perms = new Permissions();
  private final DepEconomy eco = new DepEconomy();
  private final Commands cmd = new Commands(this);
  private final RTP RTP = new RTP();
  private final EventListener listener = new EventListener();
  private static BetterRTP instance;
  private final Files files = new Files();
  private final RTPInventories invs = new RTPInventories();
  private final PlayerInfo pInfo = new PlayerInfo();
  private final PlayerDataManager playerDataManager = new PlayerDataManager();
  private final Settings settings = new Settings();
  private final CooldownHandler cooldowns = new CooldownHandler();
  private final QueueHandler queue = new QueueHandler();
  private final DatabaseHandler databaseHandler = new DatabaseHandler();
  private final WarningHandler warningHandler = new WarningHandler();
  private boolean PlaceholderAPI;
  private final RTPLogger rtpLogger = new RTPLogger();
  private EditorClient editorBridge;

  @Override
  public void onEnable() {
    instance = this;
    registerDependencies();
    loadAll();
    try {
      editorBridge =
          new EditorClient(
              this,
              EditorSchema.load(this, "META-INF/editor-schema.json"),
              EditorClient.website(this, "META-INF/betterrtp-editor.properties"),
              (java.util.function.Consumer<Runnable>)
                  r -> Bukkit.getGlobalRegionScheduler().run(this, t -> r.run()),
              this::reload,
              me.SuperRonanCraft.BetterRTP.references.PermissionNode.EDITOR::check,
              () ->
                  me.SuperRonanCraft.BetterRTP.references
                      .file
                      .FileOther
                      .FILETYPE
                      .CONFIG
                      .getConfig()
                      .saveToString());
    } catch (IllegalArgumentException e) {
      // The embedded properties file may carry an unexpanded placeholder or a malformed
      // URL; that must not abort enablement. The online editor stays disabled (null bridge).
      getLogger()
          .warning("Invalid editor website, online config editor disabled: " + e.getMessage());
    }
    new Updater(this);
    new Metrics(this);
    listener.registerEvents(this);
    queue.registerEvents(this);
    try {
      new DepPlaceholderAPI().register();
    } catch (NoClassDefFoundError e) {
    }
    // No placeholder api :(
  }

  @Override
  public void onDisable() {
    RTP.getOperations().clear();
    playerDataManager.clear();
    if (editorBridge != null) editorBridge.close();
    invs.closeAll();
    queue.unload();
    rtpLogger.unload();
  }

  private void registerDependencies() {
    PlaceholderAPI = Bukkit.getPluginManager().isPluginEnabled("PlaceholderAPI");
  }

  @Override
  public boolean onCommand(CommandSender sendi, Command cmd, String label, String[] args) {
    try {
      this.cmd.commandExecuted(sendi, label, args);
    } catch (NullPointerException e) {
      e.printStackTrace();
      Message_RTP.sms(
          sendi, "&cERROR &7Seems like your Administrator did not update their language file!");
    }
    return true;
  }

  @Override
  public List<String> onTabComplete(
      CommandSender sender, Command command, String alias, String[] args) {
    return this.cmd.onTabComplete(sender, args);
  }

  public void reload(CommandSender sendi) {
    invs.closeAll();
    loadAll();
    MessagesCore.RELOAD.send(sendi);
  }

  // (Re)Load all plugin systems/files/cache
  private void loadAll() {
    RTP.getOperations().clear();
    playerDataManager.clear();
    for (org.bukkit.entity.Player player : Bukkit.getOnlinePlayers())
      playerDataManager.startSession(player);
    files.loadAll();
    settings.load();
    cooldowns.load();
    databaseHandler.load();
    rtpLogger.setup(this);
    invs.load();
    RTP.load();
    cmd.load();
    listener.load();
    eco.load();
    perms.register();
    queue.load();
  }

  public static void debug(String str) {
    getInstance().getLogger().info(str);
  }

  @java.lang.SuppressWarnings("all")
  public Permissions getPerms() {
    return this.perms;
  }

  @java.lang.SuppressWarnings("all")
  public DepEconomy getEco() {
    return this.eco;
  }

  @java.lang.SuppressWarnings("all")
  public Commands getCmd() {
    return this.cmd;
  }

  @java.lang.SuppressWarnings("all")
  public RTP getRTP() {
    return this.RTP;
  }

  @java.lang.SuppressWarnings("all")
  public static BetterRTP getInstance() {
    return BetterRTP.instance;
  }

  @java.lang.SuppressWarnings("all")
  public Files getFiles() {
    return this.files;
  }

  @java.lang.SuppressWarnings("all")
  public RTPInventories getInvs() {
    return this.invs;
  }

  @java.lang.SuppressWarnings("all")
  public PlayerInfo getPInfo() {
    return this.pInfo;
  }

  @java.lang.SuppressWarnings("all")
  public PlayerDataManager getPlayerDataManager() {
    return this.playerDataManager;
  }

  @java.lang.SuppressWarnings("all")
  public Settings getSettings() {
    return this.settings;
  }

  @java.lang.SuppressWarnings("all")
  public CooldownHandler getCooldowns() {
    return this.cooldowns;
  }

  @java.lang.SuppressWarnings("all")
  public QueueHandler getQueue() {
    return this.queue;
  }

  @java.lang.SuppressWarnings("all")
  public DatabaseHandler getDatabaseHandler() {
    return this.databaseHandler;
  }

  @java.lang.SuppressWarnings("all")
  public WarningHandler getWarningHandler() {
    return this.warningHandler;
  }

  @java.lang.SuppressWarnings("all")
  public boolean isPlaceholderAPI() {
    return this.PlaceholderAPI;
  }

  @java.lang.SuppressWarnings("all")
  public RTPLogger getRtpLogger() {
    return this.rtpLogger;
  }

  @java.lang.SuppressWarnings("all")
  public EditorClient getEditorBridge() {
    return this.editorBridge;
  }
}
