package me.novinity.tether.commands.subcommands;

import me.novinity.tether.Tether;
import me.novinity.tether.commands.SubCommand;
import me.novinity.tether.utils.RegisterTether;
import me.novinity.tether.utils.Retether;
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

        Retether.RetetherSpecific(plr1, plr2);
        sender.sendMessage(ChatColor.GREEN + "Tethered " + plr1.getName() + " and " + plr2.getName() + " together.");
    }
}
