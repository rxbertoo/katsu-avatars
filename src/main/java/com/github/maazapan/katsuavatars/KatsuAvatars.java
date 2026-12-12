package com.github.maazapan.katsuavatars;

import com.github.maazapan.katsuavatars.avatar.integrations.IntegrationManager;
import com.github.maazapan.katsuavatars.avatar.manager.AvatarManager;
import com.github.maazapan.katsuavatars.avatar.manager.loader.AvatarLoader;
import com.github.maazapan.katsuavatars.commands.AvatarCommand;
import com.github.maazapan.katsuavatars.listener.PlayerListener;
import org.bukkit.plugin.java.JavaPlugin;

public final class KatsuAvatars extends JavaPlugin {

    private AvatarManager avatarManager;
    private AvatarLoader avatarLoader;
    private IntegrationManager integrationManager;

    private static KatsuAvatars instance;

    @Override
    public void onEnable() {
        this.saveDefaultConfig();

        avatarManager = new AvatarManager();
        avatarLoader = new AvatarLoader(this);
        avatarLoader.load();

        integrationManager = new IntegrationManager(this);
        integrationManager.load();

        registerListener();
        registerCommand();

        instance = this;
    }

    @Override
    public void onDisable() {
        avatarLoader.save();
    }

    private void registerListener() {
        getServer().getPluginManager().registerEvents(new PlayerListener(this), this);
    }

    private void registerCommand() {
        getCommand("avatar").setExecutor(new AvatarCommand(this));
    }

    public String getPrefix() {
        return getConfig().getString("config.messages.prefix");
    }
    public AvatarManager getAvatarManager() {
        return avatarManager;
    }

    public IntegrationManager getIntegrationManager() {
        return integrationManager;
    }

    public static KatsuAvatars getInstance() {
        return instance;
    }
}
