package me.SuperRonanCraft.BetterRTPAddons.addons.parties.cmds;

import java.util.List;
import me.SuperRonanCraft.BetterRTPAddons.addons.parties.AddonParty;
import org.bukkit.command.CommandSender;

public interface PartyCommandsTabable {

  List<String> tabComplete(CommandSender sendi, String[] args, AddonParty addon);
}
