package me.SuperRonanCraft.BetterRTP.references.settings;

import me.SuperRonanCraft.BetterRTP.references.depends.regionPlugins.REGIONPLUGINS;
import me.SuperRonanCraft.BetterRTP.BetterRTP;
import me.SuperRonanCraft.BetterRTP.references.file.FileOther;
import org.bukkit.Bukkit;
import java.util.logging.Level;

public class SoftDepends {
    void load() {
        for (REGIONPLUGINS plugin : REGIONPLUGINS.values()) registerPlugin(plugin);
    }

    public void registerPlugin(REGIONPLUGINS pl) {
        FileOther.FILETYPE config = BetterRTP.getInstance().getFiles().getType(FileOther.FILETYPE.CONFIG);
        String pre = "Settings.Respect.";
        pl.getPlugin().setRespecting(config.getBoolean(pre + pl.getSetting_name()));
        if (pl.getPlugin().isRespecting()) pl.getPlugin().setEnabled(Bukkit.getPluginManager().isPluginEnabled(pl.getPluginyml_name()));
        if (pl.getPlugin().isRespecting()) debug("Respecting `" + pl.getSetting_name() + "` was " + (pl.getPlugin().enabled ? "SUCCESSFULLY" : "NOT") + " registered");
    }


    public static class RegionPlugin {
        private boolean respecting;
        private boolean enabled;

        @java.lang.SuppressWarnings("all")
        public void setRespecting(final boolean respecting) {
            this.respecting = respecting;
        }

        @java.lang.SuppressWarnings("all")
        public void setEnabled(final boolean enabled) {
            this.enabled = enabled;
        }

        @java.lang.SuppressWarnings("all")
        public boolean isRespecting() {
            return this.respecting;
        }

        @java.lang.SuppressWarnings("all")
        public boolean isEnabled() {
            return this.enabled;
        }
    }

    private void debug(String str) {
        if (BetterRTP.getInstance().getSettings().isDebug()) BetterRTP.getInstance().getLogger().log(Level.INFO, str);
    }
}
