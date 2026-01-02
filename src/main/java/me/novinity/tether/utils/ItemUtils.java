package me.novinity.tether.utils;

import org.bukkit.ChatColor;
import org.bukkit.Material;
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
//            add(ChatColor.BLACK + UUID.randomUUID().toString());
        }});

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
}
