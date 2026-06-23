package me.autounban;

import org.bukkit.Bukkit;
import org.bukkit.BanList;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerLoginEvent;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.List;

public class AutoUnban extends JavaPlugin implements Listener {

    @Override
    public void onEnable() {
        saveDefaultConfig();
        Bukkit.getPluginManager().registerEvents(this, this);
        getLogger().info("[AutoUnban] Plugin enabled. Watching for banned players...");
    }

    @EventHandler(priority = EventPriority.HIGHEST)
    public void onLogin(PlayerLoginEvent event) {
        if (event.getResult() != PlayerLoginEvent.Result.KICK_BANNED) return;

        String name = event.getPlayer().getName();
        List<String> targets = getConfig().getStringList("auto-unban-names");

        // If list is empty = unban anyone. If list has names = only those names.
        if (targets.isEmpty() || targets.contains(name)) {
            Bukkit.getBanList(BanList.Type.NAME).pardon(name);
            event.allow();
            getLogger().info("[AutoUnban] Auto-unbanned and allowed: " + name);
        }
    }
}
