package me.novinity.tether.commands;


import me.novinity.tether.Properties;
import me.novinity.tether.Tether;
import me.novinity.tether.commands.subcommands.*;
import org.bukkit.ChatColor;
import org.bukkit.command.*;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

public class CommandManager implements TabCompleter, CommandExecutor {

    public ArrayList<SubCommand> subCommands = new ArrayList<>();

    public CommandManager() {
        subCommands.add(new BeginSC());
        subCommands.add(new HelpSC());
        subCommands.add(new ReloadSC());
        subCommands.add(new CheckSC());
        subCommands.add(new GiveItemSC());
        subCommands.add(new ForceSC());
        subCommands.add(new SeverSC());
        subCommands.add(new SeeAllSC());
        subCommands.add(new UninitializeSC());
        subCommands.add(new CheckEffectSC());
        subCommands.add(new SetEffectSC());
        subCommands.add(new ClearEffectSC());
    }

    public ArrayList<SubCommand> getSubCommands() {
        return subCommands;
    }

    @Override
    public @Nullable List<String> onTabComplete(@NotNull CommandSender sender, @NotNull Command command, @NotNull String s, @NotNull String[] args) {
        if (args.length == 1) {
            ArrayList<String> possibilities = new ArrayList<String>() {{
                for (SubCommand subCommand : subCommands) {
                    if (subCommand.getName().startsWith(args[0].toLowerCase())
                            && (subCommand.getRequiredPermission().isEmpty() || sender.hasPermission(subCommand.getRequiredPermission()))) {
                        add(subCommand.getName());
                    }
                }
            }};
            return new ArrayList<String>() {{
                for (String possibility : possibilities) {
                    if (possibility.startsWith(args[0].toLowerCase())) {
                        add(possibility);
                    }
                }
            }};
        } else if (args.length == 2) {
            if (args[0].toLowerCase().equalsIgnoreCase("giveitem")) {
                return new ArrayList<>() {{
                    add("lifecore");
                    add("experiencecore");
                    add("hungercore");
                    add("coreshard");
                    add("link");
                    add("tether");
                    add("separator");
                    add("syringe");
                    add("speed_syringe");
                    add("health_syringe");
                    add("hov_syringe");
                    add("fire_syringe");
                    add("haste_syringe");
                    add("invis_syringe");
                    add("water_syringe");
                }};
            }
        } else if (args.length == 3) {
            if (args[0].toLowerCase().equalsIgnoreCase("seteffect")) {
                return new ArrayList<>() {{
                    add("invis");
                    add("speed");
                    add("fire_resistance");
                    add("haste");
                    add("health");
                    add("hov");
                    add("water");
                }};
            }
        }

        return null;
    }

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String s, @NotNull String[] args) {
        if (args.length > 0) {
            for (int i = 0; i < getSubCommands().size(); i++) {
                if (args[0].equalsIgnoreCase(getSubCommands().get(i).getName())) {
                    if (getSubCommands().get(i).getRequiredPermission().isEmpty() || sender.hasPermission(getSubCommands().get(i).getRequiredPermission())) {
                        getSubCommands().get(i).perform(sender, args);
                    } else {
                        sender.sendMessage(ChatColor.RED + "Command does not exist!");
                    }
                }
            }
        } else if (args.length == 0) {
            sender.sendMessage(Tether.PREFIX + ChatColor.translateAlternateColorCodes('&',
                    "&aVersion " + Properties.getProperty("version")));
        }

        return true;
    }
}
