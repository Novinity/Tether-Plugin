package dev.novinity.tether.commands.subcommands;

import dev.novinity.tether.Tether;
import dev.novinity.tether.commands.SubCommand;
import dev.novinity.tether.data.DataManager;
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
