package com.novinitygames.tether.service;

import com.novinitygames.tether.Tether;
import com.novinitygames.tether.data.DataManager;
import com.novinitygames.tether.data.TetherType;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Player;

import java.util.*;
import java.util.logging.Level;

public class TetherService {
    public static ArrayList<TetherType> tethers = new ArrayList<>();

    public static String CreateRandomTether(Player player) {
        SeverTether(player.getUniqueId().toString());

        Random rand = new Random();

        ArrayList<Player> playerPool = new ArrayList<>();
        List<Player> onlinePlayers = new ArrayList<>(Bukkit.getOnlinePlayers());
        Collections.shuffle(onlinePlayers);

        for (Player p : onlinePlayers) {
            if (player.equals(p)) continue;

            String s = getSavedTether(p.getUniqueId().toString());
            if (s != null) continue;

            playerPool.add(p);
        }

        if (!playerPool.isEmpty()) {
            Player randomPlayer = playerPool.get(rand.nextInt(playerPool.size()));
            TetherType newTether = CreateTether(player, randomPlayer);
            return newTether.getOppositePlayer(player).getUniqueId().toString();
        }

        ArrayList<String> uuidPool = new ArrayList<>();
        List<String> initializedPlayers = DataManager.CONFIG.initializedPlayers;
        Collections.shuffle(initializedPlayers);

        for (String plrUuid : initializedPlayers) {
            if (plrUuid.equals(player.getUniqueId().toString()) || Bukkit.getPlayer(plrUuid) != null) continue;

            String savedTether = getSavedTether(plrUuid);
            if (savedTether != null) continue;

            uuidPool.add(plrUuid);
        }
        if (!uuidPool.isEmpty()) {
            String randomUuid = uuidPool.get(rand.nextInt(uuidPool.size()));
            saveTether(player.getUniqueId().toString(), randomUuid);
            return randomUuid;
        }
        Tether.getInstance().getLogger().log(Level.INFO, "Failed to find random tether for " + player.getName() + ".");
        return null;
    }

    public static TetherType CreateTether(Player player1, Player player2) {
        TetherType newTether = new TetherType(player1, player2);
        tethers.add(newTether);
        saveTether(player1.getUniqueId().toString(), player2.getUniqueId().toString());

        if (!DataManager.CONFIG.initializedPlayers.contains(player1.getUniqueId().toString())) {
            DataManager.CONFIG.initializedPlayers.add(player1.getUniqueId().toString());
        }
        if (!DataManager.CONFIG.initializedPlayers.contains(player2.getUniqueId().toString())) {
            DataManager.CONFIG.initializedPlayers.add(player2.getUniqueId().toString());
        }

        if (!DataManager.CONFIG.hasSeenTetherPicker.contains(player1.getUniqueId().toString())) IndicatorService.ShowFirstTimeTether(player1, player2);
        if (!DataManager.CONFIG.hasSeenTetherPicker.contains(player2.getUniqueId().toString())) IndicatorService.ShowFirstTimeTether(player2, player1);

        return newTether;
    }

    public static void saveTether(String uuid1, String uuid2) {
        DataManager.CONFIG.tethers.remove(uuid1);
        DataManager.CONFIG.tethers.remove(uuid2);

        DataManager.CONFIG.tethers.put(uuid1, uuid2);
        DataManager.CONFIG.tethers.put(uuid2, uuid1);

        ensureAllTethers();
    }

    public static void ensureAllTethers() {
        List<Player> onlinePlayers = new ArrayList<>(Bukkit.getOnlinePlayers());
        Collections.shuffle(onlinePlayers);
        for (Player p : onlinePlayers) {
            if (getTetherWithPlayer(p) != null) continue;
            if (getSavedTether(p.getUniqueId().toString()) == null) {
                CreateRandomTether(p);
            } else {
                loadTether(p);
            }
        }
    }

    public static void loadTether(Player player) {
        if (getTetherWithPlayer(player) != null) return;

        String savedTether = getSavedTether(player.getUniqueId().toString());
        if (savedTether != null) {
            OfflinePlayer plr = Bukkit.getOfflinePlayer(UUID.fromString(savedTether));
            if (plr.isOnline()) {
                TetherType newTether = CreateTether(player, plr.getPlayer());
                if (newTether != null) {
                    newTether.Sync(plr.getPlayer());
                }
            }
        }
    }

    public static void SeverTether(TetherType tether, boolean fullyRemove) {
        if (tether == null) return;

        tethers.remove(tether);
        if (fullyRemove) {
            for (Player p : tether.players) {
                DataManager.CONFIG.tethers.remove(p.getUniqueId().toString());
            }
        }
    }

    public static void SeverTether(String playerUuid) {
        String other = DataManager.CONFIG.tethers.get(playerUuid);
        if (other == null) return;

        DataManager.CONFIG.tethers.remove(playerUuid);
        DataManager.CONFIG.tethers.remove(other);

        OfflinePlayer plr = Bukkit.getOfflinePlayer(UUID.fromString(other));
        if (!plr.isOnline()) return;
        TetherType tether = getTetherWithPlayer(plr.getPlayer());
        if (tether != null) {
            SeverTether(tether, true);
        }
    }

    public static boolean hasTether(String uuid) {
        return getSavedTether(uuid) != null;
    }

    public static TetherType getTetherWithPlayer(Player player) {
        for (TetherType t : tethers) {
            if (t.players[0] == player || t.players[1] == player) {
                return t;
            }
        }
        return null;
    }

    public static String getSavedTether(String uuid) {
        if (DataManager.CONFIG.tethers.containsKey(uuid)) {
            return DataManager.CONFIG.tethers.get(uuid);
        }
        return null;
    }
}
