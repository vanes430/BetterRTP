package me.SuperRonanCraft.BetterRTPAddons.addons.rtpmenu;

import me.SuperRonanCraft.BetterRTPAddons.util.Files;

public class RTPMenu_Settings {
    private int refresh;
    private int lines;
    private String title;
    private Boolean autoCenter;

    void load(String prefix) {
        refresh = Files.FILETYPE.CONFIG.getInt(prefix + ".AutoRefresh");
        lines = Files.FILETYPE.CONFIG.getInt(prefix + ".Lines");
        title = Files.FILETYPE.CONFIG.getString(prefix + ".Title");
        autoCenter = Files.FILETYPE.CONFIG.getBoolean(prefix + ".AutoCenter");
    }

    @java.lang.SuppressWarnings("all")
    public int getRefresh() {
        return this.refresh;
    }

    @java.lang.SuppressWarnings("all")
    public int getLines() {
        return this.lines;
    }

    @java.lang.SuppressWarnings("all")
    public String getTitle() {
        return this.title;
    }

    @java.lang.SuppressWarnings("all")
    public Boolean getAutoCenter() {
        return this.autoCenter;
    }
}
