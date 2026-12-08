package me.SuperRonanCraft.BetterRTPAddons;

import me.SuperRonanCraft.BetterRTP.references.PermissionCheck;

public enum PermissionNodeAddon implements PermissionCheck {
  PORTALS("addon.portals"),
  MAGICSTICK("addon.magicstick"),
  PARTY("addon.party");
  private final String node;

  PermissionNodeAddon(String node) {
    this.node = PermissionCheck.getPrefix() + node;
  }

  @Override
  public boolean isDev() {
    return false;
  }

  @java.lang.SuppressWarnings("all")
  public String getNode() {
    return this.node;
  }
}
