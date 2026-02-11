package me.novinity.tether.listeners;

import me.novinity.tether.Tether;
import me.novinity.tether.data.PlayerData;
import me.novinity.tether.data.TetherRequest;
import me.novinity.tether.utils.ItemUtils;
import me.novinity.tether.utils.RegisterTether;
import me.novinity.tether.utils.Retether;
import me.novinity.tether.utils.Tethers;
import org.bukkit.*;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.entity.*;
import org.bukkit.event.inventory.CraftItemEvent;
import org.bukkit.event.inventory.PrepareItemCraftEvent;
import org.bukkit.event.player.*;
import org.bukkit.inventory.ItemStack;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.logging.Level;

import static me.novinity.tether.utils.ItemUtils.*;

public class PlayerListeners implements Listener {
    public ArrayList<TetherRequest> tetherRequests = new ArrayList<TetherRequest>();
    public ArrayList<Player> tetherRequestCooldowns = new ArrayList<>();
    public static ArrayList<Player> retethering = new ArrayList<>();
    public static Map<Player, Long> inCombat = new HashMap<>();

    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent event) {
        if (!Tether.getInstance().getConfig().getBoolean("hasBegun", false) || !Tether.getInstance().getConfig().getStringList("possiblePlayers").contains(event.getPlayer().getName()))
            return;
        if (!Tether.getInstance().getConfig().getStringList("initializedPlayers").contains(event.getPlayer().getUniqueId().toString())) {
            OfflinePlayer plr = Retether.RetetherRandom(event.getPlayer());
            if (plr == null) {
                Bukkit.getLogger().log(Level.WARNING, "Failed to assign a tether to " + event.getPlayer().getName());
            } else {
                RegisterTether.RegisterTether(event.getPlayer());
                RegisterTether.TetherSelectionDisplay(event.getPlayer(), plr.getName());
            }
        } else {
            RegisterTether.RegisterTether(event.getPlayer());
        }
        Tether.playerDataMap.put(event.getPlayer(), new PlayerData(event.getPlayer(), Tethers.tethers.containsKey(event.getPlayer())));
        try {
            OfflinePlayer playersTether = Bukkit.getOfflinePlayer(UUID.fromString(Tether.getInstance().getConfig().getString(
                    "tethers."+event.getPlayer().getUniqueId(), "ec70bcaf-702f-4bb8-b48d-276fa52a780c")));
            if (playersTether != null && playersTether.getUniqueId().toString() != "ec70bcaf-702f-4bb8-b48d-276fa52a780c" && playersTether.isOnline()) {
                event.getPlayer().setHealth(playersTether.getPlayer().getHealth());
                event.getPlayer().setFoodLevel(playersTether.getPlayer().getFoodLevel());
                event.getPlayer().setExp(playersTether.getPlayer().getExp());
                event.getPlayer().setLevel(playersTether.getPlayer().getLevel());
            }
        } catch (Exception e) {
            Tether.getInstance().getLogger().log(Level.SEVERE, "Error while trying to get tether on player join");
        }
    }

    @EventHandler
    public void onMove(PlayerMoveEvent e) {
        if (retethering.contains(e.getPlayer())) {
            e.setCancelled(true);
        }
    }

    @EventHandler
    public void onVelocityEvent(PlayerVelocityEvent e) {
        if (retethering.contains(e.getPlayer())) {
            e.setCancelled(true);
        }
    }

    @EventHandler
    public void onPlayerDamage(EntityDamageEvent event) {
        if (event.getEntity() instanceof Player) {
            Player player = (Player) event.getEntity();
            if (retethering.contains(player)) {
                event.setCancelled(true);
                return;
            }
            if (!Tethers.tethers.containsKey(player)) return;
            Player tethered = Tethers.tethers.get(player);

            if (tethered != null && tethered.getHealth() != 0 && tethered.isOnline()) {
                if ((tethered.getInventory().getItemInMainHand().getType() == Material.TOTEM_OF_UNDYING || tethered.getInventory().getItemInOffHand().getType() == Material.TOTEM_OF_UNDYING)
                && player.getHealth() - event.getFinalDamage() <= 0 && !(player.getInventory().getItemInMainHand().getType() == Material.TOTEM_OF_UNDYING || player.getInventory().getItemInOffHand().getType() == Material.TOTEM_OF_UNDYING)) {
                    event.setCancelled(true);
                    tethered.damage(event.getFinalDamage());
                    player.playSound(player.getLocation(), Sound.ITEM_TOTEM_USE, 1f, 1f);
                    player.getWorld().spawnParticle(Particle.TOTEM_OF_UNDYING, player.getLocation(), 30);
                } else {
                    Bukkit.getScheduler().scheduleSyncDelayedTask(Tether.getInstance(), new Runnable() {
                        @Override
                        public void run() {
                            tethered.setHealth(player.getHealth());
                        }
                    }, 1L);
                }
            }
        }
    }

    @EventHandler
    public void onEntityDamageByEntity(EntityDamageByEntityEvent event) {
        if (event.getEntity() instanceof Player p) {
            if (event.getDamager() instanceof Player p2) {
                inCombat.put(p, System.currentTimeMillis());
                inCombat.put(p2, System.currentTimeMillis());
            }
        }
    }

    @EventHandler
    public void onHealthRegain(EntityRegainHealthEvent event) {
        if (event.getEntity() instanceof Player) {
            Player player = (Player) event.getEntity();
            Player tethered = Tethers.tethers.get(player);

            if (tethered != null && tethered.getHealth() != 0) {
                Bukkit.getScheduler().scheduleSyncDelayedTask(Tether.getInstance(), new Runnable() {
                    @Override
                    public void run() {
                        tethered.setHealth(player.getHealth());
                    }
                }, 1L);
            }
        }
    }

    @EventHandler
    public void onRespawn(PlayerRespawnEvent event) {
        Player player = event.getPlayer();
        Player tethered = Tethers.tethers.get(player);

        if (tethered != null) {
            player.setHealth(tethered.getHealth());
            player.setFoodLevel(tethered.getFoodLevel());
        }
    }

    @EventHandler
    public void onHungerChange(FoodLevelChangeEvent event) {
        if (event.getEntity() instanceof Player) {
            Player player = (Player) event.getEntity();
            Player tethered = Tethers.tethers.get(player);

            if (tethered != null) {
                Bukkit.getScheduler().scheduleSyncDelayedTask(Tether.getInstance(), new Runnable() {
                    @Override
                    public void run() {
                        tethered.setFoodLevel(player.getFoodLevel());
                        tethered.setSaturation(player.getSaturation());
                    }
                }, 1L);
            }
        }
    }

    @EventHandler
    public void onExpChange(PlayerExpChangeEvent event) {
        Player player = event.getPlayer();
        Player tethered = Tethers.tethers.get(player);

        if (tethered != null) {
            Bukkit.getScheduler().scheduleSyncDelayedTask(Tether.getInstance(), new Runnable() {
                @Override
                public void run() {
                    tethered.setExp(player.getExp());
                    tethered.setLevel(player.getLevel());
                }
            }, 1L);
        }
    }

    @EventHandler
    public void onCraftPrepare(PrepareItemCraftEvent e) {
        if (e.getRecipe() == null || e.getRecipe().getResult() == null) {
            return;
        }
        ItemStack result = e.getRecipe().getResult();
        ItemStack copy = result.clone();
        copy.setAmount(1);

        if (copy.equals(ItemUtils.getLifeCoreItem(1)) || copy.equals(ItemUtils.getExperienceCoreItem(1))
                || copy.equals(ItemUtils.getHungerCoreItem(1))) {
            for (int i = 0; i <  e.getInventory().getContents().length; i++) {
                ItemStack itemStack = e.getInventory().getContents()[i];
                if (itemStack == null || i != 5) continue;
                if (!itemStack.getType().equals(Material.POPPED_CHORUS_FRUIT) || (!itemStack.hasItemMeta() ||
                        !itemStack.getItemMeta().hasLore() || !itemStack.getItemMeta().getLore().get(0).equalsIgnoreCase("Core Shard"))) {
                    e.getInventory().setResult(null);
                    return;
                }
            }
        } else if (copy.equals(ItemUtils.getTetherItem(1))) {
            for (int i = 0; i < e.getInventory().getContents().length; i++) {
                ItemStack current = e.getInventory().getContents()[i];
                if (i != 5 && i != 8) {
                    if (!current.hasItemMeta() || !current.getItemMeta().hasLore()) {
                        e.getInventory().setResult(null);
                        return;
                    }
                }
                if (i == 1 || i == 3 || i == 7 || i == 9) {
                    if (!current.getItemMeta().getLore().get(0).equalsIgnoreCase("Link")) {
                        e.getInventory().setResult(null);
                        return;
                    }
                } else {
                    switch (i) {
                        case 2 -> {
                            if (!current.getItemMeta().getLore().get(0).equalsIgnoreCase("Life Core")) {
                                e.getInventory().setResult(null);
                                return;
                            }
                        }
                        case 4 -> {
                            if (!current.getItemMeta().getLore().get(0).equalsIgnoreCase("Experience Core")) {
                                e.getInventory().setResult(null);
                                return;
                            }
                        }
                        case 6 -> {
                            if (!current.getItemMeta().getLore().get(0).equalsIgnoreCase("Hunger Core")) {
                                e.getInventory().setResult(null);
                                return;
                            }
                        }
                    }
                }
            }
        } else if (copy.equals(ItemUtils.getSeparator(1))) {
            for (int i = 0; i < e.getInventory().getContents().length; i++) {
                ItemStack current = e.getInventory().getContents()[i];
                if (i == 1 || i == 3 || i == 7 || i == 9) {
                    if (!current.hasItemMeta() || !current.getItemMeta().hasLore() || !current.getItemMeta().getLore().get(0).equalsIgnoreCase("Link")) {
                        e.getInventory().setResult(null);
                        return;
                    }
                }
            }
        }
    }

    @EventHandler
    public void onInteractAtEntity(PlayerInteractAtEntityEvent event) {
        Player interactor = event.getPlayer();
        ItemStack heldItem = interactor.getInventory().getItemInMainHand();

        if (event.getRightClicked() instanceof Player interacted) {
            if (heldItem != null && heldItem.hasItemMeta() && heldItem.getItemMeta().hasLore()) {
                if (heldItem.getItemMeta().getLore().get(0).equalsIgnoreCase("Tether") && heldItem.getItemMeta().hasLore()) {
                    if (tetherRequestCooldowns.contains(interactor)) {
                        return;
                    }
                    tetherRequestCooldowns.add(interactor);
                    Bukkit.getScheduler().scheduleSyncDelayedTask(Tether.getInstance(), () -> {
                        tetherRequestCooldowns.remove(interactor);
                    }, 20L);
                    if (Tethers.tethers.containsKey(interactor) && Tethers.tethers.get(interactor).equals(interacted)) {
                        interactor.sendMessage(ChatColor.translateAlternateColorCodes('&', Tether.PREFIX + "&cYou are already tethered to this player."));
                        return;
                    }
                    ArrayList<TetherRequest> toRemove = new ArrayList<>();
                    boolean needsNewRequest = true;
                    for (TetherRequest request : tetherRequests) {
                        if (request.requester.equals(interactor)) {
                            if (!request.isExpired()) {
                                if (request.requestee.equals(interacted)) {
                                    interactor.sendMessage(ChatColor.translateAlternateColorCodes('&', Tether.PREFIX + "&cYou already have an outgoing request to this player."));
                                } else {
                                    interactor.sendMessage(ChatColor.translateAlternateColorCodes('&', Tether.PREFIX + "&cYou currently have an existing request to "
                                            + request.requestee.getName() + ". Please wait " + request.timeRemainingInSeconds() + " to send a new one."));
                                }
                                return;
                            }
                        } else if (request.requestee.equals(interactor) && request.requester.equals(interacted) && !request.isExpired()) {
                            needsNewRequest = false;
                            request.initiate(heldItem);
                            toRemove.add(request);
                        }
                    }
                    for (TetherRequest request : toRemove) {
                        tetherRequests.remove(request);
                    }

                    if (needsNewRequest) {
                        TetherRequest newRequest = new TetherRequest(interactor, interacted, heldItem);
                        tetherRequests.add(newRequest);
                        interactor.sendMessage(ChatColor.translateAlternateColorCodes('&', Tether.PREFIX + "&aYou have requested to tether to " +
                                interacted.getName() + "."));
                        interacted.sendMessage(ChatColor.translateAlternateColorCodes('&', Tether.PREFIX + "&a" + interactor.getName() +
                                " has requested to tether to you! Right click them with your own Tether to begin the link."));
                    }
                }
            }
        }
    }

    @EventHandler
    public void onInteract(PlayerInteractEvent event) {
        Player interactor = event.getPlayer();
        ItemStack heldItem = interactor.getInventory().getItemInMainHand();

        if (heldItem != null && heldItem.hasItemMeta() && heldItem.getItemMeta().hasLore()) {
            if (heldItem.getItemMeta().getLore().get(0).equalsIgnoreCase("Separator")) {
//                if (Tethers.tethers.containsKey(interactor) || Tether.getInstance().getConfig().getString("tethers." + interactor.getUniqueId().toString()) != null) {
//                    if (Tethers.tethers.containsKey(interactor)) {
//                        Tethers.tethers.get(interactor).sendMessage(ChatColor.RED + "Your tether has been severed.");
//                    }
//                    Tethers.Sever(interactor);
//                    interactor.playSound(interactor.getLocation(), Sound.BLOCK_ANVIL_DESTROY, 1.0f, 1.0f);
//                    interactor.sendMessage(ChatColor.RED + "Your tether has been severed.");
//                    heldItem.setAmount(heldItem.getAmount() - 1);
//                } else {
//                    interactor.sendMessage(ChatColor.RED + "You do not have a tether!");
//                }
                interactor.sendMessage(ChatColor.RED + "But the World refuses.");
            } else if (heldItem.getItemMeta().getLore().get(0).equalsIgnoreCase("Syringe") &&
                    (event.getAction() == Action.RIGHT_CLICK_AIR || event.getAction() == Action.RIGHT_CLICK_BLOCK)) {
                ItemUtils.UseSyringe(interactor, heldItem);
            }
        }
    }

    @EventHandler
    public void onDrop(PlayerDropItemEvent e) {
        ItemStack dropped = e.getItemDrop().getItemStack();
        if (dropped != null && dropped.hasItemMeta() && dropped.getItemMeta().hasLore() && dropped.getItemMeta().getLore().get(0).equalsIgnoreCase("Tether")) {
            for (TetherRequest request : tetherRequests) {
                if (request.requester.equals(e.getPlayer()) && !request.isExpired()) {
                    e.setCancelled(true);
                }
            }
        }
    }

    @EventHandler
    public void onDeath(PlayerDeathEvent e) {
        Player death = e.getEntity();
        String effect = Tether.getInstance().getConfig().getString("playerEffects." + death.getUniqueId(), null);
        if (effect != null) {
            ItemStack toAdd = null;
            switch (effect) {
                case "speed":
                    toAdd = getSpeedSyringe(1);
                    break;
                case "health":
                    toAdd = getHealthSyringe(1);
                    break;
                case "hov":
                    toAdd = getHovSyringe(1);
                    break;
                case "fire_resistance":
                    toAdd = getFireResSyringe(1);
                    break;
                case "haste":
                    toAdd = getHasteSyringe(1);
                    break;
                case "invis":
                    toAdd = getInvisSyringe(1);
                    break;
                case "water":
                    toAdd = getWaterSyringe(1);
                    break;
            }
            if (toAdd != null) {
                e.getDrops().add(toAdd);
                Tether.getInstance().getConfig().set("playerEffects." + death.getUniqueId(), null);
                Tether.getInstance().saveConfig();
            }
        }
    }

//    @EventHandler
//    public void onItemCraft(CraftItemEvent event) {
//        ItemStack result = event.getRecipe().getResult();
//        if (result.hasItemMeta() && result.getItemMeta().hasDisplayName() &&
//                result.getItemMeta().getDisplayName().equalsIgnoreCase(ItemUtils.getTetherItem(1).getItemMeta().getDisplayName())) {
//            if (event.getView().getPlayer().getInventory().firstEmpty() == -1) {
//                event.setCancelled(true);
//            } else {
//                event.getView().getPlayer().getInventory().addItem(ItemUtils.getTetherItem(1));
//            }
//        }
//    }
}
