package com.novinitygames.tether.commands.subcommands;

import com.novinitygames.tether.commands.SubCommand;
import com.novinitygames.tether.item.SeparatorItem;
import org.bukkit.ChatColor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

public class GiveItemSC extends SubCommand {
    @Override
    public String getName() {
        return "giveitem";
    }

    @Override
    public String getDescription() {
        return "Give yourself an item from the Tether plugin";
    }

    @Override
    public String getSyntax() {
        return "/tether giveitem <item> <amount>";
    }

    @Override
    public String getRequiredPermission() {
        return "tether.giveitem";
    }

    @Override
    public void perform(CommandSender sender, String[] args) {
        if (sender instanceof Player player) {
            if (args.length < 2) {
                sender.sendMessage(ChatColor.RED + "Usage: /tether giveitem <item> <amount>");
                return;
            }
            String item = args[1];
            int amount = 1;
            if (args.length >= 3) {
                try {
                    amount = Integer.parseInt(args[2]);
                } catch (NumberFormatException e) {}
            }

            ItemStack giving = null;
            switch (item) {
                case "separator":
                    giving = SeparatorItem.getNew(amount);
                    break;
            }

            if (giving != null) {
                player.getInventory().addItem(giving);
                player.sendMessage(ChatColor.GREEN + "Gave you " + amount + " of " + item);
            } else {
                player.sendMessage(ChatColor.RED + "You need to specify a valid item");
            }
        } else {
            sender.sendMessage(ChatColor.RED + "Only players can use this command.");
        }
    }
}
