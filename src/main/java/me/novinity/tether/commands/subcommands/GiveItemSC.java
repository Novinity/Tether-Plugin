package me.novinity.tether.commands.subcommands;

import me.novinity.tether.commands.SubCommand;
import me.novinity.tether.utils.ItemUtils;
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
                case "lifecore":
                    p.getInventory().addItem(ItemUtils.getLifeCoreItem(1));
                    break;
                case "experiencecore":
                    p.getInventory().addItem(ItemUtils.getExperienceCoreItem(1));
                    break;
                case "hungercore":
                    p.getInventory().addItem(ItemUtils.getHungerCoreItem(1));
                    break;
                case "coreshard":
                    p.getInventory().addItem(ItemUtils.getCoreShard(1));
                    break;
                case "link":
                    p.getInventory().addItem(ItemUtils.getLinkItem(1));
                    break;
                case "tether":
                    p.getInventory().addItem(ItemUtils.getTetherItem(1));
                    break;
                case "separator":
                    p.getInventory().addItem(ItemUtils.getSeparator(1));
                    break;
                case "syringe":
                    p.getInventory().addItem(ItemUtils.getSyringeItem(1));
                    break;
            }
        }
    }
}
