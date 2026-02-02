package me.novinity.tether.utils;

import me.novinity.tether.Tether;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.components.CustomModelDataComponent;

import java.util.ArrayList;
import java.util.UUID;

public class ItemUtils {
    public static ItemStack getTetherItem(int amt) {
        ItemStack stack = new ItemStack(Material.POPPED_CHORUS_FRUIT, amt);
        ItemMeta meta = stack.getItemMeta();
        meta.setDisplayName(ChatColor.translateAlternateColorCodes('&',
                "&4Tether"));
        meta.setLore(new ArrayList<>() {{
            add(ChatColor.translateAlternateColorCodes('&', "Tether"));
            add(ChatColor.translateAlternateColorCodes('&', "&cChoose your tether."));
//            add(ChatColor.BLACK + UUID.randomUUID().toString());
        }});

        CustomModelDataComponent modelDataComponent = meta.getCustomModelDataComponent();
        modelDataComponent.setStrings(new  ArrayList<>() {{add("tether_item");}});
        meta.setCustomModelDataComponent(modelDataComponent);

        stack.setItemMeta(meta);
        return stack;
    }

    public static ItemStack getSyringeItem(int amt) {
        ItemStack stack = new ItemStack(Material.POPPED_CHORUS_FRUIT, amt);
        ItemMeta meta = stack.getItemMeta();
        meta.setDisplayName(ChatColor.translateAlternateColorCodes('&',
                "&7Syringe"));
        meta.setLore(new ArrayList<>() {{
            add(ChatColor.translateAlternateColorCodes('&', "Syringe"));
            add(ChatColor.translateAlternateColorCodes('&', "&cExtract your effect."));
        }});
        meta.setMaxStackSize(16);

        CustomModelDataComponent modelDataComponent = meta.getCustomModelDataComponent();
        modelDataComponent.setStrings(new  ArrayList<>() {{add("syringe_item");}});
        meta.setCustomModelDataComponent(modelDataComponent);

        stack.setItemMeta(meta);
        return stack;
    }

    public static ItemStack getLinkItem(int amt) {
        ItemStack stack = new ItemStack(Material.POPPED_CHORUS_FRUIT, amt);
        ItemMeta meta = stack.getItemMeta();
        meta.setDisplayName(ChatColor.translateAlternateColorCodes('&',
                "&bLink"));
        meta.setLore(new ArrayList<>() {{
            add(ChatColor.translateAlternateColorCodes('&', "Link"));
        }});

        CustomModelDataComponent modelDataComponent = meta.getCustomModelDataComponent();
        modelDataComponent.setStrings(new  ArrayList<>() {{add("link_item");}});
        meta.setCustomModelDataComponent(modelDataComponent);

        stack.setItemMeta(meta);
        return stack;
    }

    public static ItemStack getLifeCoreItem(int amt) {
        ItemStack stack = new ItemStack(Material.POPPED_CHORUS_FRUIT, amt);
        ItemMeta meta = stack.getItemMeta();
        meta.setDisplayName(ChatColor.translateAlternateColorCodes('&',
                "&cLife Core"));
        meta.setLore(new ArrayList<>() {{
            add(ChatColor.translateAlternateColorCodes('&', "Life Core"));
        }});

        CustomModelDataComponent modelDataComponent = meta.getCustomModelDataComponent();
        modelDataComponent.setStrings(new ArrayList<>() {{add("life_core");}});
        meta.setCustomModelDataComponent(modelDataComponent);

        stack.setItemMeta(meta);
        return stack;
    }

    public static ItemStack getExperienceCoreItem(int amt) {
        ItemStack stack = new ItemStack(Material.POPPED_CHORUS_FRUIT, amt);
        ItemMeta meta = stack.getItemMeta();
        meta.setDisplayName(ChatColor.translateAlternateColorCodes('&',
                "&aExperience Core"));
        meta.setLore(new ArrayList<>() {{
            add(ChatColor.translateAlternateColorCodes('&', "Experience Core"));
        }});

        CustomModelDataComponent modelDataComponent = meta.getCustomModelDataComponent();
        modelDataComponent.setStrings(new  ArrayList<>() {{add("experience_core");}});
        meta.setCustomModelDataComponent(modelDataComponent);

        stack.setItemMeta(meta);
        return stack;
    }

