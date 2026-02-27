package com.novinitygames.tether.commands.subcommands;

import com.novinitygames.tether.commands.SubCommand;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class GiveItemSC extends SubCommand {
    @Override
    public String getName() {
        return "giveitem";
    }

    @Override
    public String getDescription() {
        return "Give yourself a custom item from the Tether plugin";
    }

    @Override
    public String getSyntax() {
        return "/tether giveitem <item>";
    }

    @Override
    public String getRequiredPermission() {
        return "tether.giveitem";
    }

    @Override
    public void perform(CommandSender sender, String[] args) {
        if (sender instanceof Player p) {
            switch (args[1].toLowerCase()) {
                case "tether":
//                    p.getInventory().addItem(ItemUtils.getTetherItem(1));
                    break;
            }
        }
    }
}
