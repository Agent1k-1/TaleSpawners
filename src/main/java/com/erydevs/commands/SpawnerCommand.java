package com.erydevs.commands;

import com.erydevs.config.Configs;
import com.erydevs.papi.PlaceholderAPIHook;
import com.erydevs.utils.HexUtils;
import lombok.RequiredArgsConstructor;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.plugin.java.JavaPlugin;

@RequiredArgsConstructor
public class SpawnerCommand implements CommandExecutor {
    private final Configs configs;
    private final JavaPlugin plugin;

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!sender.hasPermission("spawners.give")) {
            sender.sendMessage(HexUtils.colorize(configs.getErrorPermissionMessage()));
            return true;
        }

        if (args.length < 1) {
            configs.getSpawnerCommandMessage().forEach(msg -> {
                String formatted = PlaceholderAPIHook.setPlaceholders(getPlayer(sender), msg);
                sender.sendMessage(HexUtils.colorize(formatted));
            });
            return true;
        }

        if ("give".equalsIgnoreCase(args[0])) {
            return handleGive(sender, args);
        } else if ("reload".equalsIgnoreCase(args[0])) {
            return handleReload(sender);
        }

        return true;
    }

    private boolean handleReload(CommandSender sender) {
        if (!sender.hasPermission("config.reload")) {
            sender.sendMessage(HexUtils.colorize(configs.getErrorPermissionMessage()));
            return true;
        }

        configs.reload(plugin);
        String message = PlaceholderAPIHook.setPlaceholders(getPlayer(sender), configs.getConfigReloadMessage());
        sender.sendMessage(HexUtils.colorize(message));
        return true;
    }

    private boolean handleGive(CommandSender sender, String[] args) {
        if (args.length < 4) {
            configs.getSpawnerCommandMessage().forEach(msg -> {
                String formatted = PlaceholderAPIHook.setPlaceholders(getPlayer(sender), msg);
                sender.sendMessage(HexUtils.colorize(formatted));
            });
            return true;
        }

        Player target = Bukkit.getPlayer(args[1]);
        if (target == null) {
            String message = PlaceholderAPIHook.setPlaceholders(getPlayer(sender), configs.getNoPlayerMessage());
            sender.sendMessage(HexUtils.colorize(message));
            return true;
        }

        if (!args[2].equalsIgnoreCase(configs.getItemKey())) {
            String message = PlaceholderAPIHook.setPlaceholders(getPlayer(sender), configs.getNoItemMessage());
            sender.sendMessage(HexUtils.colorize(message));
            return true;
        }

        int amount = parseInt(args[3], 1);
        ItemStack spawner = createSpawner(amount);

        target.getInventory().addItem(spawner);
        String message = PlaceholderAPIHook.setPlaceholders(getPlayer(sender), configs.getGivedMessage());
        sender.sendMessage(HexUtils.colorize(message));

        return true;
    }

    private ItemStack createSpawner(int amount) {
        ItemStack item = new ItemStack(Material.SPAWNER, amount);
        ItemMeta meta = item.getItemMeta();
        
        if (meta != null) {
            meta.setDisplayName(HexUtils.colorize(configs.getSpawnerName()));
            meta.setLore(configs.getSpawnerLore()
                    .stream()
                    .map(HexUtils::colorize)
                    .collect(java.util.stream.Collectors.toList()));
            item.setItemMeta(meta);
        }

        return item;
    }

    private int parseInt(String value, int defaultValue) {
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException e) {
            return defaultValue;
        }
    }

    private Player getPlayer(CommandSender sender) {
        return sender instanceof Player ? (Player) sender : null;
    }
}

