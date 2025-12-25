package com.github.jasgo0729.realistic;

import com.github.jasgo0729.realistic.listener.CorpseInteractListener;
import com.github.jasgo0729.realistic.listener.PlayerDeathListener;
import com.github.jasgo0729.realistic.util.Corpse;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;

public final class Realistic extends JavaPlugin {

    @Override
    public void onEnable() {
        // Plugin startup logic
        System.out.println("Realistic is enabled");
        this.getServer().getPluginManager().registerEvents(new PlayerDeathListener(), this);
        this.getServer().getPluginManager().registerEvents(new CorpseInteractListener(), this);
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
        System.out.println("Realistic is disabled");
        Corpse.CORPSE_MAP.forEach((uuid, corpse) -> {
            corpse.remove();
        });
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
