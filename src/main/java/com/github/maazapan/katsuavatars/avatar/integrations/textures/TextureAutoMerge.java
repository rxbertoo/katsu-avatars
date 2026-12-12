package com.github.maazapan.katsuavatars.avatar.integrations.textures;

import com.github.maazapan.katsuavatars.KatsuAvatars;
import com.github.maazapan.katsuavatars.utils.KatsuUtils;
import org.bukkit.Bukkit;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Paths;

public class TextureAutoMerge {

    private final KatsuAvatars plugin;
    private final String[] textureProviders = {
            "ItemsAdder",
            "Oraxen"
    };

    public TextureAutoMerge(KatsuAvatars plugin) {
        this.plugin = plugin;
    }

    /**
     * Attempt to merge textures automatically.
     */
    public void attemptTextureMerge() {
        FileConfiguration config = plugin.getConfig();

        if (!config.getBoolean("config.texture-pack.enable")) return;
        for (String provider : textureProviders) {
            if (Bukkit.getPluginManager().getPlugin(provider) == null) continue;

            try {
                plugin.getLogger().info("Detected texture provider: " + provider + ". Attempting to merge textures automatically.");
                config.set("config.texture-pack.enable", false);
                config.save(new File(plugin.getDataFolder(), "config.yml"));

                if (!Files.exists(Paths.get(plugin.getDataFolder() + "/resourcepack/"))) {
                    Files.createDirectories(Paths.get(plugin.getDataFolder() + "/resourcepack/assets/minecraft/font/"));

                    String[] files = {
                            "resourcepack/assets/minecraft/font/default.json",
                            "resourcepack/assets/minecraft/font/katsuavatars.ttf",
                            "resourcepack/pack.mcmeta"
                    };

                    for (String file : files) {
                        plugin.saveResource(file, false);
                    }
                }

                String destinationRoute = "plugins/";

                switch (provider) {
                    case "ItemsAdder": {
                        destinationRoute += "ItemsAdder/contents/katsuavatars/resourcepack/";
                    }
                    break;

                    case "Oraxen": {
                        destinationRoute += "Oraxen/pack/";
                    }
                    break;
                }

                // Copy the textures to the provider's resource pack folder.
                KatsuUtils.copyFolder(
                        Paths.get(plugin.getDataFolder() + "/resourcepack/"),
                        Paths.get(destinationRoute )
                );

            } catch (Exception e) {
                plugin.getLogger().severe("Failed to merge textures automatically for provider: " + provider);
                e.printStackTrace();
            }
        }
    }
}
