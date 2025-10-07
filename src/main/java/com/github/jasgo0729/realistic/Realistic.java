package com.github.jasgo0729.realistic;

import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;

public final class Realistic extends JavaPlugin {

    @Override
    public void onEnable() {
        // Plugin startup logic
        System.out.println("Realistic is enabled");
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
        System.out.println("Realistic is disabled");
    }

    public static Realistic getInstance() {
        return Realistic.getPlugin(Realistic.class);
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player)) return true;
        if (label.equalsIgnoreCase("realistic")) {
            sender.sendMessage("More realistic minecraft");
        }
        return false;
    }
}
