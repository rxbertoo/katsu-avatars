package com.github.maazapan.katsuavatars.avatar.integrations.skin;

import net.skinsrestorer.api.SkinsRestorer;
import net.skinsrestorer.api.SkinsRestorerProvider;
import net.skinsrestorer.api.property.SkinProperty;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.json.JSONObject;

import java.util.Base64;
import java.util.Optional;
import java.util.UUID;

public class SkinRestoreHook {

    private final SkinsRestorer skinsRestorer = SkinsRestorerProvider.get();

    /**
     * Get player profile name from SkinRestore.
     * if the player is using custom skin, return the profile name.
     *
     * @param name Player name.
     * @return The profile name of the skin owner, or null if not found.
     */
    public String getAvatarProfile(String name) {
        try {
            OfflinePlayer offlinePlayer = Bukkit.getOfflinePlayer(name);
            UUID uuid = offlinePlayer.getUniqueId();

            // Check if the player has a SkinRestore skin.
            Optional<SkinProperty> optional = skinsRestorer.getPlayerStorage().getSkinOfPlayer(uuid);

            if (optional.isPresent()) {
                SkinProperty skinProperty = optional.get();
                String json = new String(Base64.getDecoder().decode(skinProperty.getValue().getBytes()));
                JSONObject jsonObject = new JSONObject(json);

                return jsonObject.getString("profileName");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return name;
    }
}

