package me.SuperRonanCraft.BetterRTPAddons;

import com.ronanplugins.bettersync.editor.EditorClient;
import com.ronanplugins.bettersync.editor.EditorSchema;
import me.SuperRonanCraft.BetterRTPAddons.util.Files;
import me.SuperRonanCraft.BetterRTPAddons.util.ReloadListener;
import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;

public class Main extends JavaPlugin {
    private static Main instance;
    private final AddonsHandler addonsHandler = new AddonsHandler();
    private final Files files = new Files();
    public final AddonMessages msgs = new AddonMessages();
    private final ReloadListener reloadListener = new ReloadListener();
    private EditorClient editorBridge;

    public boolean canEdit(org.bukkit.command.CommandSender sender) {
        return !(sender instanceof org.bukkit.entity.Player) || sender.hasPermission("betterrtp.addon.editor");
    }

    @Override
    public void onEnable() {
        instance = this;
        Bukkit.getPluginManager().registerEvents(reloadListener, this);
        load();
        editorBridge = new EditorClient(this, EditorSchema.load(this, "META-INF/editor-schema.json"), EditorClient.website(this, "META-INF/betterrtp-addons-editor.properties"), (java.util.function.Consumer<Runnable>) r -> Bukkit.getGlobalRegionScheduler().run(this, t -> r.run()), sender -> load(), this::canEdit, () -> Files.FILETYPE.CONFIG.getConfig().saveToString());
    }

    @Override
    public void onDisable() {
        try {
            if (editorBridge != null) editorBridge.close();
        } finally {
            addonsHandler.unload();
        }
    }

    public void load() {
        files.load();
        addonsHandler.load();
    }

    @java.lang.SuppressWarnings("all")
    public static Main getInstance() {
        return Main.instance;
    }

    @java.lang.SuppressWarnings("all")
    public AddonsHandler getAddonsHandler() {
        return this.addonsHandler;
    }

    @java.lang.SuppressWarnings("all")
    public Files getFiles() {
        return this.files;
    }

    @java.lang.SuppressWarnings("all")
    public EditorClient getEditorBridge() {
        return this.editorBridge;
    }
}
