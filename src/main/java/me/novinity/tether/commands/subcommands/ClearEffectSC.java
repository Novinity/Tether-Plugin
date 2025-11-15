package me.novinity.tether.commands.subcommands;

import me.novinity.tether.Tether;
import me.novinity.tether.commands.SubCommand;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.CommandSender;

public class ClearEffectSC extends SubCommand {
    @Override
    public String getName() {
        return "cleareffect";
    }

    @Override
    public String getDescription() {
        return "Clear the effect of a player";
    }

    @Override
    public String getSyntax() {
        return "/tether cleareffect <player>";
    }

    @Override
    public String getRequiredPermission() {
        return "tether.cleareffect";
    }

    @Override
    public void perform(CommandSender sender, String[] args) {
        OfflinePlayer plr = Bukkit.getOfflinePlayer(args[1]);
        if (plr == null) {
            sender.sendMessage(ChatColor.RED + "Player not found!");
            return;
        }

        Tether.getInstance().getConfig().set("playerEffects."+plr.getUniqueId().toString(), null);
        Tether.getInstance().saveConfig();
        sender.sendMessage(ChatColor.GREEN + "Cleared the effect of " + plr.getName());
    }
}
