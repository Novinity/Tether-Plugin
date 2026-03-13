package com.novinitygames.tether.data;

import org.bukkit.entity.Player;

import java.util.Arrays;

public class TetherType {
    public Player[] players = new Player[2];
    public boolean separated = false;

    public TetherType(Player player1, Player player2)
    {
        players[0] = player1;
        players[1] = player2;
    }

    public void Sync(Player reference) {
        if (!hasPlayer(reference) || separated) return;

        Player toSync = getOppositePlayer(reference);

        if (reference.isDead()) {
            toSync.setHealth(0);
            return;
        }

        toSync.setHealth(reference.getHealth());
        toSync.setFoodLevel(reference.getFoodLevel());
        toSync.setSaturation(reference.getSaturation());
        toSync.setExp(reference.getExp());
        toSync.setLevel(reference.getLevel());
    }

    public boolean hasPlayer(Player player) {
        for (Player p : players) {
            if (p.equals(player)) return true;
        }
        return false;
    }

    public Player getOppositePlayer(Player player) {
        if (!hasPlayer(player)) return null;
        for (Player p : players) {
            if (!p.equals(player)) return p;
        }
        return null;
    }
}
