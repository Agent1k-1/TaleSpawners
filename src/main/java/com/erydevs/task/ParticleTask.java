package com.erydevs.task;

import com.erydevs.config.Configs;
import com.erydevs.manager.SpawnerManager;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.bukkit.scheduler.BukkitRunnable;

@RequiredArgsConstructor
public class ParticleTask extends BukkitRunnable {
    private final SpawnerManager spawnerManager;
    private final Configs configs;
    @Getter
    private long nextRun = 0;

    @Override
    public void run() {
        long currentTick = System.currentTimeMillis() / 50;

        if (currentTick >= nextRun) {
            spawnerManager.getSpawners().keySet().forEach(location ->
                configs.getParticleEffect().spawn(location)
            );

            int randomInterval = configs.getParticleEffect().getRandomInterval();
            nextRun = currentTick + randomInterval;
        }
    }
}