    public static ItemStack getHungerCoreItem(int amt) {
        ItemStack stack = new ItemStack(Material.POPPED_CHORUS_FRUIT, amt);
        ItemMeta meta = stack.getItemMeta();
        meta.setDisplayName(ChatColor.translateAlternateColorCodes('&',
                "&eHunger Core"));
        meta.setLore(new ArrayList<>() {{
            add(ChatColor.translateAlternateColorCodes('&', "Hunger Core"));
        }});

        CustomModelDataComponent modelDataComponent = meta.getCustomModelDataComponent();
        modelDataComponent.setStrings(new  ArrayList<>() {{add("hunger_core");}});
        meta.setCustomModelDataComponent(modelDataComponent);

        stack.setItemMeta(meta);
        return stack;
    }

    public static ItemStack getCoreShard(int amt) {
        ItemStack stack = new ItemStack(Material.POPPED_CHORUS_FRUIT, amt);
        ItemMeta meta = stack.getItemMeta();
        meta.setDisplayName(ChatColor.translateAlternateColorCodes('&',
                "&7Core Shard"));
        meta.setLore(new ArrayList<>() {{
            add(ChatColor.translateAlternateColorCodes('&', "Core Shard"));
        }});

        CustomModelDataComponent modelDataComponent = meta.getCustomModelDataComponent();
        modelDataComponent.setStrings(new  ArrayList<>() {{add("core_shard");}});
        meta.setCustomModelDataComponent(modelDataComponent);

        stack.setItemMeta(meta);
        return stack;
    }

    public static ItemStack getSeparator(int amt) {
        ItemStack stack = new ItemStack(Material.POPPED_CHORUS_FRUIT, amt);
        ItemMeta meta = stack.getItemMeta();
        meta.setDisplayName(ChatColor.translateAlternateColorCodes('&',
                "&4Separator"));
        meta.setLore(new ArrayList<>() {{
            add(ChatColor.translateAlternateColorCodes('&', "Separator"));
        }});

        CustomModelDataComponent modelDataComponent = meta.getCustomModelDataComponent();
        modelDataComponent.setStrings(new  ArrayList<>() {{add("separator_item");}});
        meta.setCustomModelDataComponent(modelDataComponent);

        stack.setItemMeta(meta);
        return stack;
    }

    public static ItemStack getSpeedSyringe(int amt) {
        ItemStack stack = new ItemStack(Material.POPPED_CHORUS_FRUIT, amt);
        ItemMeta meta = stack.getItemMeta();
        meta.setDisplayName(ChatColor.translateAlternateColorCodes('&',
                "&bSpeed Syringe"));
        meta.setLore(new ArrayList<>() {{
            add(ChatColor.translateAlternateColorCodes('&', "Syringe"));
            add(ChatColor.translateAlternateColorCodes('&', "&bSpeed"));
        }});
        meta.setMaxStackSize(1);

        CustomModelDataComponent modelDataComponent = meta.getCustomModelDataComponent();
        modelDataComponent.setStrings(new  ArrayList<>() {{add("speed_syringe");}});
        meta.setCustomModelDataComponent(modelDataComponent);

        stack.setItemMeta(meta);
        return stack;
    }

    public static ItemStack getHealthSyringe(int amt) {
        ItemStack stack = new ItemStack(Material.POPPED_CHORUS_FRUIT, amt);
        ItemMeta meta = stack.getItemMeta();
        meta.setDisplayName(ChatColor.translateAlternateColorCodes('&',
                "&cHealth Syringe"));
        meta.setLore(new ArrayList<>() {{
            add(ChatColor.translateAlternateColorCodes('&', "Syringe"));
            add(ChatColor.translateAlternateColorCodes('&', "&cHealth"));
        }});
        meta.setMaxStackSize(1);

        CustomModelDataComponent modelDataComponent = meta.getCustomModelDataComponent();
        modelDataComponent.setStrings(new  ArrayList<>() {{add("health_syringe");}});
        meta.setCustomModelDataComponent(modelDataComponent);

        stack.setItemMeta(meta);
        return stack;
    }

