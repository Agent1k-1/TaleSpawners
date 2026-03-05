package com.erydevs.listener;

import com.erydevs.config.Configs;
import com.erydevs.economy.VaultHook;
import com.erydevs.manager.SpawnerManager;
import com.erydevs.papi.PlaceholderAPIHook;
import com.erydevs.utils.HexUtils;
import lombok.RequiredArgsConstructor;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

@RequiredArgsConstructor
public class SpawnerListener implements Listener {
    private final SpawnerManager spawnerManager;
    private final Configs configs;
    private final VaultHook vaultHook;

    @EventHandler
    public void onSpawnerPlace(BlockPlaceEvent event) {
        ItemStack item = event.getItemInHand();
        if (!isCustomSpawner(item)) {
            return;
        }

        Location location = event.getBlock().getLocation();
        spawnerManager.registerSpawner(location);

        Player player = event.getPlayer();
        configs.getSpawnMessage().forEach(msg -> {
            String formatted = msg.replace("%spawner_coordinates%",
                    location.getBlockX() + " " + location.getBlockY() + " " + location.getBlockZ());
            formatted = PlaceholderAPIHook.setPlaceholders(player, formatted);
            player.sendMessage(HexUtils.colorize(formatted));
        });
    }

    @EventHandler
    public void onSpawnerBreak(BlockBreakEvent event) {
        Block block = event.getBlock();
        if (spawnerManager.isSpawner(block)) {
            spawnerManager.unregisterSpawner(block.getLocation());
            
            Location spawnerLoc = block.getLocation();
            Player breaker = event.getPlayer();
            
            spawnerLoc.getWorld().getNearbyPlayers(spawnerLoc, configs.getRadius()).forEach(nearbyPlayer -> {
                configs.getDeleteSpawnerMessage().forEach(msg -> {
                    String formatted = PlaceholderAPIHook.setPlaceholders(breaker, msg);
                    nearbyPlayer.sendMessage(HexUtils.colorize(formatted));
                });
            });
        }
    }

    @EventHandler
    public void onSpawnerInteract(PlayerInteractEvent event) {
        Block clickedBlock = event.getClickedBlock();
        if (clickedBlock == null || !spawnerManager.isSpawner(clickedBlock)) {
            return;
        }

        Player player = event.getPlayer();
        ItemStack item = player.getInventory().getItemInMainHand();
        
        if (isMobEgg(item)) {
            event.setCancelled(true);
            configs.getMobSpawnerAddMessage().forEach(msg -> {
                String formatted = PlaceholderAPIHook.setPlaceholders(player, msg);
                player.sendMessage(HexUtils.colorize(formatted));
            });
        }
    }

    private boolean isCustomSpawner(ItemStack item) {
        if (item == null || item.getType() != Material.SPAWNER) {
            return false;
        }

        ItemMeta meta = item.getItemMeta();
        return meta != null && meta.hasDisplayName() &&
                meta.getDisplayName().contains("✦");
    }

    private boolean isMobEgg(ItemStack item) {
        if (item == null) {
            return false;
        }

        String name = item.getType().name();
        return name.endsWith("_SPAWN_EGG") || name.contains("EGG");
    }
}
