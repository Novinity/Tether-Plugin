package me.novinity.tether.commands.subcommands;

import me.novinity.tether.Tether;
import me.novinity.tether.commands.SubCommand;
import me.novinity.tether.utils.RegisterTether;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class RunIntro extends SubCommand {
    @Override
    public String getName() {
        return "runintro";
    }

    @Override
    public String getDescription() {
        return "Run the intro";
    }

    @Override
    public String getSyntax() {
        return "/tether runintro";
    }

    @Override
    public String getRequiredPermission() {
        return "";
    }

    @Override
    public void perform(CommandSender sender, String[] args) {
        if (sender instanceof Player player) {
            if (player.getName().equalsIgnoreCase("Novinity_")) {
                Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "/worldborder set 10000 30");
                Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "/graceperiod start");
            }
        }
    }
}
