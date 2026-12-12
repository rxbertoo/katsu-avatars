package com.github.maazapan.katsuavatars.listener;

import com.github.maazapan.katsuavatars.KatsuAvatars;
import com.github.maazapan.katsuavatars.avatar.manager.AvatarManager;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;


public class PlayerListener implements Listener {

    private final KatsuAvatars plugin;
    private final AvatarManager avatarManager;

    public PlayerListener(KatsuAvatars plugin) {
        this.avatarManager = plugin.getAvatarManager();
        this.plugin = plugin;
    }

    /**
     * When player join save the player head in the cache.
     *
     * @param event PlayerJoinEvent.
     */
    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent event) {
        Player player = event.getPlayer();
        FileConfiguration config = plugin.getConfig();

        // Save the player head in the cache.
        avatarManager.getAvatar(player.getName().toLowerCase());

        // Check if the texture pack is enabled.
        if (config.getBoolean("config.texture-pack.enable")) {
            try {
                String link = config.getString("config.texture-pack.link");
                player.setResourcePack(link);

            } catch (Exception e) {
                plugin.getLogger().warning("Ha occurred error download the texture pack.");
                plugin.getLogger().warning("Make sure the link in the config is correct, the texture pack needs to be in .zip format.");
                e.printStackTrace();
            }
        }
    }
}

