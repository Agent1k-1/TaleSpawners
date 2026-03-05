package com.erydevs.task;

import com.erydevs.config.Configs;
import com.erydevs.manager.SpawnerManager;
import lombok.RequiredArgsConstructor;
import org.bukkit.scheduler.BukkitRunnable;

@RequiredArgsConstructor
public class ParticleTask extends BukkitRunnable {
    private final SpawnerManager spawnerManager;
    private final Configs configs;

    @Override
    public void run() {
        spawnerManager.getSpawners().keySet().forEach(location ->
            configs.getParticleEffect().spawn(location)
        );
   }
}