    public static ItemStack getHovSyringe(int amt) {
        ItemStack stack = new ItemStack(Material.POPPED_CHORUS_FRUIT, amt);
        ItemMeta meta = stack.getItemMeta();
        meta.setDisplayName(ChatColor.translateAlternateColorCodes('&',
                "&aHero Syringe"));
        meta.setLore(new ArrayList<>() {{
            add(ChatColor.translateAlternateColorCodes('&', "Syringe"));
            add(ChatColor.translateAlternateColorCodes('&', "&aHero of the Village"));
        }});
        meta.setMaxStackSize(1);

        CustomModelDataComponent modelDataComponent = meta.getCustomModelDataComponent();
        modelDataComponent.setStrings(new  ArrayList<>() {{add("hov_syringe");}});
        meta.setCustomModelDataComponent(modelDataComponent);

        stack.setItemMeta(meta);
        return stack;
    }

    public static ItemStack getFireResSyringe(int amt) {
        ItemStack stack = new ItemStack(Material.POPPED_CHORUS_FRUIT, amt);
        ItemMeta meta = stack.getItemMeta();
        meta.setDisplayName(ChatColor.translateAlternateColorCodes('&',
                "&6Fire Syringe"));
        meta.setLore(new ArrayList<>() {{
            add(ChatColor.translateAlternateColorCodes('&', "Syringe"));
            add(ChatColor.translateAlternateColorCodes('&', "&6Fire Resistance"));
        }});
        meta.setMaxStackSize(1);

        CustomModelDataComponent modelDataComponent = meta.getCustomModelDataComponent();
        modelDataComponent.setStrings(new  ArrayList<>() {{add("fire_syringe");}});
        meta.setCustomModelDataComponent(modelDataComponent);

        stack.setItemMeta(meta);
        return stack;
    }

    public static ItemStack getHasteSyringe(int amt) {
        ItemStack stack = new ItemStack(Material.POPPED_CHORUS_FRUIT, amt);
        ItemMeta meta = stack.getItemMeta();
        meta.setDisplayName(ChatColor.translateAlternateColorCodes('&',
                "&eHaste Syringe"));
        meta.setLore(new ArrayList<>() {{
            add(ChatColor.translateAlternateColorCodes('&', "Syringe"));
            add(ChatColor.translateAlternateColorCodes('&', "&eHaste"));
        }});
        meta.setMaxStackSize(1);

        CustomModelDataComponent modelDataComponent = meta.getCustomModelDataComponent();
        modelDataComponent.setStrings(new  ArrayList<>() {{add("haste_syringe");}});
        meta.setCustomModelDataComponent(modelDataComponent);

        stack.setItemMeta(meta);
        return stack;
    }

    public static ItemStack getInvisSyringe(int amt) {
        ItemStack stack = new ItemStack(Material.POPPED_CHORUS_FRUIT, amt);
        ItemMeta meta = stack.getItemMeta();
        meta.setDisplayName(ChatColor.translateAlternateColorCodes('&',
                "&7Invisibility Syringe"));
        meta.setLore(new ArrayList<>() {{
            add(ChatColor.translateAlternateColorCodes('&', "Syringe"));
            add(ChatColor.translateAlternateColorCodes('&', "&7Invisibility"));
        }});
        meta.setMaxStackSize(1);

        CustomModelDataComponent modelDataComponent = meta.getCustomModelDataComponent();
        modelDataComponent.setStrings(new  ArrayList<>() {{add("invis_syringe");}});
        meta.setCustomModelDataComponent(modelDataComponent);

        stack.setItemMeta(meta);
        return stack;
    }

