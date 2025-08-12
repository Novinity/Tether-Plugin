package me.novinity.tether.commands.subcommands;

import me.novinity.tether.Tether;
import me.novinity.tether.commands.SubCommand;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.util.UUID;

public class CheckSC extends SubCommand {
    @Override
    public String getName() {
        return "check";
    }

    @Override
    public String getDescription() {
        return "Check who you're tethered to";
    }

    @Override
    public String getSyntax() {
        return "/tether check [<player>]";
    }

    @Override
    public String getRequiredPermission() {
        return "";
    }

    @Override
    public void perform(CommandSender sender, String[] args) {
        if (args.length >= 2) {
            if (!sender.hasPermission("tether.checkothers")) {
                sender.sendMessage(ChatColor.translateAlternateColorCodes('&', Tether.PREFIX + "&cYou do not have permission to check the tether of other players."));
                return;
            }
            OfflinePlayer other = Bukkit.getOfflinePlayer(args[1]);
            if (other != null) {
                try {
                    OfflinePlayer tether = Bukkit.getOfflinePlayer(UUID.fromString(Tether.getInstance().getConfig().getString("tethers." + other.getUniqueId())));
                    sender.sendMessage(ChatColor.translateAlternateColorCodes('&', Tether.PREFIX + "&6" + other.getName() + " &ais tethered to &6" + tether.getName()));
                } catch (Exception e) {
                    sender.sendMessage(ChatColor.RED + other.getName() + " does not have a tether.");
                }
            } else {
                sender.sendMessage(ChatColor.translateAlternateColorCodes('&', Tether.PREFIX + "&cThat player does not exist."));
            }
        } else {
            if (sender instanceof Player player) {
                try {
                    OfflinePlayer tether = Bukkit.getOfflinePlayer(UUID.fromString(Tether.getInstance().getConfig().getString("tethers." + player.getUniqueId())));
                    sender.sendMessage(ChatColor.translateAlternateColorCodes('&', Tether.PREFIX + "&aYou are tethered to &6" + tether.getName()));
                } catch (Exception e) {
                    sender.sendMessage(ChatColor.RED + "You do not have a tether.");
                }
            } else {
                sender.sendMessage(ChatColor.translateAlternateColorCodes('&', Tether.PREFIX + "&cOnly players can do this!"));
            }
        }
    }
}
