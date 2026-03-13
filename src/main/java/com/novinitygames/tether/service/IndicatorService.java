package com.novinitygames.tether.service;

import com.novinitygames.tether.Tether;
import com.novinitygames.tether.data.DataManager;
import com.novinitygames.tether.data.TetherType;
import net.md_5.bungee.api.ChatMessageType;
import net.md_5.bungee.api.chat.TextComponent;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.OfflinePlayer;
import org.bukkit.Sound;
import org.bukkit.entity.Player;

import java.util.Random;
import java.util.UUID;

public class IndicatorService {
    public static void Initialize() {
        Bukkit.getScheduler().runTaskTimer(Tether.getInstance(), () -> {
            for (Player player : Bukkit.getOnlinePlayers()) {
                UpdateIndicator(player);
            }
        }, 0L, 5L);
    }

    private static void UpdateIndicator(Player player) {
        if (DataManager.CONFIG.tetherIndicatorDisabled.contains(player.getUniqueId().toString())) {
            return;
        }

        TetherType tether = TetherService.getTetherWithPlayer(player);
        if (tether == null || tether.separated) return;

        player.spigot().sendMessage(
                ChatMessageType.ACTION_BAR,
                TextComponent.fromLegacy(ChatColor.translateAlternateColorCodes('&', "&4You are tethered to &c" + tether.getOppositePlayer(player).getName()))
        );
    }

    public static void ShowFirstTimeTether(Player player, OfflinePlayer tether) {
        if (tether == null || !tether.hasPlayedBefore()) return;
        DataManager.CONFIG.hasSeenTetherPicker.add(player.getUniqueId().toString());

        Random rand = new Random();

        for (int i = 0; i <= 7; i++) {
            int finalI = i;
            Bukkit.getScheduler().runTaskLater(Tether.getInstance(), () -> {
                if (finalI == 7) {
                    player.sendTitle(ChatColor.GREEN + tether.getName(), "is your Tether.");
                    player.playSound(player.getLocation(), Sound.BLOCK_NOTE_BLOCK_HARP, 1f, 1.3f);
                } else {
                    if (DataManager.CONFIG.initializedPlayers.isEmpty()) return;

                    String randomUuid = DataManager.CONFIG.initializedPlayers.get(rand.nextInt(DataManager.CONFIG.initializedPlayers.size()));
                    OfflinePlayer offlinePlayer = Bukkit.getOfflinePlayer(UUID.fromString(randomUuid));

                    if (offlinePlayer == null || !offlinePlayer.hasPlayedBefore()) return;

                    player.sendTitle(ChatColor.RED + offlinePlayer.getName(), "");
                    player.playSound(player.getLocation(), Sound.BLOCK_NOTE_BLOCK_HAT, 1f, 1f);
                }
            }, i * 5L);
        }
    }
}
