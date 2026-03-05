package com.erydevs.task;

import com.erydevs.config.Configs;
import com.erydevs.economy.VaultHook;
import com.erydevs.manager.SpawnerManager;
import com.erydevs.model.Spawner;
import com.erydevs.papi.PlaceholderAPIHook;
import com.erydevs.utils.HexUtils;
import lombok.RequiredArgsConstructor;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;

@RequiredArgsConstructor
public class SpawnerTask extends BukkitRunnable {
    private final SpawnerManager spawnerManager;
    private final Configs configs;
    private final VaultHook vaultHook;

    @Override
    public void run() {
        spawnerManager.getSpawners().forEach((location, spawner) -> {
            if (spawner.canGetPayment(configs.getCooldown())) {
                distributePayment(location, spawner);
            }
        });
    }

    private void distributePayment(Location spawnerLoc, Spawner spawner) {
        spawnerLoc.getWorld().getNearbyPlayers(spawnerLoc, configs.getRadius()).forEach(player ->
                giveMoneyToPlayer(player, spawner)
        );
        spawner.updatePaymentTime();
    }

    private void giveMoneyToPlayer(Player player, Spawner spawner) {
        int money = getRandomMoney();
        vaultHook.depositMoney(player, money);

        configs.getGiveMoneyMessage().forEach(msg -> {
            String formatted = msg.replace("%money%", String.valueOf(money));
            formatted = PlaceholderAPIHook.setPlaceholders(player, formatted);
            player.sendMessage(HexUtils.colorize(formatted));
        });
    }

    private int getRandomMoney() {
        int range = configs.getMaxMoney() - configs.getMinMoney() + 1;
        return configs.getMinMoney() + (int)(Math.random() * range);
    }
}
