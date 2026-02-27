package com.novinitygames.tether.commands.subcommands;

import com.novinitygames.tether.commands.SubCommand;
import com.novinitygames.tether.service.TetherService;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.CommandSender;

public class ForceSC extends SubCommand {
    @Override
    public String getName() {
        return "force";
    }

    @Override
    public String getDescription() {
        return "Force two people to be tethered";
    }

    @Override
    public String getSyntax() {
        return "/tether force";
    }

    @Override
    public String getRequiredPermission() {
        return "tether.force";
    }

    @Override
    public void perform(CommandSender sender, String[] args) {
        OfflinePlayer plr1 = Bukkit.getOfflinePlayer(args[1]);
        OfflinePlayer plr2 = Bukkit.getOfflinePlayer(args[2]);

        if (plr1 == null || plr2 == null) {
            sender.sendMessage(ChatColor.RED + "Invalid!");
            return;
        }

        if (plr1.isOnline() && plr2.isOnline()) {
            TetherService.CreateTether(plr1.getPlayer(), plr2.getPlayer());
        } else {
            TetherService.saveTether(plr1.getUniqueId().toString(), plr2.getUniqueId().toString());
        }
        sender.sendMessage(ChatColor.GREEN + "Tethered " + plr1.getName() + " and " + plr2.getName() + " together.");
    }
}
