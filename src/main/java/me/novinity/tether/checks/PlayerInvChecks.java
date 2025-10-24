package me.novinity.tether.checks;

import me.novinity.tether.Tether;
import me.novinity.tether.listeners.PlayerListeners;
import me.novinity.tether.utils.Tethers;
import org.bukkit.Bukkit;
import org.bukkit.GameMode;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

public class PlayerInvChecks {
    public static void BeginChecks() {
        Bukkit.getScheduler().runTaskTimer(Tether.getInstance(), new Runnable() {
            @Override
            public void run() {
                for (Player player : Bukkit.getOnlinePlayers()) {
                    boolean hasEgg = false;
                    for (ItemStack item : player.getInventory().getContents()) {
                        if (item != null && item.getType() == Material.DRAGON_EGG) {
                            hasEgg = true;
                            break;
                        }
                    }
                    if (!hasEgg && Tethers.tethers.containsKey(player)) {
                        for (ItemStack item : Tethers.tethers.get(player).getInventory().getContents()) {
                            if (item != null && item.getType() == Material.DRAGON_EGG) {
                                hasEgg = true;
                                break;
                            }
                        }
                    }
                    if (hasEgg && player.getMaxHealth() != 40)
                        player.setMaxHealth(40);
                    if (!hasEgg && player.getMaxHealth() == 40)
                        player.setMaxHealth(20);
                }
            }
        }, 0L, 5L);
    }
}
