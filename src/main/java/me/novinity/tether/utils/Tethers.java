package me.novinity.tether.utils;

import me.novinity.tether.Tether;
import me.novinity.tether.listeners.PlayerListeners;
import org.bukkit.*;
import org.bukkit.entity.Player;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.scheduler.BukkitRunnable;

import java.util.HashMap;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;

public class Tethers {
    public static HashMap<Player, Player> tethers = new HashMap<>();

    public static void Sever(OfflinePlayer player) {
        if (Tether.getInstance().getConfig().getString("tethers."+player.getUniqueId().toString()) == null) return;
        OfflinePlayer plr2 = Bukkit.getOfflinePlayer(UUID.fromString(Tether.getInstance().getConfig().getString("tethers."+player.getUniqueId().toString(), "")));
        if (plr2 != null) {
            if (player.isOnline() && plr2.isOnline()) {
                if (tethers.containsKey(player)) {
                    tethers.remove(plr2);
                    tethers.remove(player);
                }
            }

            Tether.getInstance().getConfig().set("tethers." + player.getUniqueId().toString(), null);
            Tether.getInstance().getConfig().set("tethers." + plr2.getUniqueId().toString(), null);
            Tether.getInstance().getConfig().set("playerEffects." + player.getUniqueId().toString(), null);
            Tether.getInstance().getConfig().set("playerEffects." + plr2.getUniqueId().toString(), null);
            Tether.getInstance().saveConfig();
        }
    }

