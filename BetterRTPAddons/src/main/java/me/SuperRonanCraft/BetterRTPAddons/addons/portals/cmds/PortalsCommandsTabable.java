package me.SuperRonanCraft.BetterRTPAddons.addons.portals.cmds;

import java.util.List;
import me.SuperRonanCraft.BetterRTPAddons.addons.portals.AddonPortals;
import org.bukkit.command.CommandSender;

public interface PortalsCommandsTabable {

  List<String> tabComplete(CommandSender sendi, String[] args, AddonPortals addonPortals);
}
