package com.novinitygames.tether.data;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.novinitygames.tether.Tether;
import org.bukkit.Bukkit;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.logging.Level;

public class DataManager {
    public static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path DATA_PATH = Tether.getInstance().getDataFolder().toPath().resolve("tether-data.json");

    public static TetherDataConfig CONFIG;

    public static void load() {
        try {
            if (Files.exists(DATA_PATH)) {
                CONFIG = GSON.fromJson(Files.readString(DATA_PATH), TetherDataConfig.class);
            }  else {
                CONFIG = new TetherDataConfig();
                save();
            }
        } catch (IOException e) {
            Tether.getInstance().getLogger().log(Level.SEVERE, "Failed to load config!", e);
        }
    }

    public static void save() {
        try {
            Files.writeString(DATA_PATH, GSON.toJson(CONFIG));
        } catch (IOException e) {
            Tether.getInstance().getLogger().log(Level.SEVERE, "Failed to save config!", e);
        }
    }

    public static void saveInterval() {
        Bukkit.getScheduler().runTaskTimer(Tether.getInstance(), DataManager::save, 20*60L, 20*60L);
    }
}
