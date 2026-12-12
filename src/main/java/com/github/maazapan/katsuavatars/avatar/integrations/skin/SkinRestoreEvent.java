package com.github.maazapan.katsuavatars.avatar.integrations.skin;

import com.github.maazapan.katsuavatars.KatsuAvatars;
import com.github.maazapan.katsuavatars.avatar.manager.AvatarManager;
import net.skinsrestorer.api.event.SkinApplyEvent;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

public class SkinRestoreEvent {

    private final AvatarManager avatarManager;
    private final KatsuAvatars plugin;

    public SkinRestoreEvent(KatsuAvatars plugin) {
        this.avatarManager = plugin.getAvatarManager();
        this.plugin = plugin;
    }

    /**
     * When the player applies a skin, save the player head in the cache.
     *
     * @param event SkinApplyEvent.
     */
    public void onSkinApplyEvent(SkinApplyEvent event) {
        Player player = event.getPlayer(Player.class);

        // Replace the player head colors in the cache.
        Bukkit.getScheduler().scheduleSyncDelayedTask(plugin, () -> {
            avatarManager.getCache().refresh(player.getName().toLowerCase());
        }, 5L);
    }
}
