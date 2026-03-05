package com.erydevs.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.bukkit.Location;

@Getter
@AllArgsConstructor
public class Spawner {
    private Location location;
    private long lastPaymentTime;

    public void updatePaymentTime() {
        this.lastPaymentTime = System.currentTimeMillis();
    }

    public boolean canGetPayment(int cooldownSeconds) {
        return System.currentTimeMillis() - lastPaymentTime >= cooldownSeconds * 1000L;
    }
}