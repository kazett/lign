package com.kazet.lightning;

import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;

import java.util.List;

public class KillLightningListener implements Listener {

    private final KillLightningPlugin plugin;

    public KillLightningListener(KillLightningPlugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onDeath(PlayerDeathEvent e) {
        if (!plugin.getConfig().getBoolean("enabled", true)) return;

        Player victim = e.getEntity();
        Player killer = victim.getKiller();

        // Cuma kalau dibunuh player lain (bukan jatuh, lava, mob, dll)
        if (plugin.getConfig().getBoolean("only-player-kills", true) && killer == null) return;
        if (killer != null && killer.equals(victim)) return;

        List<String> disabledWorlds = plugin.getConfig().getStringList("disabled-worlds");
        if (disabledWorlds.contains(victim.getWorld().getName())) return;

        Location loc = victim.getLocation();

        // strikeLightningEffect = petir VISUAL doang (kilatan + suara).
        // Ga ada damage, ga bakar blok, ga ngilangin drop item, ga nyalain api.
        loc.getWorld().strikeLightningEffect(loc);
    }
}
