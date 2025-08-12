package me.novinity.tether.utils;

import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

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
            add(ChatColor.BLACK + UUID.randomUUID().toString());
        }});
        meta.setCustomModelData(10001);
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
        meta.setCustomModelData(10002);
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
        meta.setCustomModelData(10003);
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
        meta.setCustomModelData(10004);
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
        meta.setCustomModelData(10005);
        stack.setItemMeta(meta);
        return stack;
    }

    public static ItemStack getEmptyCore(int amt) {
        ItemStack stack = new ItemStack(Material.POPPED_CHORUS_FRUIT, amt);
        ItemMeta meta = stack.getItemMeta();
        meta.setDisplayName(ChatColor.translateAlternateColorCodes('&',
                "&7Empty Core"));
        meta.setLore(new ArrayList<>() {{
            add(ChatColor.translateAlternateColorCodes('&', "Empty Core"));
        }});
        meta.setCustomModelData(10006);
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
        meta.setCustomModelData(10007);
        stack.setItemMeta(meta);
        return stack;
    }
}
