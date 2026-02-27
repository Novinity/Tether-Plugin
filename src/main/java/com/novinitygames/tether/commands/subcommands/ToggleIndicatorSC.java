package com.novinitygames.tether.commands.subcommands;

import com.novinitygames.tether.Tether;
import com.novinitygames.tether.commands.SubCommand;
import com.novinitygames.tether.data.DataManager;
import org.bukkit.ChatColor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class ToggleIndicatorSC extends SubCommand {
    @Override
    public String getName() {
        return "toggleindicator";
    }

    @Override
    public String getDescription() {
        return "Toggles the Tether indicator above your hotbar.";
    }

    @Override
    public String getSyntax() {
        return "/tether toggleindicator";
    }

    @Override
    public String getRequiredPermission() {
        return "";
    }

    @Override
    public void perform(CommandSender sender, String[] args) {
        if (sender instanceof Player player) {
            if (DataManager.CONFIG.tetherIndicatorDisabled.contains(player.getUniqueId().toString())) {
                DataManager.CONFIG.tetherIndicatorDisabled.remove(player.getUniqueId().toString());
                player.sendMessage(ChatColor.translateAlternateColorCodes('&', Tether.PREFIX + "&aToggled indicator on."));
            } else {
                DataManager.CONFIG.tetherIndicatorDisabled.add(player.getUniqueId().toString());
                player.sendMessage(ChatColor.translateAlternateColorCodes('&', Tether.PREFIX + "&cToggled indicator off."));
            }
        } else {
            sender.sendMessage(ChatColor.RED + "Only players can execute this command.");
        }
    }
}
