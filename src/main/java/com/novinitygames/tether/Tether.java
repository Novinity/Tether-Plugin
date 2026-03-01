package com.novinitygames.tether;

import com.novinitygames.tether.commands.CommandManager;
import com.novinitygames.tether.data.DataManager;
import com.novinitygames.tether.listener.ActionListeners;
import com.novinitygames.tether.listener.ConnectionListeners;
import com.novinitygames.tether.service.IndicatorService;
import org.bukkit.plugin.java.JavaPlugin;

public final class Tether extends JavaPlugin {

    private static Tether instance;
    public static final String PREFIX = "&4[&cTether&4] ";

    CommandManager commandManager;

    @Override
    public void onEnable() {
        instance = this;

        getConfig().options().copyDefaults(true);
        saveDefaultConfig();

        DataManager.load();
        DataManager.saveInterval();

        commandManager = new CommandManager();
        getCommand("tether").setExecutor(commandManager);
        getCommand("tether").setTabCompleter(commandManager);

        getServer().getPluginManager().registerEvents(new ConnectionListeners(), this);
        getServer().getPluginManager().registerEvents(new ActionListeners(), this);

        IndicatorService.Initialize();
    }

    @Override
    public void onDisable() {
        DataManager.save();
    }

    public static Tether getInstance() {
        return instance;
    }
}
