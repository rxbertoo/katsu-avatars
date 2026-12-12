package com.github.maazapan.katsuavatars.avatar.manager;

import com.github.maazapan.katsuavatars.avatar.Avatar;
import com.github.maazapan.katsuavatars.avatar.integrations.IntegrationManager;
import com.github.maazapan.katsuavatars.avatar.integrations.skin.SkinRestoreHook;
import com.google.common.cache.CacheBuilder;
import com.google.common.cache.CacheLoader;
import com.google.common.cache.LoadingCache;

import java.util.concurrent.TimeUnit;

public class AvatarManager {

    private final AvatarCreator avatarCreator;
    private final LoadingCache<String, Avatar> cache;

    public AvatarManager() {
        this.avatarCreator = new AvatarCreator();
        this.cache = CacheBuilder.newBuilder()
                .expireAfterWrite(30, TimeUnit.MINUTES)
                .build(CacheLoader.from(this::saveAvatars));
    }

    /**
     * Save the player head in the cache.
     *
     * @param name Player name.
     * @return Avatar
     */
    private Avatar saveAvatars(String name) {
        String profile = name;

        // Check if the player has the custom skin from SkinRestore.
        if (IntegrationManager.hasSkinsRestorer) {
            SkinRestoreHook hook = new SkinRestoreHook();
            profile = hook.getAvatarProfile(name);
        }

        // Fetch the head colors asynchronously and save it in the cache.
        avatarCreator.fetchHeadsColors(profile, colors -> {
            cache.put(name, new Avatar(name, colors));
        });

        return new Avatar(name, AvatarCreator.STEVE_COLORS);
    }

    /**
     * Get the player head colors from name player.
     *
     * @param name Player name.
     * @return Avatar
     */
    public Avatar getAvatar(String name) {
        try {
            return cache.get(name);

        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public LoadingCache<String, Avatar> getCache() {
        return cache;
    }
}
