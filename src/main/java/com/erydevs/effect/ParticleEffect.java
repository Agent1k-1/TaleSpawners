package com.erydevs.effect;

import lombok.RequiredArgsConstructor;
import org.bukkit.Location;
import org.bukkit.Particle;

@RequiredArgsConstructor
public class ParticleEffect {
    private final boolean enabled;
    private final double offsetX;
    private final double offsetY;
    private final double offsetZ;
    private final int count;
    private final double speed;

    public void spawn(Location location) {
        if (!enabled || location.getWorld() == null) {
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
}
