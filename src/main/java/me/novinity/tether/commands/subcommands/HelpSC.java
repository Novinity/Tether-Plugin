package me.novinity.tether.commands.subcommands;

import me.novinity.tether.Tether;
import me.novinity.tether.commands.SubCommand;
import org.bukkit.command.CommandSender;

public class HelpSC extends SubCommand {
    @Override
    public String getName() {
        return "help";
    }

    @Override
    public String getDescription() {
        return "Give a list of subcommands";
    }

    @Override
    public String getSyntax() {
        return "/tether help";
    }

    @Override
    public String getRequiredPermission() {
        return "tether.help";
    }

    @Override
    public void perform(CommandSender sender, String[] args) {
        sender.sendMessage("------------------");
        for (int i = 0; i < Tether.getInstance().getCommandManager().getSubCommands() .size(); i++) {
            sender.sendMessage(Tether.getInstance().getCommandManager().getSubCommands().get(i).getSyntax() + " - " +
                    Tether.getInstance().getCommandManager().getSubCommands().get(i).getDescription());
        }
        sender.sendMessage("------------------");
    }
}
