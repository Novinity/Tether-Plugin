package me.novinity.tether.commands.subcommands;

import me.novinity.tether.Tether;
import me.novinity.tether.commands.SubCommand;
import me.novinity.tether.utils.Retether;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.CommandSender;

public class SetEffectSC extends SubCommand {
    @Override
    public String getName() {
        return "seteffect";
    }

    @Override
    public String getDescription() {
        return "Set the effect of a player";
    }

    @Override
    public String getSyntax() {
        return "/tether seteffect <player> <effect>";
    }

    @Override
    public String getRequiredPermission() {
        return "tether.seteffect";
    }

    @Override
    public void perform(CommandSender sender, String[] args) {
        OfflinePlayer plr = Bukkit.getOfflinePlayer(args[1]);
        String effect = args[2];
        if (plr == null) {
            sender.sendMessage(ChatColor.RED + "Player not found!");
            return;
        }
        if (!effect.equals("speed") && !effect.equals("health") && !effect.equals("hov") &&
                !effect.equals("fire_resistance") && !effect.equals("haste") && !effect.equals("invis") && !effect.equals("water")) {
            sender.sendMessage(ChatColor.RED + "Invalid effect!");
            return;
        }

        Tether.getInstance().getConfig().set("playerEffects."+plr.getUniqueId().toString(), effect);
        Tether.getInstance().saveConfig();
        sender.sendMessage(ChatColor.GREEN + "Set the effect of " + plr.getName() + " to " + effect);
    }
}
