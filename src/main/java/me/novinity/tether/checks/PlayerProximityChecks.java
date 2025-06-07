package me.novinity.tether.checks;

import me.novinity.tether.Tether;
import me.novinity.tether.utils.Tethers;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

import java.util.ArrayList;

public class PlayerProximityChecks {
    public static final int MIN_DISTANCE = 30;

    public static void BeginChecks() {
        Bukkit.getScheduler().runTaskTimer(Tether.getInstance(), new Runnable() {
            @Override
            public void run() {
                ArrayList<Player> checkedPlayers = new ArrayList<>();
                for (Player player : Bukkit.getOnlinePlayers()) {
                    if (checkedPlayers.contains(player)) continue;
                    if (Tethers.tethers.containsKey(player)) {
                        Player tether = Tethers.tethers.get(player);
                        if (player.getWorld().equals(tether.getWorld()) && player.getLocation().distance(tether.getLocation()) <= MIN_DISTANCE && tether.isOnline()) {
                            player.addPotionEffect(new PotionEffect(PotionEffectType.REGENERATION, Integer.MAX_VALUE, 0));
//                            player.addPotionEffect(new PotionEffect(PotionEffectType.SATURATION, Integer.MAX_VALUE, 0));
                            tether.addPotionEffect(new PotionEffect(PotionEffectType.REGENERATION, Integer.MAX_VALUE, 0));
//                            tether.addPotionEffect(new PotionEffect(PotionEffectType.SATURATION, Integer.MAX_VALUE, 0));
                        } else {
                            if (player.hasPotionEffect(PotionEffectType.REGENERATION) && player.getPotionEffect(PotionEffectType.REGENERATION).getDuration() > 9600) {
                                player.removePotionEffect(PotionEffectType.REGENERATION);
                            }
                            if (player.hasPotionEffect(PotionEffectType.SATURATION) && player.getPotionEffect(PotionEffectType.SATURATION).getDuration() > 9600) {
                                player.removePotionEffect(PotionEffectType.SATURATION);
                            }
                            if (tether.hasPotionEffect(PotionEffectType.REGENERATION) && tether.getPotionEffect(PotionEffectType.REGENERATION).getDuration() > 9600) {
                                tether.removePotionEffect(PotionEffectType.REGENERATION);
                            }
                            if (tether.hasPotionEffect(PotionEffectType.SATURATION) && tether.getPotionEffect(PotionEffectType.SATURATION).getDuration() > 9600) {
                                tether.removePotionEffect(PotionEffectType.SATURATION);
                            }
                        }

                        checkedPlayers.add(player);
                        checkedPlayers.add(tether);
                    } else {
                        if (player.hasPotionEffect(PotionEffectType.REGENERATION) && player.getPotionEffect(PotionEffectType.REGENERATION).getDuration() > 9600) {
                            player.removePotionEffect(PotionEffectType.REGENERATION);
                        }
                        if (player.hasPotionEffect(PotionEffectType.SATURATION) && player.getPotionEffect(PotionEffectType.SATURATION).getDuration() > 9600) {
                            player.removePotionEffect(PotionEffectType.SATURATION);
                        }
                    }
                }
            }
        }, 0L, 5L);
    }
}
