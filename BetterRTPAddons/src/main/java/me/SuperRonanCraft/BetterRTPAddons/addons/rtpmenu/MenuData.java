package me.SuperRonanCraft.BetterRTPAddons.addons.rtpmenu;

import org.bukkit.World;
import org.bukkit.inventory.Inventory;
import java.util.HashMap;

public class MenuData {
    Inventory menuInv;
    HashMap<Integer, World> worldSlots;

    @java.lang.SuppressWarnings("all")
    public Inventory getMenuInv() {
        return this.menuInv;
    }

    @java.lang.SuppressWarnings("all")
    public void setMenuInv(final Inventory menuInv) {
        this.menuInv = menuInv;
    }

    @java.lang.SuppressWarnings("all")
    public HashMap<Integer, World> getWorldSlots() {
        return this.worldSlots;
    }

    @java.lang.SuppressWarnings("all")
    public void setWorldSlots(final HashMap<Integer, World> worldSlots) {
        this.worldSlots = worldSlots;
    }
}
