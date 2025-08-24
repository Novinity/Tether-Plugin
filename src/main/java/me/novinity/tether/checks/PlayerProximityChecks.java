package me.novinity.tether.checks;

import me.novinity.tether.Tether;
import me.novinity.tether.listeners.PlayerListeners;
import me.novinity.tether.utils.Tethers;
import org.bukkit.Bukkit;
import org.bukkit.GameMode;
import org.bukkit.entity.Player;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

import java.util.ArrayList;

public class PlayerProximityChecks {
    public static final int MAX_DISTANCE = 250;

    public static void BeginChecks() {
        Bukkit.getScheduler().runTaskTimer(Tether.getInstance(), new Runnable() {
            @Override
            public void run() {
                for (Player player : Bukkit.getOnlinePlayers()) {
                    if (player.getGameMode() == GameMode.CREATIVE || player.getGameMode() == GameMode.SPECTATOR) {
                        continue;
                    }
                    if (Tethers.tethers.containsKey(player)) {
                        Player tether = Tethers.tethers.get(player);
                        if (PlayerListeners.inCombat.containsKey(player) && System.currentTimeMillis() - PlayerListeners.inCombat.get(player) < 30000) {
                            if (!tether.isOnline() || (player.getWorld().equals(tether.getWorld()) && player.getLocation().distance(tether.getLocation()) > MAX_DISTANCE)) {
                                player.addPotionEffect(new PotionEffect(PotionEffectType.WEAKNESS, 6, 0));
                            }
                        }
                        if (tether.isOnline() && player.getWorld().equals(tether.getWorld()) && player.getLocation().distance(tether.getLocation()) <= MAX_DISTANCE) {
                            player.addPotionEffect(new PotionEffect(PotionEffectType.FIRE_RESISTANCE, 6, 0));
                        }
                    } else {
                        if (Tether.getInstance().getConfig().getString("tethers." + player.getUniqueId()) == null) {
                            player.addPotionEffect(new PotionEffect(PotionEffectType.SLOWNESS, 6, 0));
                        }
                        if ((PlayerListeners.inCombat.containsKey(player) && System.currentTimeMillis() - PlayerListeners.inCombat.get(player) < 30000)) {
                            player.addPotionEffect(new PotionEffect(PotionEffectType.WEAKNESS, 6, 0));
                        }

                    }
                }
            }
        }, 0L, 5L);
    }
}
