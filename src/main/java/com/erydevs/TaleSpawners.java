package com.erydevs;

import com.erydevs.commands.SpawnerCommand;
import com.erydevs.commands.tab.SpawnerTabCompleter;
import com.erydevs.config.Configs;
import com.erydevs.economy.VaultHook;
import com.erydevs.listener.SpawnerListener;
import com.erydevs.manager.SpawnerManager;
import com.erydevs.papi.PlaceholderAPIHook;
import com.erydevs.task.SpawnerTask;
import com.erydevs.task.ParticleTask;
import lombok.Getter;
import org.bukkit.Bukkit;
import org.bukkit.scheduler.BukkitTask;
import org.bukkit.plugin.java.JavaPlugin;

@Getter
public final class TaleSpawners extends JavaPlugin {
    private Configs configs;
    private SpawnerManager spawnerManager;
    private VaultHook vaultHook;
    private SpawnerListener spawnerListener;
    private BukkitTask spawnerTask;
    private BukkitTask particleTask;

    @Override
    public void onEnable() {
        initializeConfigs();
        initializeEconomy();
        initializeCommands();
        registerListeners();
        registerPlaceholderAPI();
        startSpawnerTask();
    }

    private void initializeConfigs() {
        this.configs = new Configs(this);
    }

    private void initializeEconomy() {
        this.vaultHook = new VaultHook(this);
    }

    private void initializeCommands() {
        this.spawnerManager = new SpawnerManager();
        this.spawnerListener = new SpawnerListener(spawnerManager, configs, vaultHook);

        SpawnerCommand spawnerCommand = new SpawnerCommand(configs, this);
        getCommand("spawners").setExecutor(spawnerCommand);
        getCommand("spawners").setTabCompleter(new SpawnerTabCompleter(configs));
    }

    private void registerListeners() {
        registerListener(spawnerListener);
    }

    private void registerListener(Object listener) {
        Bukkit.getPluginManager().registerEvents((org.bukkit.event.Listener) listener, this);
    }

    private void registerPlaceholderAPI() {
        if (Bukkit.getPluginManager().getPlugin("PlaceholderAPI") != null) {
            new PlaceholderAPIHook().register();
        }
    }

    private void startSpawnerTask() {
        this.spawnerTask = new SpawnerTask(spawnerManager, configs, vaultHook)
                .runTaskTimer(this, 0L, 20L * configs.getCooldown());
        this.particleTask = new ParticleTask(spawnerManager, configs)
                .runTaskTimer(this, 0L, 1L);
    }

    @Override
    public void onDisable() {
        if (spawnerTask != null) {
            spawnerTask.cancel();
        }
        if (particleTask != null) {
            particleTask.cancel();
        }
        if (configs != null) {
            configs.reload(this);
        }
    }
}

