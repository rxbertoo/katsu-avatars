package com.github.maazapan.katsuavatars.avatar.integrations;

import com.github.maazapan.katsuavatars.KatsuAvatars;
import com.github.maazapan.katsuavatars.avatar.integrations.bstats.Metrics;
import com.github.maazapan.katsuavatars.avatar.integrations.papi.AvatarExpansion;
import com.github.maazapan.katsuavatars.avatar.integrations.skin.SkinRestoreEvent;
import com.github.maazapan.katsuavatars.avatar.integrations.textures.TextureAutoMerge;
import net.skinsrestorer.api.SkinsRestorerProvider;
import net.skinsrestorer.api.event.SkinApplyEvent;
import org.bukkit.Bukkit;
import org.bukkit.plugin.PluginManager;

public class IntegrationManager {

    private final KatsuAvatars plugin;
    public static boolean hasSkinsRestorer = false;

    public IntegrationManager(KatsuAvatars plugin) {
        this.plugin = plugin;
    }

    /**
     * Load the integrations.
     */
    public void load() {
        PluginManager pluginManager = Bukkit.getPluginManager();

        // Added bStats metrics.
        Metrics metrics = new Metrics(plugin, 21867);


        // Check if the PlaceholderAPI plugin is installed.
        if (pluginManager.getPlugin("PlaceholderAPI") != null) {
          AvatarExpansion avatarExpansion = new AvatarExpansion(plugin);
          avatarExpansion.register();
        }

        // Attempt to merge textures automatically.
        TextureAutoMerge textureAutoMerge = new TextureAutoMerge(plugin);
        textureAutoMerge.attemptTextureMerge();

        // Check if the SkinsRestorer plugin is installed.
        if (pluginManager.getPlugin("SkinsRestorer") != null || pluginManager.getPlugin("SkinRestorer") != null) {
            SkinRestoreEvent event = new SkinRestoreEvent(plugin);

            // Check if the SkinRestore is in bungee server.
            if (SkinsRestorerProvider.get() == null) {
                plugin.getLogger().warning("SkinsRestorer in bungee, you need have SkinRestore in spigot and bungee server.");
                plugin.getLogger().warning("and connect to database a proxy and spigot.");
                return;
            }

            hasSkinsRestorer = true;

            // Subscribe to the SkinApplyEvent.
            SkinsRestorerProvider.get()
                    .getEventBus()
                    .subscribe(plugin, SkinApplyEvent.class, event::onSkinApplyEvent);
        }
    }
}
