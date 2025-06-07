package me.novinity.tether.data;

import me.novinity.tether.Tether;
import me.novinity.tether.utils.Tethers;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.util.ArrayList;
import java.util.List;

public class TetherRequest {
    public Player requester, requestee;
    public Long requestTime;
    public ItemStack tetherStack;
    public String uuid;

    private Boolean cancelled = false;

    public TetherRequest(Player requester, Player requestee, ItemStack tetherStack) {
        this.requester = requester;
        this.requestee = requestee;
        this.requestTime = System.currentTimeMillis();
        this.tetherStack = tetherStack;
        this.uuid = ChatColor.stripColor(tetherStack.getItemMeta().getLore().get(2));
    }

    public Boolean isExpired() {
        return System.currentTimeMillis() - requestTime > 60000 || cancelled;
    }

    public int timeRemainingInSeconds() {
        return Math.round(60 - ((float) (System.currentTimeMillis() - requestTime) / 1000));
    }

    public void cancel() {
        cancelled = true;
    }

    public void initiate(ItemStack tetherStack2) {
        ArrayList<String> usedTetherIds = (ArrayList<String>) Tether.getInstance().getConfig().getStringList("usedRetetherIds");
        if (usedTetherIds.contains(this.uuid) || usedTetherIds.contains(ChatColor.stripColor(tetherStack2.getItemMeta().getLore().get(2)))) {
            return;
        }
        usedTetherIds.add(this.uuid);
        usedTetherIds.add(ChatColor.stripColor(tetherStack2.getItemMeta().getLore().get(2)));
        Tether.getInstance().getConfig().set("usedRetetherIds", usedTetherIds);
        Tether.getInstance().saveConfig();

        tetherStack.setAmount(0);
        tetherStack2.setAmount(0);

        Tethers.BeginRetether(requester, requestee);
    }
}
