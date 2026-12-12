package com.github.maazapan.katsuavatars.avatar.integrations.papi;

import com.github.maazapan.katsuavatars.KatsuAvatars;
import com.github.maazapan.katsuavatars.avatar.Avatar;
import com.github.maazapan.katsuavatars.avatar.manager.AvatarCreator;
import com.github.maazapan.katsuavatars.avatar.manager.AvatarManager;
import com.github.maazapan.katsuavatars.avatar.size.AvatarSize;
import me.clip.placeholderapi.PlaceholderAPI;
import me.clip.placeholderapi.expansion.PlaceholderExpansion;
import net.md_5.bungee.api.chat.TextComponent;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class AvatarExpansion extends PlaceholderExpansion {

    private final KatsuAvatars plugin;
    private final AvatarManager avatarManager;

    private final AvatarCreator avatarCreator;

    private final String SIZE_ERROR;
    private String STEVE;

    public AvatarExpansion(KatsuAvatars plugin) {
        this.avatarManager = plugin.getAvatarManager();
        this.avatarCreator = new AvatarCreator();
        this.SIZE_ERROR =  "§cSize error";;

        this.plugin = plugin;
    }

    @Override
    public @NotNull String getIdentifier() {
        return "katsu";
    }

    @Override
    public @NotNull String getAuthor() {
        return "KatsuStudio";
    }

    @Override
    public @NotNull String getVersion() {
        return plugin.getDescription().getVersion();
    }

    @Override
    public boolean persist() {
        return true;
    }


    @Override
    public @Nullable String onPlaceholderRequest(Player player, @NotNull String params) {
        String type = params.split("_")[0];

        switch (type) {

            // Get the head color from player name.
            // %katsu_avatar_{player}_SIZE%
            case "player": {
                String name = params.toLowerCase().substring(params.indexOf("{") + 1, params.indexOf("}"));

                if (name.contains("_")) {
                    String identifier = name.split("_")[0];

                    if (PlaceholderAPI.isRegistered(identifier)) {
                        name = PlaceholderAPI.setPlaceholders(player, "%" + name + "%");
                    }
                }

                Avatar avatar = avatarManager.getAvatar(name);
                avatar.setStored(true);

                AvatarSize size = AvatarSize.getSizeFromPlaceholder(params);

                if (size == null) return SIZE_ERROR;
                return TextComponent.toLegacyText(avatarCreator.getHead(avatar.getColors(), size));
            }

            // Get the player head colors.
            // %katsu_avatar_SIZE%
            case "avatar": {
                Avatar avatar = avatarManager.getAvatar(player.getName().toLowerCase());
                AvatarSize size = AvatarSize.getSizeFromPlaceholder(params);

                if (size == null) return SIZE_ERROR;

                return TextComponent.toLegacyText(avatarCreator.getHead(avatar.getColors(), size));
            }
        }
        return null;
    }
}
