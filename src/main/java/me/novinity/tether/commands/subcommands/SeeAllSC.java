package me.novinity.tether.commands.subcommands;

import me.novinity.tether.Tether;
import me.novinity.tether.commands.SubCommand;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.util.UUID;

public class SeeAllSC extends SubCommand {
    @Override
    public String getName() {
        return "seeall";
    }

    @Override
    public String getDescription() {
        return "Check who everyone is tethered to";
    }

    @Override
    public String getSyntax() {
        return "/tether seeall";
    }

    @Override
    public String getRequiredPermission() {
        return "";
    }

    @Override
    public void perform(CommandSender sender, String[] args) {
        if (!sender.hasPermission("tether.seeall")) {
            sender.sendMessage(ChatColor.translateAlternateColorCodes('&', Tether.PREFIX + "&cYou do not have permission to check the tether of other players."));
            return;
        }
        for (String s : Tether.getInstance().getConfig().getStringList("possiblePlayers")) {
            OfflinePlayer other = Bukkit.getOfflinePlayer(s);
            if (other != null) {
                try {
                    OfflinePlayer tether = Bukkit.getOfflinePlayer(UUID.fromString(Tether.getInstance().getConfig().getString("tethers." + other.getUniqueId())));
                    sender.sendMessage(ChatColor.translateAlternateColorCodes('&', Tether.PREFIX + "&6" + other.getName() + " &ais tethered to &6" + tether.getName()));
                } catch (Exception e) {
                    sender.sendMessage(ChatColor.RED + other.getName() + " does not have a tether.");
                }
            } else {
                sender.sendMessage(ChatColor.translateAlternateColorCodes('&', Tether.PREFIX + "&c" + s + " does not exist."));
            }
        }
    }
}
