package me.SuperRonanCraft.BetterRTP.references.settings;

import me.SuperRonanCraft.BetterRTP.references.file.FileOther;

public class Settings {
    private boolean debug;
    private boolean delayEnabled;
    private int delayTime;
    private boolean rtpOnFirstJoin_Enabled;
    private String rtpOnFirstJoin_World;
    private boolean rtpOnFirstJoin_SetAsRespawn;
    private boolean statusMessages; //Send more information about rtp
    private int preloadRadius; //Amount of chunks to load around a safe rtp location (clamped (0 - 16))
    //Dependencies
    private final SoftDepends depends = new SoftDepends();
    private boolean protocolLibSounds;
    private boolean locationEnabled;
    private boolean useLocationIfAvailable;
    private boolean locationNeedPermission;
    private boolean useLocationsInSameWorld;
    private boolean permissionGroupEnabled;
    private boolean queueEnabled;
    //Placeholders
    private String placeholder_true;
    private String placeholder_nopermission;
    private String placeholder_cooldown;
    private String placeholder_balance;
    private String placeholder_hunger;
    private String placeholder_timeDays;
    private String placeholder_timeHours;
    private String placeholder_timeMinutes;
    private String placeholder_timeSeconds;
    private String placeholder_timeZero;
    private String placeholder_timeInf;
    private String placeholder_timeSeparator_middle;
    private String placeholder_timeSeparator_last;

    public void load() {
        //Load Settings
        FileOther.FILETYPE config = FileOther.FILETYPE.CONFIG;
        debug = config.getBoolean("Settings.Debugger");
        delayEnabled = config.getBoolean("Settings.Delay.Enabled");
        delayTime = config.getInt("Settings.Delay.Time");
        rtpOnFirstJoin_Enabled = config.getBoolean("Settings.RtpOnFirstJoin.Enabled");
        rtpOnFirstJoin_World = config.getString("Settings.RtpOnFirstJoin.World");
        rtpOnFirstJoin_SetAsRespawn = config.getBoolean("Settings.RtpOnFirstJoin.SetAsRespawn");
        preloadRadius = config.getInt("Settings.PreloadRadius");
        statusMessages = config.getBoolean("Settings.StatusMessages");
        permissionGroupEnabled = config.getBoolean("PermissionGroup.Enabled");
        queueEnabled = config.getBoolean("Settings.Queue.Enabled");
        protocolLibSounds = FileOther.FILETYPE.EFFECTS.getBoolean("Sounds.ProtocolLibSound");
        locationEnabled = FileOther.FILETYPE.LOCATIONS.getBoolean("Enabled");
        useLocationIfAvailable = FileOther.FILETYPE.LOCATIONS.getBoolean("UseLocationIfAvailable");
        locationNeedPermission = FileOther.FILETYPE.LOCATIONS.getBoolean("RequirePermission");
        useLocationsInSameWorld = FileOther.FILETYPE.LOCATIONS.getBoolean("UseLocationsInSameWorld");
        //Placeholders
        placeholder_true = FileOther.FILETYPE.PLACEHOLDERS.getString("Config.CanRTP.Success");
        placeholder_nopermission = FileOther.FILETYPE.PLACEHOLDERS.getString("Config.CanRTP.NoPermission");
        placeholder_cooldown = FileOther.FILETYPE.PLACEHOLDERS.getString("Config.CanRTP.Cooldown");
        placeholder_balance = FileOther.FILETYPE.PLACEHOLDERS.getString("Config.CanRTP.Price");
        placeholder_hunger = FileOther.FILETYPE.PLACEHOLDERS.getString("Config.CanRTP.Hunger");
        placeholder_timeDays = FileOther.FILETYPE.PLACEHOLDERS.getString("Config.TimeFormat.Days");
        placeholder_timeHours = FileOther.FILETYPE.PLACEHOLDERS.getString("Config.TimeFormat.Hours");
        placeholder_timeMinutes = FileOther.FILETYPE.PLACEHOLDERS.getString("Config.TimeFormat.Minutes");
        placeholder_timeSeconds = FileOther.FILETYPE.PLACEHOLDERS.getString("Config.TimeFormat.Seconds");
        placeholder_timeZero = FileOther.FILETYPE.PLACEHOLDERS.getString("Config.TimeFormat.ZeroAll");
        placeholder_timeInf = FileOther.FILETYPE.PLACEHOLDERS.getString("Config.TimeFormat.Infinite");
        placeholder_timeSeparator_middle = FileOther.FILETYPE.PLACEHOLDERS.getString("Config.TimeFormat.Separator.Middle");
        placeholder_timeSeparator_last = FileOther.FILETYPE.PLACEHOLDERS.getString("Config.TimeFormat.Separator.Last");
        depends.load();
    }

