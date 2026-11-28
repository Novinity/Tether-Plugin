package dev.novinity.tether;

import dev.novinity.tether.commands.CommandManager;
import dev.novinity.tether.data.DataManager;
import dev.novinity.tether.item.SeparatorItem;
import dev.novinity.tether.listener.ActionListeners;
import dev.novinity.tether.listener.ConnectionListeners;
import dev.novinity.tether.service.IndicatorService;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.inventory.ShapedRecipe;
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

        registerEvents();

        SeparatorItem.registerRecipe();

        IndicatorService.Initialize();
    }

    @Override
    public void onDisable() {
        DataManager.save();
    }

    private void registerEvents() {
        getServer().getPluginManager().registerEvents(new ConnectionListeners(), this);
        getServer().getPluginManager().registerEvents(new ActionListeners(), this);
        getServer().getPluginManager().registerEvents(new SeparatorItem(), this);
    }

    public static Tether getInstance() {
        return instance;
    }
}