    public static void BeginRetether(Player player1, Player player2) {
        PlayerListeners.retethering.add(player1);
        PlayerListeners.retethering.add(player2);

        player1.teleport(new Location(player1.getWorld(), player1.getLocation().getX(), player1.getLocation().getY(), player1.getLocation().getZ(), 0, 0));
        player2.teleport(new Location(player1.getWorld(), player1.getLocation().getX(), player1.getLocation().getY(), player1.getLocation().getZ() + 3, 180, 0));

        player1.playSound(player1, Sound.ENTITY_ENDER_DRAGON_GROWL, 1, 1);
        player2.playSound(player2, Sound.ENTITY_ENDER_DRAGON_GROWL, 1, 1);

        player1.addPotionEffect(new PotionEffect(PotionEffectType.DARKNESS, 320, 2));
        player2.addPotionEffect(new PotionEffect(PotionEffectType.DARKNESS, 320, 2));

        AtomicBoolean finished = new AtomicBoolean(false);

        new BukkitRunnable() {
            @Override
            public void run() {
                if (finished.get()) cancel();
                Location ring1Loc_p1 = player1.getLocation();
                ring1Loc_p1.setY(ring1Loc_p1.getY() + 0.75);
                Location ring2Loc_p1 = player1.getLocation();
                ring2Loc_p1.setY(ring2Loc_p1.getY() + 0.5);

                Location ring3Loc_p1 = player1.getLocation();
                ring3Loc_p1.setY(ring3Loc_p1.getY() + 1);

                ParticleUtils.summonCircle(ring1Loc_p1, Particle.SOUL_FIRE_FLAME, 1, 45, 1);
                ParticleUtils.summonCircle(ring2Loc_p1, Particle.FLAME, 1.25, 45, 1);
                ParticleUtils.summonCircle(ring3Loc_p1, Particle.FLAME, 0.75, 45, 1);

                Location ring1Loc_p2 = player2.getLocation();
                ring1Loc_p2.setY(ring1Loc_p2.getY() + 0.75);
                Location ring2Loc_p2 = player2.getLocation();
                ring2Loc_p2.setY(ring2Loc_p2.getY() + 0.5);
                Location ring3Loc_p2 = player2.getLocation();
                ring3Loc_p2.setY(ring3Loc_p2.getY() + 1);

                ParticleUtils.summonCircle(ring1Loc_p2, Particle.SOUL_FIRE_FLAME, 1, 45, 1);
                ParticleUtils.summonCircle(ring2Loc_p2, Particle.FLAME, 1.25, 45, 1);
                ParticleUtils.summonCircle(ring3Loc_p2, Particle.FLAME, 0.75, 45, 1);
            }
        }.runTaskTimer(Tether.getInstance(), 0L, 1L);

        new BukkitRunnable() {
            @Override
            public void run() {
                if (finished.get()) cancel();

                Location p1loc = player1.getLocation();
                p1loc.setY(p1loc.getY() + 1);
                Location p2loc = player2.getLocation();
                p2loc.setY(p2loc.getY() + 1);

                ParticleUtils.summonLine(p1loc, p2loc, Particle.DRAGON_BREATH, 1);
                ParticleUtils.summonLine(p2loc, p1loc, Particle.DRAGON_BREATH, 1);
            }
        }.runTaskTimer(Tether.getInstance(), 30L, 1L);

        Bukkit.getScheduler().scheduleSyncDelayedTask(Tether.getInstance(), () -> {
            player1.playSound(player1, Sound.BLOCK_BEACON_ACTIVATE, 1, 1);
            player2.playSound(player2, Sound.BLOCK_BEACON_ACTIVATE, 1, 1);
        }, 30L);

        new BukkitRunnable() {
            @Override
            public void run() {
                if (finished.get()) cancel();

                player1.playSound(player1, Sound.BLOCK_BEACON_AMBIENT, 1, 1);
                player2.playSound(player2, Sound.BLOCK_BEACON_AMBIENT, 1, 1);
            }
        }.runTaskTimer(Tether.getInstance(), 40L, 40L);

        new BukkitRunnable() {
            int i = 0;
            @Override
            public void run() {
                if (i >= 100 || finished.get()) {
                    cancel();
                }

                player1.teleport(new Location(player1.getWorld(), player1.getLocation().getX(), player1.getLocation().getY() + 0.01, player1.getLocation().getZ(), 0, 0));
                player2.teleport(new Location(player2.getWorld(), player2.getLocation().getX(), player2.getLocation().getY() + 0.01, player2.getLocation().getZ(), 180 ,0));

                i++;
            }
        }.runTaskTimer(Tether.getInstance(), 100L, 1L);

        new BukkitRunnable() {
            @Override
            public void run() {
                if (finished.get()) cancel();

                Location p1Loc = player1.getLocation();
                p1Loc.setY(p1Loc.getY() + 2.2);
                Location p2Loc = player2.getLocation();
                p2Loc.setY(p2Loc.getY() + 2.2);

                p1Loc.getWorld().spawnParticle(Particle.HEART, p1Loc, 0,0,0,0,0);
                p2Loc.getWorld().spawnParticle(Particle.HEART, p2Loc, 0,0,0,0,0);
            }
        }.runTaskTimer(Tether.getInstance(), 120L, 1L);

        Bukkit.getScheduler().scheduleSyncDelayedTask(Tether.getInstance(), () -> {
            finished.set(true);

            PlayerListeners.retethering.remove(player1);
            PlayerListeners.retethering.remove(player2);

            if (Tethers.tethers.containsKey(player1)) {
                Tethers.tethers.remove(Tethers.tethers.get(player1));
                Tethers.tethers.remove(player1);
            }
            if (Tethers.tethers.containsKey(player2)) {
                Tethers.tethers.remove(Tethers.tethers.get(player2));
                Tethers.tethers.remove(player2);
            }

            if (Tether.getInstance().getConfig().get("tethers." + player1.getUniqueId()) != null && Tether.getInstance().getConfig().get("tethers." + player2.getUniqueId()) != null) {
                OfflinePlayer p1OldTether = Bukkit.getOfflinePlayer(UUID.fromString(Tether.getInstance().getConfig().getString("tethers." + player1.getUniqueId())));
                OfflinePlayer p2OldTether = Bukkit.getOfflinePlayer(UUID.fromString(Tether.getInstance().getConfig().getString("tethers." + player2.getUniqueId())));
                Tether.getInstance().getConfig().set("playerEffects." + p1OldTether.getUniqueId().toString(), null);
                Tether.getInstance().getConfig().set("playerEffects." + p2OldTether.getUniqueId().toString(), null);
                RegisterTether.CreateTether(p1OldTether, p2OldTether);
                if (p1OldTether.isOnline()) {
                    p1OldTether.getPlayer().sendMessage(ChatColor.translateAlternateColorCodes('&', Tether.PREFIX + "&cYour old tether has been severed. You are now tethered to: " + p2OldTether.getName()));
                }
                if (p2OldTether.isOnline()) {
                    p2OldTether.getPlayer().sendMessage(ChatColor.translateAlternateColorCodes('&', Tether.PREFIX + "&cYour old tether has been severed. You are now tethered to: " + p1OldTether.getName()));
                }
            } else {
                if (Tether.getInstance().getConfig().get("tethers." + player1.getUniqueId()) != null) {
                    Tether.getInstance().getConfig().set("tethers." + Tether.getInstance().getConfig().getString("tethers." + player1.getUniqueId()), null);
                }
                if (Tether.getInstance().getConfig().get("tethers." + player2.getUniqueId()) != null) {
                    Tether.getInstance().getConfig().set("tethers." + Tether.getInstance().getConfig().getString("tethers." + player2.getUniqueId()), null);
                }
                Tether.getInstance().getConfig().set("tethers." + player1.getUniqueId(), null);
                Tether.getInstance().getConfig().set("tethers." + player2.getUniqueId(), null);
                Tether.getInstance().saveConfig();
            }

            Tether.getInstance().getConfig().set("playerEffects."+player1.getUniqueId().toString(), null);
            Tether.getInstance().getConfig().set("playerEffects."+player2.getUniqueId().toString(), null);
            Tether.getInstance().saveConfig();
            RegisterTether.CreateTether(player1, player2);

            player1.sendMessage(ChatColor.translateAlternateColorCodes('&', Tether.PREFIX + "&aRetether successful. You are now tethered to " + player2.getName() + "."));
            player2.sendMessage(ChatColor.translateAlternateColorCodes('&', Tether.PREFIX + "&aRetether successful. You are now tethered to " + player1.getName() + "."));

            player1.playSound(player1, Sound.ENTITY_PLAYER_LEVELUP, 1, 1);
            player2.playSound(player2, Sound.ENTITY_PLAYER_LEVELUP, 1, 1);

            player1.playSound(player1, Sound.ITEM_TOTEM_USE, 1, 1);
            player2.playSound(player2, Sound.ITEM_TOTEM_USE, 1, 1);


            Location p1Loc = player1.getLocation();
            p1Loc.setY(p1Loc.getY() + 1.5);
            Location p2Loc = player2.getLocation();
            p2Loc.setY(p2Loc.getY() + 1.5);

            player1.getWorld().spawnParticle(Particle.TOTEM_OF_UNDYING, p1Loc, 10);
            player2.getWorld().spawnParticle(Particle.TOTEM_OF_UNDYING, p2Loc, 10);

            player1.setHealth(player1.getMaxHealth());
            player1.setFoodLevel(20);
            player1.setSaturation(20);
        }, 300L);
    }
}
