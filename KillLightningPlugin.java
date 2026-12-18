package com.kazet.lightning;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.PluginCommand;
import org.bukkit.command.TabCompleter;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.ArrayList;
import java.util.List;

public class KillLightningPlugin extends JavaPlugin implements TabCompleter {

    @Override
    public void onEnable() {
        saveDefaultConfig();
        Bukkit.getPluginManager().registerEvents(new KillLightningListener(this), this);

        PluginCommand cmd = getCommand("zlightning");
        if (cmd != null) {
            cmd.setExecutor(this);
            cmd.setTabCompleter(this);
        }
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!sender.hasPermission("zlightning.admin")) {
            sender.sendMessage(colorize(getConfig().getString("messages.no-permission", "&cKamu gak punya izin.")));
            return true;
        }
        if (args.length >= 1 && args[0].equalsIgnoreCase("reload")) {
            reloadConfig();
            sender.sendMessage(colorize(getConfig().getString("messages.reloaded", "&aConfig di-reload.")));
            return true;
        }
        sender.sendMessage(colorize("&7Pakai: /zlightning reload"));
        return true;
    }

    @Override
    public List<String> onTabComplete(CommandSender sender, Command command, String alias, String[] args) {
        List<String> out = new ArrayList<>();
        if (args.length == 1 && sender.hasPermission("zlightning.admin") && "reload".startsWith(args[0].toLowerCase())) {
            out.add("reload");
        }
        return out;
    }

    private Component colorize(String text) {
        return LegacyComponentSerializer.legacyAmpersand().deserialize(text == null ? "" : text);
    }
}
