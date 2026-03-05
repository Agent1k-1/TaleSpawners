package com.erydevs.effect;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.bukkit.Location;
import org.bukkit.Particle;

@Getter
@RequiredArgsConstructor
public class ParticleEffect {
    private final boolean enabled;
    private final int intervalMin;
    private final int intervalMax;
    private final boolean checkPlayers;
    private final double offsetX;
    private final double offsetY;
    private final double offsetZ;
    private final int count;
    private final double speed;

    public void spawn(Location location) {
        if (!enabled || location.getWorld() == null) {
            return;
        }

        if (checkPlayers && !hasPlayersNearby(location)) {
            return;
        }

        Location particleLoc = location.clone().add(0.5, 0.5, 0.5);
        location.getWorld().spawnParticle(
                Particle.FLAME,
                particleLoc,
                count,
                offsetX,
                offsetY,
                offsetZ,
                speed
        );
    }

    private boolean hasPlayersNearby(Location location) {
        return location.getWorld().getNearbyPlayers(location, 20).size() > 0;
    }

    public int getRandomInterval() {
        if (intervalMin >= intervalMax) {
            return intervalMin;
        }
        return intervalMin + (int) (Math.random() * (intervalMax - intervalMin + 1));
    }
}
