package com.github.maazapan.katsuavatars.commands;

import com.github.maazapan.katsuavatars.KatsuAvatars;
import com.github.maazapan.katsuavatars.avatar.Avatar;
import com.github.maazapan.katsuavatars.avatar.manager.AvatarCreator;
import com.github.maazapan.katsuavatars.avatar.manager.AvatarManager;
import com.github.maazapan.katsuavatars.avatar.size.AvatarSize;
import com.github.maazapan.katsuavatars.utils.KatsuUtils;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class AvatarCommand implements CommandExecutor, TabCompleter {

    private final KatsuAvatars plugin;

    public AvatarCommand(KatsuAvatars plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command cmd, @NotNull String s, @NotNull String[] args) {
        AvatarManager avatarManager = plugin.getAvatarManager();
        FileConfiguration config = plugin.getConfig();

        if (!(args.length > 0)) {
            sender.sendMessage(KatsuUtils.hex(plugin.getPrefix() + config.getString("config.messages.no-args")));
            return true;
        }

        switch (args[0].toLowerCase()) {

            case "test":{
                for (String string : avatarManager.getCache().asMap().keySet()) {
                    System.out.println("KEY: " + string);
                }
            }
            break;

            /*
             + Get the avatar of a player.
             - /ka <size> <player>
             */
            case "avatar": {
                if (!sender.hasPermission("katsuavatars.command.avatar")) {
                    sender.sendMessage(KatsuUtils.hex(plugin.getPrefix() + config.getString("config.messages.no-permission")));
                    return false;
                }

                if (!(sender instanceof Player)) {
                    plugin.getLogger().warning("This command can only be executed by a player.");
                    return false;
                }

                Player player = (Player) sender;

                if (!(args.length > 2)) {
                    player.sendMessage(KatsuUtils.hex(plugin.getPrefix() + config.getString("config.messages.no-args-avatar")));
                    return false;
                }

                if (!AvatarSize.exists(args[1].toUpperCase())) {
                    player.sendMessage(KatsuUtils.hex(plugin.getPrefix() + config.getString("config.messages.avatar-size")));
                    return false;
                }

                AvatarSize size = AvatarSize.valueOf(args[1].toUpperCase());
                Avatar avatar = avatarManager.getAvatar(args[2]);

                AvatarCreator avatarCreator = new AvatarCreator();

                if (avatar == null) {
                    player.sendMessage(KatsuUtils.hex(plugin.getPrefix() + config.getString("config.messages.no-avatar-found")));
                    return false;
                }

                player.spigot().sendMessage(avatarCreator.getHead(avatar.getColors(), size));
            }
            break;

            /*
             + Reload the plugin configuration.
             - /ka reload
             */
            case "reload": {
                if (!sender.hasPermission("katsuavatars.command.reload")) {
                    sender.sendMessage(KatsuUtils.hex(plugin.getPrefix() + config.getString("config.messages.no-permission")));
                    return true;
                }

                plugin.reloadConfig();
                plugin.saveDefaultConfig();

                sender.sendMessage(KatsuUtils.hex(plugin.getPrefix() + config.getString("config.messages.reload")));
            }
            break;


            default: {
                sender.sendMessage(KatsuUtils.hex(plugin.getPrefix() + config.getString("config.messages.no-args")));
                break;
            }
        }
        return false;
    }

    @Nullable
    @Override
    public List<String> onTabComplete(@NotNull CommandSender sender, @NotNull Command cmd, @NotNull String s, @NotNull String[] args) {
        List<String> completions = Arrays.asList("reload", "download", "avatar");
        List<String> avatarSizes = Arrays.stream(AvatarSize.values())
                .map(AvatarSize::name)
                .collect(Collectors.toList());

        if (!sender.isOp()) return null;
        if (args.length > 0) {
            if (args.length == 2 && args[0].equalsIgnoreCase("avatar")) {
                return avatarSizes;
            }
            if (args.length == 1) return completions;
        }
        return null;
    }
}
