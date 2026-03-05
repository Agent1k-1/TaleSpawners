package com.erydevs.config;

import com.erydevs.effect.ParticleEffect;
import lombok.Getter;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.plugin.Plugin;
import java.util.List;

@Getter
public class Configs {
    private final Plugin plugin;
    private FileConfiguration config;
    private int minMoney;
    private int maxMoney;
    private int cooldown;
    private int radius;
    private String itemKey;
    private String spawnerName;
    private List<String> spawnerLore;
    private List<String> giveMoneyMessage;
    private List<String> spawnerCommandMessage;
    private String errorPermissionMessage;
    private String givedMessage;
    private String noPlayerMessage;
    private String noItemMessage;
    private String configReloadMessage;
    private List<String> spawnMessage;
    private List<String> mobSpawnerAddMessage;
    private List<String> deleteSpawnerMessage;
    private ParticleEffect particleEffect;

    public Configs(Plugin plugin) {
        this.plugin = plugin;
        plugin.saveDefaultConfig();
        loadConfig();
    }

    private void loadConfig() {
        this.config = plugin.getConfig();
        this.minMoney = config.getInt("settings.min");
        this.maxMoney = config.getInt("settings.max");
        this.cooldown = config.getInt("settings.cooldown");
        this.radius = config.getInt("settings.radius");
        this.itemKey = getItemKey();
        this.spawnerName = config.getString("settings-config.item." + itemKey + ".name");
        this.spawnerLore = config.getStringList("settings-config.item." + itemKey + ".lore");
        this.giveMoneyMessage = config.getStringList("messages.give-money");
        this.spawnerCommandMessage = config.getStringList("messages.spawner-command");
        this.errorPermissionMessage = config.getString("messages.spawner-error-permission");
        this.givedMessage = config.getString("messages.spawner-gived");
        this.noPlayerMessage = config.getString("messages.no-player");
        this.noItemMessage = config.getString("messages.no-item");
        this.configReloadMessage = config.getString("messages.config-reload");
        this.spawnMessage = config.getStringList("messages.spawner-spawn");
        this.mobSpawnerAddMessage = config.getStringList("messages.mob-spawner-add");
        this.deleteSpawnerMessage = config.getStringList("messages.delete-spawner");
        this.particleEffect = createParticleEffect();
    }

    public String getItemKey() {
        if (config.contains("settings-config.item")) {
            for (String key : config.getConfigurationSection("settings-config.item").getKeys(false)) {
                return key;
            }
        }
        return "spawner";
    }

    private ParticleEffect createParticleEffect() {
        boolean enabled = config.getBoolean("settings.particles.enabled");
        int intervalMin = config.getInt("settings.particles.interval-min", 10);
        int intervalMax = config.getInt("settings.particles.interval-max", 20);
        boolean checkPlayers = config.getBoolean("settings.particles.check-players", true);
        double offsetX = config.getDouble("settings.particles.offset-x");
        double offsetY = config.getDouble("settings.particles.offset-y");
        double offsetZ = config.getDouble("settings.particles.offset-z");
        int count = config.getInt("settings.particles.count");
        double speed = config.getDouble("settings.particles.speed");

        return new ParticleEffect(enabled, intervalMin, intervalMax, checkPlayers, offsetX, offsetY, offsetZ, count, speed);
    }

    public void reload(Plugin plugin) {
        plugin.reloadConfig();
        loadConfig();
    }
}


