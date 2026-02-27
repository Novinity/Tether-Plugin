package com.novinitygames.tether.listener;

import com.novinitygames.tether.Tether;
import com.novinitygames.tether.data.TetherType;
import com.novinitygames.tether.service.TetherService;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.*;
import org.bukkit.event.player.PlayerExpChangeEvent;
import org.bukkit.event.player.PlayerLevelChangeEvent;
import org.bukkit.event.player.PlayerRespawnEvent;

public class ActionListeners implements Listener {
    private void sync(Player ref) {
        TetherType tether = TetherService.getTetherWithPlayer(ref);
        if (tether == null) return;

        Bukkit.getScheduler().runTaskLater(Tether.getInstance(), () -> {
            if (tether.getOppositePlayer(ref).isDead()) return;
            tether.Sync(ref);
        }, 1L);
    }

    @EventHandler
    public void onDamage(EntityDamageEvent e) {
        if (e.getEntity() instanceof Player victim) {
            if (victim.isDead()) return;
            sync(victim);
        }
    }

    @EventHandler
    public void onDamageByEntity(EntityDamageByEntityEvent e) {
        if (e.getEntity() instanceof Player victim) {
            if (victim.isDead()) return;
            sync(victim);
        }
    }

    @EventHandler
    public void onDamageByBlock(EntityDamageByBlockEvent e) {
        if (e.getEntity() instanceof Player victim) {
            if (victim.isDead()) return;
            sync(victim);
        }
    }

    @EventHandler
    public void onHungerChanged(FoodLevelChangeEvent e) {
        if (e.getEntity() instanceof Player victim) {
            sync(victim);
        }
    }

    @EventHandler
    public void onXpChanged(PlayerExpChangeEvent e) {
        sync(e.getPlayer());
    }

    @EventHandler
    public void onLevelChange(PlayerLevelChangeEvent e) {sync(e.getPlayer());}

    @EventHandler
    public void onRegainHealth(EntityRegainHealthEvent e) {
        if (e.getEntity() instanceof Player victim) {
            sync(victim);
        }
    }

    @EventHandler
    public void onExhaustion(EntityExhaustionEvent e) {
        if (e.getExhaustion() < 4) return;
        if (e.getEntity() instanceof Player victim) {
            sync(victim);
        }
    }

    @EventHandler
    public void onDeath(PlayerDeathEvent e) {
        sync(e.getEntity());
    }

    @EventHandler
    public void onRespawn(PlayerRespawnEvent e) {
        TetherType tether = TetherService.getTetherWithPlayer(e.getPlayer());
        if (tether == null) return;

        Player opposite = tether.getOppositePlayer(e.getPlayer());
        if (opposite.isDead()) return;
        sync(opposite);
    }
}
