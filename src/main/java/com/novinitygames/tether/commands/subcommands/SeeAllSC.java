package com.novinitygames.tether.commands.subcommands;

import com.novinitygames.tether.Tether;
import com.novinitygames.tether.commands.SubCommand;
import com.novinitygames.tether.data.DataManager;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.CommandSender;

import java.util.ArrayList;
import java.util.Map;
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
        ArrayList<String> checked = new ArrayList<>();
        for (Map.Entry<String, String> entry : DataManager.CONFIG.tethers.entrySet()) {
            if (checked.contains(entry.getKey()) || checked.contains(entry.getValue())) continue;
            OfflinePlayer keyPlayer = Bukkit.getOfflinePlayer(UUID.fromString(entry.getKey()));
            if (keyPlayer != null) {
                OfflinePlayer valuePlayer = Bukkit.getOfflinePlayer(UUID.fromString(entry.getValue()));
                if (valuePlayer != null && valuePlayer.hasPlayedBefore()) {
                    sender.sendMessage(ChatColor.translateAlternateColorCodes('&', Tether.PREFIX + "&6" + keyPlayer.getName() + " &ais tethered to &6" + valuePlayer.getName()));
                } else {
                    sender.sendMessage(ChatColor.RED + keyPlayer.getName() + " does not have a tether.");
                }
            } else {
                sender.sendMessage(ChatColor.translateAlternateColorCodes('&', Tether.PREFIX + "&c" + keyPlayer + " does not exist."));
            }

            checked.add(entry.getKey());
            checked.add(entry.getValue());
        }
    }
}
