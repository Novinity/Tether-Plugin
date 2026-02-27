package com.novinitygames.tether.commands.subcommands;

import com.novinitygames.tether.commands.SubCommand;
import com.novinitygames.tether.data.DataManager;
import com.novinitygames.tether.service.TetherService;
import org.bukkit.command.CommandSender;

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
        DataManager.CONFIG.hasBegun = true;
        TetherService.ensureAllTethers();
    }
}
