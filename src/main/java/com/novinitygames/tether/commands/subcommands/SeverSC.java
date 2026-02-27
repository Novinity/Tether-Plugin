package com.novinitygames.tether.commands.subcommands;

import com.novinitygames.tether.commands.SubCommand;
import com.novinitygames.tether.service.TetherService;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.CommandSender;

public class SeverSC extends SubCommand {
    @Override
    public String getName() {
        return "sever";
    }

    @Override
    public String getDescription() {
        return "Sever a player's tether";
    }

    @Override
    public String getSyntax() {
        return "/tether sever <player>";
    }

    @Override
    public String getRequiredPermission() {
        return "tether.sever";
    }

    @Override
    public void perform(CommandSender sender, String[] args) {
        if (args.length >= 2) {
            OfflinePlayer player = Bukkit.getOfflinePlayer(args[1]);
            if (player != null) {
                TetherService.SeverTether(player.getUniqueId().toString());
                sender.sendMessage(ChatColor.GREEN + "Severed " + player.getName() + "'s tether");

                TetherService.ensureAllTethers();
            } else {
                sender.sendMessage(ChatColor.RED + "Player not found");
            }
        } else {
            sender.sendMessage(ChatColor.RED + "Player argument required");
        }
    }
}
