package me.novinity.tether.utils;

import me.novinity.tether.Tether;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.OfflinePlayer;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.Nullable;

import java.util.*;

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

        ArrayList<String> initializedPlayers = (ArrayList<String>) Tether.getInstance().getConfig().getStringList("initializedPlayers");
        if (!initializedPlayers.contains(player1.getUniqueId().toString())) {
            initializedPlayers.add(player1.getUniqueId().toString());
        }
        if (!initializedPlayers.contains(player2.getUniqueId().toString())) {
            initializedPlayers.add(player2.getUniqueId().toString());
        }
        Tether.getInstance().getConfig().set("initializedPlayers", initializedPlayers);
        Tether.getInstance().saveConfig();
    }

    public static void TetherSelectionDisplay(Player player, @Nullable String tetherName) {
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
            String finalTetherName = tetherName;
            if (tetherName == null) {
                OfflinePlayer tethered = Bukkit.getOfflinePlayer(UUID.fromString(Tether.getInstance().getConfig().getString("tethers." + player.getUniqueId().toString())));
                finalTetherName = tethered.getName();
            }
            Bukkit.getServer().dispatchCommand(Bukkit.getConsoleSender(), "title " + player.getName() + " clear");
            Bukkit.getServer().dispatchCommand(Bukkit.getConsoleSender(), "title " + player.getName() + " title {\"text\":\"" +
                    finalTetherName + "\",\"color\":\"green\"}");
            player.playSound(player.getLocation(), Sound.ENTITY_EXPERIENCE_ORB_PICKUP, 1, 1);
            player.sendMessage(ChatColor.translateAlternateColorCodes('&', "&aYour new Tether is &6" + finalTetherName));
        }, 9 * 5);
    }
}
