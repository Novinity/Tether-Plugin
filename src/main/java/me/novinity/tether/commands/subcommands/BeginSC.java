package me.novinity.tether.commands.subcommands;

import me.novinity.tether.Tether;
import me.novinity.tether.commands.SubCommand;
import me.novinity.tether.utils.RegisterTether;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class BeginSC extends SubCommand {
    @Override
    public String getName() {
        return "begin";
    }

    @Override
    public String getDescription() {
        return "Begin the tethering";
    }

    @Override
    public String getSyntax() {
        return "/tether begin";
    }

    @Override
    public String getRequiredPermission() {
        return "tether.begin";
    }

    @Override
    public void perform(CommandSender sender, String[] args) {
        Tether.getInstance().getConfig().set("hasBegun", true);
        Tether.getInstance().saveConfig();
        RegisterTether.RegisterTethers();

        for (String username : Tether.getInstance().getConfig().getStringList("possiblePlayers")) {
            OfflinePlayer op = Bukkit.getOfflinePlayer(username);
            if (op.isOnline()) {
                RegisterTether.TetherSelectionDisplay(op.getPlayer(), null);
            }
        }
    }
}
