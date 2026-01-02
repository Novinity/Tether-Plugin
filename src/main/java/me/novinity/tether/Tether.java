package me.novinity.tether;

import me.novinity.tether.checks.PlayerInvChecks;
import me.novinity.tether.checks.PlayerProximityChecks;
import me.novinity.tether.commands.CommandManager;
import me.novinity.tether.data.PlayerData;
import me.novinity.tether.listeners.PlayerListeners;
import me.novinity.tether.utils.ItemUtils;
import me.novinity.tether.utils.RegisterTether;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.ShapedRecipe;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class Tether extends JavaPlugin {

    private static Tether instance;
    private static CommandManager commandManager;

    public static final String PREFIX = "&8[&c&lTETHER&8] &f";

    public static Map<Player, PlayerData> playerDataMap = new HashMap<>();

    @Override
    public void onEnable() {
        // Plugin startup logic
        instance = this;

        getConfig().options().copyDefaults(true);
        saveDefaultConfig();

        commandManager = new CommandManager();

        getCommand("tether").setExecutor(commandManager);
        getCommand("tether").setTabCompleter(commandManager);

        RegisterTether.RegisterTethers();

        getServer().getPluginManager().registerEvents(new PlayerListeners(), this);

        ShapedRecipe lifeCoreRecipe = new ShapedRecipe(new NamespacedKey(this, "life_core"), ItemUtils.getLifeCoreItem(1));
        lifeCoreRecipe.shape("RTR", "TCT", "RTR");
        lifeCoreRecipe.setIngredient('C', Material.POPPED_CHORUS_FRUIT); // CORE SHARD
        lifeCoreRecipe.setIngredient('T', Material.TOTEM_OF_UNDYING);
        lifeCoreRecipe.setIngredient('R', Material.REDSTONE_BLOCK);

        ShapedRecipe experienceCoreRecipe = new ShapedRecipe(new NamespacedKey(this, "experience_core"), ItemUtils.getExperienceCoreItem(1));
        experienceCoreRecipe.shape("BEB", "ECE", "BEB");
        experienceCoreRecipe.setIngredient('C', Material.POPPED_CHORUS_FRUIT); // CORE SHARD
        experienceCoreRecipe.setIngredient('E', Material.EXPERIENCE_BOTTLE);
        experienceCoreRecipe.setIngredient('B', Material.EMERALD_BLOCK);

        ShapedRecipe hungerCoreRecipe = new ShapedRecipe(new NamespacedKey(this, "hunger_core"), ItemUtils.getHungerCoreItem(1));
        hungerCoreRecipe.shape("BGB", "GCG", "BGB");
        hungerCoreRecipe.setIngredient('C', Material.POPPED_CHORUS_FRUIT); // CORE SHARD
        hungerCoreRecipe.setIngredient('G', Material.GOLDEN_CARROT);
        hungerCoreRecipe.setIngredient('B', Material.GOLD_BLOCK);

        ShapedRecipe linkRecipe = new ShapedRecipe(new NamespacedKey(this, "link_item"), ItemUtils.getLinkItem(1));
        linkRecipe.shape("DCD", "CSC", "DCD");
        linkRecipe.setIngredient('D', Material.DIAMOND);
        linkRecipe.setIngredient('C', Material.CHAIN);
        linkRecipe.setIngredient('S', Material.STRING);

        ShapedRecipe coreShardRecipe = new ShapedRecipe(new NamespacedKey(this, "core_shard"), ItemUtils.getCoreShard(1));
        coreShardRecipe.shape("SCS", "CNC", "SCS");
        coreShardRecipe.setIngredient('N', Material.NETHER_STAR);
        coreShardRecipe.setIngredient('C', Material.CHAIN);
        coreShardRecipe.setIngredient('S', Material.STRING);

        ShapedRecipe tetherRecipe = new ShapedRecipe(new NamespacedKey(this, "tether_item"), ItemUtils.getTetherItem(2));
        tetherRecipe.shape("L1L", "2T3", "LTL");
        tetherRecipe.setIngredient('L', Material.POPPED_CHORUS_FRUIT); // LINK
        tetherRecipe.setIngredient('T', Material.TOTEM_OF_UNDYING); // TOTEM
        tetherRecipe.setIngredient('1', Material.POPPED_CHORUS_FRUIT); // LIFE CORE
        tetherRecipe.setIngredient('2', Material.POPPED_CHORUS_FRUIT); // EXPERIENCE CORE
        tetherRecipe.setIngredient('3', Material.POPPED_CHORUS_FRUIT); // HUNGER CORE

        ShapedRecipe separatorRecipe = new ShapedRecipe(new NamespacedKey(this, "separator"), ItemUtils.getSeparator(1));
        separatorRecipe.shape("LDL", "STS", "LDL");
        separatorRecipe.setIngredient('L', Material.POPPED_CHORUS_FRUIT); // LINK
        separatorRecipe.setIngredient('T', Material.TOTEM_OF_UNDYING);
        separatorRecipe.setIngredient('S', Material.SHEARS);
        separatorRecipe.setIngredient('D', Material.DIAMOND);

        ShapedRecipe syringeRecipe = new ShapedRecipe(new NamespacedKey(this, "syringe"), ItemUtils.getSyringeItem(1));
        syringeRecipe.shape("LDL", "STS", "LDL");
        syringeRecipe.setIngredient('L', Material.POPPED_CHORUS_FRUIT); // LINK
        syringeRecipe.setIngredient('T', Material.GLASS_BOTTLE);
        syringeRecipe.setIngredient('S', Material.SHEARS);
        syringeRecipe.setIngredient('D', Material.DIAMOND);

        Bukkit.addRecipe(lifeCoreRecipe);
        Bukkit.addRecipe(experienceCoreRecipe);
        Bukkit.addRecipe(hungerCoreRecipe);
        Bukkit.addRecipe(linkRecipe);
        Bukkit.addRecipe(coreShardRecipe);
        Bukkit.addRecipe(tetherRecipe);
        Bukkit.addRecipe(syringeRecipe);
//        Bukkit.addRecipe(separatorRecipe);

//        Bukkit.getScheduler().runTaskTimer(this, new Runnable() {
//            @Override
//            public void run() {
//                List<String> usedTetherIds = Tether.getInstance().getConfig().getStringList("usedRetetherIds");
//                for (Player player : Bukkit.getOnlinePlayers()) {
//                    for (ItemStack item : player.getInventory().getContents()) {
//                        if (item != null && item.hasItemMeta() && item.getItemMeta().hasLore() && item.getItemMeta().getLore().size() >= 3 &&
//                                usedTetherIds.contains(ChatColor.stripColor(item.getItemMeta().getLore().get(2)))) {
//                            item.setAmount(0);
//                        }
//                    }
//                }
//            }
//        }, 0L, 20L);

        PlayerProximityChecks.BeginChecks();
        PlayerInvChecks.BeginChecks();
    }

    public static Tether getInstance() {return instance;}
    public CommandManager getCommandManager() {return commandManager;}
}
