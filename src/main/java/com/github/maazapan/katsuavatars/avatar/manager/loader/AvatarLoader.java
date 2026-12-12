package com.github.maazapan.katsuavatars.avatar.manager.loader;

import com.github.maazapan.katsuavatars.KatsuAvatars;
import com.github.maazapan.katsuavatars.avatar.Avatar;
import com.github.maazapan.katsuavatars.avatar.manager.AvatarManager;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;

import java.io.File;

public class AvatarLoader {

    private final KatsuAvatars plugin;
    private final FileConfiguration config;
    private final AvatarManager avatarManager;

    private final File file;

    public AvatarLoader(KatsuAvatars plugin) {
        this.avatarManager = plugin.getAvatarManager();
        this.file = new File(plugin.getDataFolder() + "/data/saves.yml");
        this.config = YamlConfiguration.loadConfiguration(file);
        this.plugin = plugin;
    }

    /**
     * Load the avatars from the saves.yml file.
     */
    public void load() {

        if (!config.contains("avatars")) return;
        try {
            config.getConfigurationSection("avatars").getKeys(false).forEach(name -> {
                String[] colors = config.getString("avatars." + name).split(",");

                Avatar avatar = new Avatar(name, colors);
                avatar.setStored(true);

                avatarManager.getCache().put(name, avatar);
            });
        } catch (Exception e) {
            plugin.getLogger().warning("Ha occurred error loading the avatars.");
            e.printStackTrace();
            return;
        }
        plugin.getLogger().info("Avatars loaded successfully.");
    }

    /**
     * Save the avatars in the saves.yml file.
     */
    public void save() {
        avatarManager.getCache().cleanUp();
        config.set("avatars", null);

        avatarManager.getCache().asMap().forEach((name, avatar) -> {
            if (!avatar.isStored()) return;

            config.set("avatars." + name, String.join(",", avatar.getColors()));
        });

        try {
            config.save(file);
            plugin.getLogger().info("Avatars saved successfully.");

        } catch (Exception e) {
            plugin.getLogger().warning("Ha occurred error saving the avatars.");
            e.printStackTrace();
        }
    }
}
