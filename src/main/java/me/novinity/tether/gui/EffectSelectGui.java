package me.novinity.tether.gui;

import me.novinity.tether.Tether;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.entity.HumanEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.event.inventory.InventoryDragEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.Arrays;

public class EffectSelectGui implements Listener {
    private final Inventory inv;
    public static final String title = ChatColor.translateAlternateColorCodes('&', "&cSelect Effect");

    public EffectSelectGui() {
        inv = Bukkit.createInventory(null, 27, title);

        Bukkit.getPluginManager().registerEvents(this, Tether.getInstance());
        initializeItems();
    }

    public void initializeItems() {
        inv.setItem(10, createGuiItem(Material.IRON_SWORD, 1, ChatColor.RED + "Strength", true));
        inv.setItem(12, createGuiItem(Material.WIND_CHARGE, 1, ChatColor.AQUA + "Speed", true));
        inv.setItem(14, createGuiItem(Material.FIRE_CHARGE, 1, ChatColor.GOLD + "Fire Resistance", true));
        inv.setItem(16, createGuiItem(Material.IRON_PICKAXE, 1, ChatColor.YELLOW + "Haste", true));
    }

    protected ItemStack createGuiItem(final Material material, final int amount, final String name, final boolean hideAttributes, final String... lore) {
        final ItemStack item = new ItemStack(material, amount);
        final ItemMeta meta = item.getItemMeta();

        meta.setDisplayName(name);
        meta.setLore(Arrays.asList(lore));
        if (hideAttributes) meta.addItemFlags(ItemFlag.HIDE_ATTRIBUTES);
        item.setItemMeta(meta);

        return item;
    }

    public void openInventory(final HumanEntity ent) {
        ent.openInventory(inv);
    }

    @EventHandler
    public void onInventoryClick(final InventoryClickEvent e) {
        if (!e.getInventory().equals(inv)) return;

        e.setCancelled(true);

        final ItemStack clickedItem = e.getCurrentItem();

        if (clickedItem == null || clickedItem.getType().isAir()) return;

        final Player p = (Player) e.getWhoClicked();
        switch (clickedItem.getType()) {
            case IRON_SWORD:
                Tether.getInstance().getConfig().set("playerEffects." + p.getUniqueId().toString(), "strength");
                break;
            case WIND_CHARGE:
                Tether.getInstance().getConfig().set("playerEffects." + p.getUniqueId().toString(), "speed");
                break;
            case FIRE_CHARGE:
                Tether.getInstance().getConfig().set("playerEffects." + p.getUniqueId().toString(), "fire_resistance");
                break;
            case IRON_PICKAXE:
                Tether.getInstance().getConfig().set("playerEffects." + p.getUniqueId().toString(), "haste");
                break;
        }
        Tether.getInstance().saveConfig();
        p.closeInventory();
    }

    @EventHandler
    public void onInventoryDrag(final InventoryDragEvent e) {
        if (e.getInventory().equals(inv)) e.setCancelled(true);
    }

    @EventHandler
    public void onInventoryClose(final InventoryCloseEvent e) {
        if (e.getInventory().equals(inv)) {
            if (Tether.getInstance().getConfig().get("playerEffects." + e.getPlayer().getUniqueId().toString()) == null) {
                openInventory(e.getPlayer());
            }
        }
    }
}