    public static ItemStack getWaterSyringe(int amt) {
        ItemStack stack = new ItemStack(Material.POPPED_CHORUS_FRUIT, amt);
        ItemMeta meta = stack.getItemMeta();
        meta.setDisplayName(ChatColor.translateAlternateColorCodes('&',
                "&9Water Syringe"));
        meta.setLore(new ArrayList<>() {{
            add(ChatColor.translateAlternateColorCodes('&', "Syringe"));
            add(ChatColor.translateAlternateColorCodes('&', "&9Water Breathing"));
        }});
        meta.setMaxStackSize(1);

        CustomModelDataComponent modelDataComponent = meta.getCustomModelDataComponent();
        modelDataComponent.setStrings(new  ArrayList<>() {{add("water_syringe");}});
        meta.setCustomModelDataComponent(modelDataComponent);

        stack.setItemMeta(meta);
        return stack;
    }

    public static void UseSyringe(Player player, ItemStack stack) {
        if (stack.getItemMeta().hasCustomModelDataComponent()) {
            CustomModelDataComponent modelDataComponent = stack.getItemMeta().getCustomModelDataComponent();
            String curEffect = Tether.getInstance().getConfig().getString("playerEffects." + player.getUniqueId(), null);

            if (modelDataComponent.getStrings().get(0).equalsIgnoreCase("syringe_item")) {
                if (curEffect == null || curEffect.isEmpty()) {
                    player.sendMessage(ChatColor.RED + "You do not have an effect.");
                    return;
                }
                Tether.getInstance().getConfig().set("playerEffects." + player.getUniqueId(), null);
                String tether = Tether.getInstance().getConfig().getString("tethers." + player.getUniqueId(), null);
                if (tether != null) {
                    Tether.getInstance().getConfig().set("playerEffects." + tether, null);
                }
                Tether.getInstance().saveConfig();

                stack.setAmount(stack.getAmount() - 1);
                ItemStack toAdd = null;
                switch (curEffect) {
                    case "speed":
                        toAdd = getSpeedSyringe(1);
                        break;
                    case "health":
                        toAdd = getHealthSyringe(1);
                        break;
                    case "hov":
                        toAdd = getHovSyringe(1);
                        break;
                    case "fire_resistance":
                        toAdd = getFireResSyringe(1);
                        break;
                    case "haste":
                        toAdd = getHasteSyringe(1);
                        break;
                    case "invis":
                        toAdd = getInvisSyringe(1);
                        break;
                    case "water":
                        toAdd = getWaterSyringe(1);
                        break;
                }
                if (toAdd != null) {
                    if (player.getInventory().firstEmpty() == -1) {
                        player.getWorld().dropItemNaturally(player.getLocation(), toAdd);
                    } else {
                        player.getInventory().addItem(toAdd);
                    }
                }
                return;
            }

            String targetEffect = "";
            if (curEffect != null && !curEffect.isEmpty()) {
                player.sendMessage(ChatColor.RED + "You already have an effect. Remove it with a Syringe first.");
                return;
            }

            switch (modelDataComponent.getStrings().get(0)) {
                case "speed_syringe":
                    targetEffect = "speed";
                    break;
                case "health_syringe":
                    targetEffect = "health";
                    break;
                case "hov_syringe":
                    targetEffect = "hov";
                    break;
                case "fire_syringe":
                    targetEffect = "fire_resistance";
                    break;
                case "haste_syringe":
                    targetEffect = "haste";
                    break;
                case "invis_syringe":
                    targetEffect = "invis";
                    break;
                case "water_syringe":
                    targetEffect = "water";
                    break;
            }

            if (!targetEffect.isEmpty()) {
                Tether.getInstance().getConfig().set("playerEffects." + player.getUniqueId(), targetEffect);
                String tether = Tether.getInstance().getConfig().getString("tethers." + player.getUniqueId(), null);
                if (tether != null) {
                    Tether.getInstance().getConfig().set("playerEffects." + tether, targetEffect);
                }
                Tether.getInstance().saveConfig();

                player.sendMessage(ChatColor.GREEN + "You now hold the effect: " + stack.getItemMeta().getLore().get(1));
                if (Bukkit.getPlayer(tether) != null) {
                    Bukkit.getPlayer(tether).sendMessage(ChatColor.GREEN + "You now hold the effect: " + stack.getItemMeta().getLore().get(1));
                }
                stack.setAmount(stack.getAmount() - 1);
            }
        }
    }
}
