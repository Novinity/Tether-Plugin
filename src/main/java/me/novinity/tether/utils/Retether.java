package me.novinity.tether.utils;

import me.novinity.tether.Tether;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.Random;
import java.util.UUID;

public class Retether {
    public static void RetetherAll() {
        Tether.getInstance().getConfig().set("tethers", null);
        ArrayList<Player> players = (ArrayList<Player>) Tether.getInstance().getServer().getOnlinePlayers();
        for (Player player :
                Tether.getInstance().getServer().getOnlinePlayers()) {
            if (players.contains(player)) {
                players.remove(player);
                if (players.isEmpty()) {
                    continue;
                }
                Random rn = new Random();
                OfflinePlayer tetherTarget = RetetherRandom(player);
                if (tetherTarget != null) {
                    players.remove(tetherTarget);
                }
            }
        }
    }

    public static OfflinePlayer RetetherRandom(Player player) {
        ArrayList<OfflinePlayer> players = new ArrayList<>();
        for (String username : Tether.getInstance().getConfig().getStringList("possiblePlayers")) {
            OfflinePlayer plr = Bukkit.getOfflinePlayer(username);
            if (Tether.getInstance().getConfig().get("tethers." + plr.getUniqueId()) == null && !plr.getName().equalsIgnoreCase(player.getName())
                    && !Tether.getInstance().getConfig().getStringList("initializedPlayers").contains(plr.getUniqueId().toString()) ) {
                players.add(plr);
            }
        }
        if (players.isEmpty()) {
            System.out.println("players is empty!!! :(");
            return null;
        }

        Random rn = new Random();
        OfflinePlayer tetherTarget = players.get(rn.nextInt(players.size()));
        if (tetherTarget == null || !tetherTarget.hasPlayedBefore()) {
            for (OfflinePlayer plr : players) {
                if (plr != null && plr.hasPlayedBefore()) {
                    tetherTarget = plr;
                    break;
                }
            }
        }
        if (tetherTarget != null) {
            Tether.getInstance().getConfig().set("playerEffects." + player.getUniqueId().toString(), null);
            Tether.getInstance().getConfig().set("playerEffects." + tetherTarget.getUniqueId().toString(), null);
            Tether.getInstance().saveConfig();

            RegisterTether.CreateTether(player, tetherTarget);
            return tetherTarget;
        }
        return null;
    }

    public static void RetetherSpecific(OfflinePlayer player1, OfflinePlayer player2) {
        String currentTether1 = (String)Tether.getInstance().getConfig().get("tethers." + player1.getUniqueId());
        String currentTether2 = (String) Tether.getInstance().getConfig().get("tethers." + player2.getUniqueId());
        if (currentTether1 != null) {
            Tethers.Sever(player1);
        }
        if (currentTether2 != null) {
            Tethers.Sever(player2);
        }

        if (player1.isOnline() && player2.isOnline()) {
            RegisterTether.CreateTether(player1, player2);
        }
    }
}
