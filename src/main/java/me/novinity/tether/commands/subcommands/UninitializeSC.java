package me.novinity.tether.commands.subcommands;

import me.novinity.tether.Tether;
import me.novinity.tether.commands.SubCommand;
import me.novinity.tether.utils.Tethers;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.CommandSender;

import java.util.ArrayList;

public class UninitializeSC extends SubCommand {
    @Override
    public String getName() {
        return "uninitialize";
    }

    @Override
    public String getDescription() {
        return "Uninitializes a player, causing them to re-get a tether";
    }

    @Override
    public String getSyntax() {
        return "/tether uninitialize <player>";
    }

    @Override
    public String getRequiredPermission() {
        return "tether.uninitialize";
    }

    @Override
    public void perform(CommandSender sender, String[] args) {
        if (args.length >= 2) {
            OfflinePlayer player = Bukkit.getOfflinePlayer(args[1]);
            if (player != null) {
                Tethers.Sever(player);
                ArrayList<String> initializedPlayers = (ArrayList<String>) Tether.getInstance().getConfig().getStringList("initializedPlayers");
                if (initializedPlayers.contains(player.getUniqueId().toString())) {
                    initializedPlayers.remove(player.getUniqueId().toString());
                    Tether.getInstance().getConfig().set("initializedPlayers", initializedPlayers);
                    Tether.getInstance().saveConfig();
                }
                sender.sendMessage(ChatColor.GREEN + "Uninitialized " + player.getName());
            } else {
                sender.sendMessage(ChatColor.RED + "Player not found");
            }
        } else {
            sender.sendMessage(ChatColor.RED + "Player argument required");
        }
    }
}
