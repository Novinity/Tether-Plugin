package com.novinitygames.tether.listener;

import com.novinitygames.tether.Tether;
import com.novinitygames.tether.data.DataManager;
import com.novinitygames.tether.data.TetherType;
import com.novinitygames.tether.service.IndicatorService;
import com.novinitygames.tether.service.TetherService;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;

import java.util.UUID;

public class ConnectionListeners implements Listener {
    @EventHandler
    public void onJoin(PlayerJoinEvent e) {
        if (Tether.getInstance().getConfig().getStringList("ignorePlayers").contains(e.getPlayer().getUniqueId().toString())) {
            return;
        }

        boolean wasInitialized = true;
        if (!DataManager.CONFIG.initializedPlayers.contains(e.getPlayer().getUniqueId().toString())) {
            DataManager.CONFIG.initializedPlayers.add(e.getPlayer().getUniqueId().toString());
            wasInitialized = false;
        }

        if (!DataManager.CONFIG.hasBegun) return;

        if (!TetherService.hasTether(e.getPlayer().getUniqueId().toString())) {
            String newTether = TetherService.CreateRandomTether(e.getPlayer());
            if (newTether != null && !wasInitialized) {
                OfflinePlayer tetherPlayer = Bukkit.getOfflinePlayer(UUID.fromString(newTether));
                IndicatorService.ShowFirstTimeTether(e.getPlayer(), tetherPlayer);
            }
        }

        TetherType tether = TetherService.getTetherWithPlayer(e.getPlayer());
        if (tether != null) {
            tether.Sync(tether.getOppositePlayer(e.getPlayer()));
        }

        TetherService.loadTether(e.getPlayer());
    }

    @EventHandler
    public void onQuit(PlayerQuitEvent e) {
        TetherType tether = TetherService.getTetherWithPlayer(e.getPlayer());
        if (tether != null) {
            TetherService.SeverTether(tether, false);
        }
    }
}