    public SoftDepends getsDepends() {
        return depends;
    }

    @java.lang.SuppressWarnings("all")
    public boolean isDebug() {
        return this.debug;
    }

    @java.lang.SuppressWarnings("all")
    public boolean isDelayEnabled() {
        return this.delayEnabled;
    }

    @java.lang.SuppressWarnings("all")
    public int getDelayTime() {
        return this.delayTime;
    }

    @java.lang.SuppressWarnings("all")
    public boolean isRtpOnFirstJoin_Enabled() {
        return this.rtpOnFirstJoin_Enabled;
    }

    @java.lang.SuppressWarnings("all")
    public String getRtpOnFirstJoin_World() {
        return this.rtpOnFirstJoin_World;
    }

    @java.lang.SuppressWarnings("all")
    public boolean isRtpOnFirstJoin_SetAsRespawn() {
        return this.rtpOnFirstJoin_SetAsRespawn;
    }

    @java.lang.SuppressWarnings("all")
    public boolean isStatusMessages() {
        return this.statusMessages;
    }

    @java.lang.SuppressWarnings("all")
    public int getPreloadRadius() {
        return this.preloadRadius;
    }

    @java.lang.SuppressWarnings("all")
    public boolean isProtocolLibSounds() {
        return this.protocolLibSounds;
    }

    @java.lang.SuppressWarnings("all")
    public boolean isLocationEnabled() {
        return this.locationEnabled;
    }

    @java.lang.SuppressWarnings("all")
    public boolean isUseLocationIfAvailable() {
        return this.useLocationIfAvailable;
    }

    @java.lang.SuppressWarnings("all")
    public boolean isLocationNeedPermission() {
        return this.locationNeedPermission;
    }

    @java.lang.SuppressWarnings("all")
    public boolean isUseLocationsInSameWorld() {
        return this.useLocationsInSameWorld;
    }

    @java.lang.SuppressWarnings("all")
    public boolean isPermissionGroupEnabled() {
        return this.permissionGroupEnabled;
    }

    @java.lang.SuppressWarnings("all")
    public boolean isQueueEnabled() {
        return this.queueEnabled;
    }

    @java.lang.SuppressWarnings("all")
    public String getPlaceholder_true() {
        return this.placeholder_true;
    }

    @java.lang.SuppressWarnings("all")
    public String getPlaceholder_nopermission() {
        return this.placeholder_nopermission;
    }

    @java.lang.SuppressWarnings("all")
    public String getPlaceholder_cooldown() {
        return this.placeholder_cooldown;
    }

    @java.lang.SuppressWarnings("all")
    public String getPlaceholder_balance() {
        return this.placeholder_balance;
    }

    @java.lang.SuppressWarnings("all")
    public String getPlaceholder_hunger() {
        return this.placeholder_hunger;
    }

    @java.lang.SuppressWarnings("all")
    public String getPlaceholder_timeDays() {
        return this.placeholder_timeDays;
    }

    @java.lang.SuppressWarnings("all")
    public String getPlaceholder_timeHours() {
        return this.placeholder_timeHours;
    }

    @java.lang.SuppressWarnings("all")
    public String getPlaceholder_timeMinutes() {
        return this.placeholder_timeMinutes;
    }

    @java.lang.SuppressWarnings("all")
    public String getPlaceholder_timeSeconds() {
        return this.placeholder_timeSeconds;
    }

    @java.lang.SuppressWarnings("all")
    public String getPlaceholder_timeZero() {
        return this.placeholder_timeZero;
    }

    @java.lang.SuppressWarnings("all")
    public String getPlaceholder_timeInf() {
        return this.placeholder_timeInf;
    }

    @java.lang.SuppressWarnings("all")
    public String getPlaceholder_timeSeparator_middle() {
        return this.placeholder_timeSeparator_middle;
    }

    @java.lang.SuppressWarnings("all")
    public String getPlaceholder_timeSeparator_last() {
        return this.placeholder_timeSeparator_last;
    }
}
