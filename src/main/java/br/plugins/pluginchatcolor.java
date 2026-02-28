package br.plugins;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.AsyncPlayerChatEvent;
import org.bukkit.plugin.java.JavaPlugin;

public final class pluginchatcolor extends JavaPlugin implements Listener {

    @Override
    public void onEnable() {
        Bukkit.getPluginManager().registerEvents(this, this);
        getLogger().info("pluginChatColor ativado!");
    }

    @Override
    public void onDisable() {
        getLogger().info("pluginChatColor desativado!");
    }

    @EventHandler
    public void playerchat(AsyncPlayerChatEvent event) {
        if (event.getPlayer().hasPermission("chat.color")) {
            String pmsg = event.getMessage();
            String pmsgColor = ChatColor.translateAlternateColorCodes('&', pmsg);
            event.setMessage(pmsgColor);
        }
    }
}
