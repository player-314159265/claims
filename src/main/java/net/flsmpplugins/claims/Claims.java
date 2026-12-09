package net.flsmpplugins.claims;

import org.bukkit.plugin.java.JavaPlugin;

public final class Claims extends JavaPlugin {

    @Override
    public void onEnable() {
        getServer().getPluginManager().registerEvents(new JoinListener(), this);
        getLogger().info("Claims plugin enabled.");
    }

    @Override
    public void onDisable() {
        getLogger().info("Claims plugin disabled.");
    }
}
