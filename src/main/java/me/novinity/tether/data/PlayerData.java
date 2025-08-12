package me.novinity.tether.data;

import org.bukkit.entity.Player;

import javax.annotation.Nullable;

public class PlayerData {
    public Player player;

    public boolean isTethered = false;
    public PlayerData(Player player, @Nullable boolean isTethered) {
        this.player = player;
        this.isTethered = isTethered;
    }
}
