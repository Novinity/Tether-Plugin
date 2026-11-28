package dev.novinity.tether.item;

import dev.novinity.tether.Tether;
import dev.novinity.tether.data.TetherType;
import dev.novinity.tether.service.TetherService;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.ShapedRecipe;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.components.CustomModelDataComponent;

import java.util.ArrayList;

public class SeparatorItem implements Listener {
    @EventHandler
    public void onRightClick(PlayerInteractEvent e) {
        if (e.getAction() != Action.RIGHT_CLICK_BLOCK && e.getAction() != Action.RIGHT_CLICK_AIR) return;
        ItemStack item = e.getItem();
        if (!checkItem(item)) return;

        Player p = e.getPlayer();
        TetherType tether = TetherService.getTetherWithPlayer(p);
        if (tether == null) {
            p.sendMessage(ChatColor.RED + "Your Tether is not currently online.");
            return;
        }
        if (tether.separated) {
            p.sendMessage(ChatColor.RED + "You and your Tether are already separated.");
            return;
        }

        tether.separated = true;
        item.setAmount(item.getAmount() - 1);

        p.sendMessage(ChatColor.RED + "You are now separated from your Tether for 1 minute.");
        Player opposite = tether.getOppositePlayer(p);
        opposite.sendMessage(ChatColor.RED + "You are now separated from your Tether for 1 minute.");

        Bukkit.getScheduler().runTaskLater(Tether.getInstance(), () -> {
            tether.separated = false;
            if (p.isOnline()) {
                p.sendMessage(ChatColor.GREEN + "You are no longer separated from your Tether.");
            }

            if (opposite.isOnline()) {
                opposite.sendMessage((ChatColor.GREEN + "You are no longer separated from your Tether."));
            }
        }, 60*20L);
    }

    public static boolean checkItem(ItemStack item) {
        if (item == null) return false;
        ItemMeta meta = item.getItemMeta();

        if (meta == null) return false;
        if (!meta.hasCustomModelDataComponent()) return false;

        CustomModelDataComponent dataComponent = meta.getCustomModelDataComponent();
        if (dataComponent.getStrings().contains("tether_separator")) return true;
        return false;
    }

    public static ItemStack getNew(int amount) {
        ItemStack stack = new ItemStack(Material.POPPED_CHORUS_FRUIT, amount);
        ItemMeta meta = stack.getItemMeta();
        meta.setDisplayName(ChatColor.GRAY + "Separator");
        meta.setLore(new ArrayList<>() {{
            add(ChatColor.GRAY + "Separates you from your Tether for " + ChatColor.GOLD + "1 minute.");
        }});

        CustomModelDataComponent modelDataComponent = stack.getItemMeta().getCustomModelDataComponent();
        if (modelDataComponent != null) {
            modelDataComponent.setStrings(new ArrayList<>() {{
                add("tether_separator");
            }});
        }
        meta.setCustomModelDataComponent(modelDataComponent);

        stack.setItemMeta(meta);
        return stack;
    }

    public static void registerRecipe() {
        ShapedRecipe separatorRecipe = new ShapedRecipe(new NamespacedKey("tether", "separator"), SeparatorItem.getNew(1));
        separatorRecipe.shape("DTD", "WSW", "DTD");
        separatorRecipe.setIngredient('D', Material.DIAMOND);
        separatorRecipe.setIngredient('W', Material.WITHER_SKELETON_SKULL);
        separatorRecipe.setIngredient('S', Material.SHEARS);
        separatorRecipe.setIngredient('T', Material.TOTEM_OF_UNDYING);

        Tether.getInstance().getServer().addRecipe(separatorRecipe);
    }
}
