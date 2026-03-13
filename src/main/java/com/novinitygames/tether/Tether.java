package com.novinitygames.tether;

import com.novinitygames.tether.commands.CommandManager;
import com.novinitygames.tether.data.DataManager;
import com.novinitygames.tether.item.SeparatorItem;
import com.novinitygames.tether.listener.ActionListeners;
import com.novinitygames.tether.listener.ConnectionListeners;
import com.novinitygames.tether.service.IndicatorService;
import org.bukkit.Bukkit;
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

        getServer().getPluginManager().registerEvents(new ConnectionListeners(), this);
        getServer().getPluginManager().registerEvents(new ActionListeners(), this);

        getServer().getPluginManager().registerEvents(new SeparatorItem(), this);

        ShapedRecipe separatorRecipe = new ShapedRecipe(new NamespacedKey("tether", "separator"), SeparatorItem.getNew(1));
        separatorRecipe.shape("DTD", "WSW", "DTD");
        separatorRecipe.setIngredient('D', Material.DIAMOND);
        separatorRecipe.setIngredient('W', Material.WITHER_SKELETON_SKULL);
        separatorRecipe.setIngredient('S', Material.SHEARS);
        separatorRecipe.setIngredient('T', Material.TOTEM_OF_UNDYING);

        getServer().addRecipe(separatorRecipe);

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
