package com.erydevs.papi;

import me.clip.placeholderapi.expansion.PlaceholderExpansion;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class PlaceholderAPIHook extends PlaceholderExpansion {

    @Override
    @NotNull
    public String getIdentifier() {
        return "spawners";
    }

    @Override
    @NotNull
    public String getAuthor() {
        return "Agent1k";
    }

    @Override
    @NotNull
    public String getVersion() {
        return "1.0";
    }

    @Override
    public String onPlaceholderRequest(Player player, @NotNull String params) {
        if (player == null) {
            return "";
        }

        if (params.equalsIgnoreCase("coordinates")) {
            return player.getLocation().getBlockX() + " " +
                   player.getLocation().getBlockY() + " " +
                   player.getLocation().getBlockZ();
        }

        return null;
    }

    public static String setPlaceholders(Player player, String text) {
        if (text == null || text.isEmpty()) {
            return text;
        }

        if (player == null) {
            return text;
        }

        try {
            return me.clip.placeholderapi.PlaceholderAPI.setPlaceholders(player, text);
        } catch (Exception e) {
            return text;
        }
    }
}

