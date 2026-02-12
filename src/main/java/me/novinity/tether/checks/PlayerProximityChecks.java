package me.novinity.tether.checks;

import me.novinity.tether.Tether;
import me.novinity.tether.gui.EffectSelectGui;
import me.novinity.tether.listeners.PlayerListeners;
import me.novinity.tether.utils.Tethers;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.GameMode;
import org.bukkit.entity.Player;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

import java.util.ArrayList;
import java.util.List;

public class PlayerProximityChecks {
    public static void BeginChecks() {
        Bukkit.getScheduler().runTaskTimer(Tether.getInstance(), new Runnable() {
            @Override
            public void run() {
                for (Player player : Bukkit.getOnlinePlayers()) {
                    if (player.getGameMode() == GameMode.CREATIVE || player.getGameMode() == GameMode.SPECTATOR) {
                        continue;
                    }
                    List<String> possiblePlayers = Tether.getInstance().getConfig().getStringList("possiblePlayers");
                    if (!possiblePlayers.contains(player.getName())) {
                        continue;
                    }
                    String curPlayerEffect = "";
                    curPlayerEffect = Tether.getInstance().getConfig().getString("playerEffects." + player.getUniqueId().toString(), "");

                    if (curPlayerEffect.isEmpty()) {
                        if (player.getMaxHealth() == 28)
                            player.setMaxHealth(20);
                        continue;
                    }

                    switch (curPlayerEffect.toLowerCase()) {
                        case "speed":
                            player.addPotionEffect(new PotionEffect(PotionEffectType.SPEED, 6, 1));
                            break;
                        case "fire_resistance":
                            player.addPotionEffect(new PotionEffect(PotionEffectType.FIRE_RESISTANCE, 6, 0));
                            break;
                        case "haste":
                            player.addPotionEffect(new PotionEffect(PotionEffectType.HASTE, 6, 1));
                            break;
                        case "hov":
                            player.addPotionEffect(new PotionEffect(PotionEffectType.HERO_OF_THE_VILLAGE, 6, 2));
                            break;
                        case "water":
                            player.addPotionEffect(new PotionEffect(PotionEffectType.WATER_BREATHING, 6, 0));
                            break;
                        case "invis":
                            player.addPotionEffect(new PotionEffect(PotionEffectType.INVISIBILITY, 6, 0));
                            break;
                    }
                    if (curPlayerEffect.equalsIgnoreCase("health")) {
                        if (player.getMaxHealth() < 28) player.setMaxHealth(28);
                    }
                }
            }
        }, 0L, 5L);
    }
}
