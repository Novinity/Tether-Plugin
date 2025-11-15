package me.novinity.tether.commands.subcommands;

import me.novinity.tether.Tether;
import me.novinity.tether.commands.SubCommand;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.util.UUID;

public class CheckEffectSC extends SubCommand {
    @Override
    public String getName() {
        return "checkeffect";
    }

    @Override
    public String getDescription() {
        return "Check what effect you have";
    }

    @Override
    public String getSyntax() {
        return "/tether checkeffect [<player>]";
    }

    @Override
    public String getRequiredPermission() {
        return "";
    }

    @Override
    public void perform(CommandSender sender, String[] args) {
        if (args.length >= 2) {
            if (!sender.hasPermission("tether.checkeffectothers")) {
                sender.sendMessage(ChatColor.translateAlternateColorCodes('&', Tether.PREFIX + "&cYou do not have permission to check the tether of other players."));
                return;
            }
            OfflinePlayer other = Bukkit.getOfflinePlayer(args[1]);
            if (other != null) {
                try {
                    String effect = Tether.getInstance().getConfig().getString("playerEffects." + other.getUniqueId());
                    sender.sendMessage(ChatColor.translateAlternateColorCodes('&', Tether.PREFIX + "&6" + other.getName() + " &ahas the effect &6" + effect));
                } catch (Exception e) {
                    sender.sendMessage(ChatColor.RED + other.getName() + " does not have an effect.");
                }
            } else {
                sender.sendMessage(ChatColor.translateAlternateColorCodes('&', Tether.PREFIX + "&cThat player does not exist."));
            }
        } else {
            if (sender instanceof Player player) {
                try {
                    String effect = Tether.getInstance().getConfig().getString("playerEffects." + player.getUniqueId());
                    sender.sendMessage(ChatColor.translateAlternateColorCodes('&', Tether.PREFIX + "&aYour effect is &6" + effect));
                } catch (Exception e) {
                    sender.sendMessage(ChatColor.RED + "You do not have an effect.");
                }
            } else {
                sender.sendMessage(ChatColor.translateAlternateColorCodes('&', Tether.PREFIX + "&cOnly players can do this!"));
            }
        }
    }
}
