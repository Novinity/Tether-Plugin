package com.novinitygames.tether.commands.subcommands;

import com.novinitygames.tether.Tether;
import com.novinitygames.tether.commands.SubCommand;
import com.novinitygames.tether.data.DataManager;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class ReloadSC extends SubCommand {
    @Override
    public String getName() {
        return "reload";
    }

    @Override
    public String getDescription() {
        return "Reload the config";
    }

    @Override
    public String getSyntax() {
        return "/tether reload";
    }

    @Override
    public String getRequiredPermission() {
        return "tether.reload";
    }

    @Override
    public void perform(CommandSender sender, String[] args) {
        Tether.getInstance().reloadConfig();
        DataManager.load();

        for (Player plr : Bukkit.getOnlinePlayers()) {
            plr.kickPlayer(ChatColor.RED + "Reloading config. Please rejoin.");
        }
        sender.sendMessage(ChatColor.translateAlternateColorCodes('&', Tether.PREFIX + "&aReloaded config!"));
    }
}
