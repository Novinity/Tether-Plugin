package me.novinity.tether.commands.subcommands;

import me.novinity.tether.Tether;
import me.novinity.tether.commands.SubCommand;
import org.bukkit.ChatColor;
import org.bukkit.command.CommandSender;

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
        sender.sendMessage(ChatColor.translateAlternateColorCodes('&', Tether.PREFIX + "&aReloaded config!"));
    }
}
