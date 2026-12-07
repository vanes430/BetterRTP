package me.SuperRonanCraft.BetterRTP.references.player.playerdata;

import me.SuperRonanCraft.BetterRTP.references.invs.RTP_INV_SETTINGS;
import org.bukkit.World;
import org.bukkit.inventory.Inventory;

public class PlayerData_Menus {
    private Inventory inv;
    RTP_INV_SETTINGS invType;
    World invWorld;
    RTP_INV_SETTINGS invNextInv;

    @java.lang.SuppressWarnings("all")
    public Inventory getInv() {
        return this.inv;
    }

    @java.lang.SuppressWarnings("all")
    public void setInv(final Inventory inv) {
        this.inv = inv;
    }

    @java.lang.SuppressWarnings("all")
    public RTP_INV_SETTINGS getInvType() {
        return this.invType;
    }

    @java.lang.SuppressWarnings("all")
    public void setInvType(final RTP_INV_SETTINGS invType) {
        this.invType = invType;
    }

    @java.lang.SuppressWarnings("all")
    public World getInvWorld() {
        return this.invWorld;
    }

    @java.lang.SuppressWarnings("all")
    public void setInvWorld(final World invWorld) {
        this.invWorld = invWorld;
    }

    @java.lang.SuppressWarnings("all")
    public RTP_INV_SETTINGS getInvNextInv() {
        return this.invNextInv;
    }

    @java.lang.SuppressWarnings("all")
    public void setInvNextInv(final RTP_INV_SETTINGS invNextInv) {
        this.invNextInv = invNextInv;
    }
}
