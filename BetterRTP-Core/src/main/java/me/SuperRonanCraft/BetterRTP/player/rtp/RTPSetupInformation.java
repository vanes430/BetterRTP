package me.SuperRonanCraft.BetterRTP.player.rtp;

import org.jetbrains.annotations.NotNull;
import me.SuperRonanCraft.BetterRTP.references.rtpinfo.worlds.WorldLocation;
import org.bukkit.World;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.Nullable;
import java.util.List;

public class RTPSetupInformation {
    //Will provide information to setup an RTP attempt
    private World world;
    @NotNull
    private final CommandSender sender;
    @Nullable
    private final Player player;
    private final boolean personalized;
    @Nullable
    private List<String> biomes;
    @Nullable
    private WorldLocation location;
    @Nullable
    private final RTP_TYPE rtp_type;
    private final RTP_PlayerInfo playerInfo;

    public RTPSetupInformation(@Nullable World world, @NotNull CommandSender sender, @Nullable Player player, boolean personalized) {
        this(world, sender, player, personalized, null, false, null, null);
        if (sender == null) {
            throw new java.lang.NullPointerException("sender is marked non-null but is null");
        }
    }

    public RTPSetupInformation(@Nullable World world, @NotNull CommandSender sender, @Nullable Player player, boolean personalized, @Nullable List<String> biomes, boolean delay, @Nullable RTP_TYPE rtp_type, @Nullable WorldLocation location) {
        this(world, sender, player, personalized, biomes, delay, rtp_type, location, true);
        if (sender == null) {
            throw new java.lang.NullPointerException("sender is marked non-null but is null");
        }
    }

    public RTPSetupInformation(@Nullable World world, @NotNull CommandSender sender, @Nullable Player player, boolean personalized, @Nullable List<String> biomes, boolean delay, @Nullable RTP_TYPE rtp_type, @Nullable WorldLocation location, boolean cooldown) {
        this(world, sender, player, personalized, biomes, rtp_type, location, new RTP_PlayerInfo(delay, cooldown));
        if (sender == null) {
            throw new java.lang.NullPointerException("sender is marked non-null but is null");
        }
    }

    public RTPSetupInformation(@Nullable World world, @NotNull CommandSender sender, @Nullable Player player, boolean personalized, @Nullable List<String> biomes, @Nullable RTP_TYPE rtp_type, @Nullable WorldLocation location, RTP_PlayerInfo playerInfo) {
        if (sender == null) {
            throw new java.lang.NullPointerException("sender is marked non-null but is null");
        }
        this.world = world;
        this.sender = sender;
        this.player = player;
        this.personalized = personalized;
        this.biomes = biomes;
        this.rtp_type = rtp_type;
        this.location = location;
        if (this.world == null) {
            if (player != null) this.world = player.getWorld();
        }
        this.playerInfo = playerInfo;
    }

    @java.lang.SuppressWarnings("all")
    public World getWorld() {
        return this.world;
    }

    @java.lang.SuppressWarnings("all")
    public void setWorld(final World world) {
        this.world = world;
    }

    @NotNull
    @java.lang.SuppressWarnings("all")
    public CommandSender getSender() {
        return this.sender;
    }

    @Nullable
    @java.lang.SuppressWarnings("all")
    public Player getPlayer() {
        return this.player;
    }

    @java.lang.SuppressWarnings("all")
    public boolean isPersonalized() {
        return this.personalized;
    }

    @Nullable
    @java.lang.SuppressWarnings("all")
    public List<String> getBiomes() {
        return this.biomes;
    }

    @java.lang.SuppressWarnings("all")
    public void setBiomes(@Nullable final List<String> biomes) {
        this.biomes = biomes;
    }

    @Nullable
    @java.lang.SuppressWarnings("all")
    public WorldLocation getLocation() {
        return this.location;
    }

    @java.lang.SuppressWarnings("all")
    public void setLocation(@Nullable final WorldLocation location) {
        this.location = location;
    }

    @Nullable
    @java.lang.SuppressWarnings("all")
    public RTP_TYPE getRtp_type() {
        return this.rtp_type;
    }

    @java.lang.SuppressWarnings("all")
    public RTP_PlayerInfo getPlayerInfo() {
        return this.playerInfo;
    }
}
