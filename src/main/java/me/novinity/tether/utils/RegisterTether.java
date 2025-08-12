package me.novinity.tether.utils;

import me.novinity.tether.Tether;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.bukkit.Sound;
import org.bukkit.entity.Player;

import java.util.List;
import java.util.Objects;
import java.util.Random;
import java.util.UUID;

public class RegisterTether {
    public static void RegisterTethers() {
        for (
                Player player : Tether.getInstance().getServer().getOnlinePlayers()
        ) {
            if (Tether.getInstance().getConfig().getString("tethers." + player.getUniqueId().toString()) != null) {
                if (Objects.equals(Tether.getInstance().getConfig().getString("tethers." + player.getUniqueId().toString()), "NONE")) continue;
                Player tethered = null;
                for (
                        Player plr : Tether.getInstance().getServer().getOnlinePlayers()
                ) {
                    if (Objects.equals(plr.getUniqueId().toString(), Tether.getInstance().getConfig()
                            .getString("tethers." + player.getUniqueId().toString()))) {
                        tethered = plr;
                        break;
                    }
                }

                if (tethered == null) {
                    continue;
                }
                Tethers.tethers.put(player, tethered);
                Tethers.tethers.put(tethered, player);
            } else {
                Retether.RetetherRandom(player);
            }
        }
    }

    public static void RegisterTether(Player player) {
        if (Tether.getInstance().getConfig().getString("tethers." + player.getUniqueId().toString()) != null) {
            if (Objects.equals(Tether.getInstance().getConfig().getString("tethers." + player.getUniqueId().toString()), "NONE")) return;
            Player tethered = null;
            for (
                    Player plr : Tether.getInstance().getServer().getOnlinePlayers()
            ) {
                if (Objects.equals(plr.getUniqueId().toString(), Tether.getInstance().getConfig()
                        .getString("tethers." + player.getUniqueId().toString()))) {
                    tethered = plr;
                    break;
                }
            }

            if (tethered == null) {
                return;
            }
            Tethers.tethers.put(player, tethered);
            Tethers.tethers.put(tethered, player);
        }
    }

    public static void CreateTether(OfflinePlayer player1, OfflinePlayer player2) {
        if (player1.isOnline() && player2.isOnline()) {
            Tethers.tethers.put(player1.getPlayer(), player2.getPlayer());
            Tethers.tethers.put(player2.getPlayer(), player1.getPlayer());
        }

        Tether.getInstance().getConfig().set("tethers." + player1.getUniqueId().toString(), player2.getUniqueId().toString());
        Tether.getInstance().getConfig().set("tethers." + player2.getUniqueId().toString(), player1.getUniqueId().toString());
        Tether.getInstance().saveConfig();
    }

    public static void TetherSelectionDisplay(Player player) {
        Random rand = new Random();
        Bukkit.getServer().dispatchCommand(Bukkit.getConsoleSender(), "title @a times 0 100 20");
        List<String> possiblePlayers = Tether.getInstance().getConfig().getStringList("possiblePlayers");

        for (int i = 1; i < 9; i++) {
            Bukkit.getScheduler().scheduleSyncDelayedTask(Tether.getInstance(), () -> {
                Bukkit.getServer().dispatchCommand(Bukkit.getConsoleSender(), "title " + player.getName() + " clear");
                Bukkit.getServer().dispatchCommand(Bukkit.getConsoleSender(), "title " + player.getName() + " title {\"text\":\"" +
                        possiblePlayers.get(rand.nextInt(0, possiblePlayers.size())) + "\",\"color\":\"red\"}");
                player.playSound(player.getLocation(), Sound.UI_BUTTON_CLICK, 1, 1);
            }, i * 5);
        }
        Bukkit.getScheduler().scheduleSyncDelayedTask(Tether.getInstance(), () -> {
            OfflinePlayer tethered = Bukkit.getOfflinePlayer(UUID.fromString(Tether.getInstance().getConfig().getString("tethers." + player.getUniqueId().toString())));
            Bukkit.getServer().dispatchCommand(Bukkit.getConsoleSender(), "title " + player.getName() + " clear");
            Bukkit.getServer().dispatchCommand(Bukkit.getConsoleSender(), "title " + player.getName() + " title {\"text\":\"" +
                    tethered.getName() + "\",\"color\":\"green\"}");
            player.playSound(player.getLocation(), Sound.ENTITY_EXPERIENCE_ORB_PICKUP, 1, 1);
        }, 9 * 5);
    }
}
