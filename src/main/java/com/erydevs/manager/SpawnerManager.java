package com.erydevs.manager;

import com.erydevs.model.Spawner;
import lombok.Getter;
import org.bukkit.Location;
import org.bukkit.block.Block;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Getter
public class SpawnerManager {
    private final Map<Location, Spawner> spawners = new HashMap<>();

    public void registerSpawner(Location location) {
        spawners.put(location, new Spawner(location, 0));
    }

    public void unregisterSpawner(Location location) {
        spawners.remove(location);
    }

    public Optional<Spawner> getSpawner(Location location) {
        return Optional.ofNullable(spawners.get(location));
    }

    public boolean isSpawner(Block block) {
        return spawners.containsKey(block.getLocation());
    }
}

