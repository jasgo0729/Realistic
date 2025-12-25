package com.github.jasgo0729.realistic.util;

import org.bukkit.entity.Mannequin;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;

import java.util.HashMap;

public class Corpse {

    public static final HashMap<String, Corpse> CORPSE_MAP = new HashMap<>();

    private final String uuid;
    private final Mannequin player;
    private final Inventory inventory;

    public Corpse(String uuid, Mannequin player, Inventory inventory) {
        this.uuid = uuid;
        this.player = player;
        this.inventory = inventory;
    }

    public String getUuid() {
        return uuid;
    }

    public Mannequin getPlayer() {
        return player;
    }

    public Inventory getInventory() {
        return inventory;
    }

    public void setInventory(ItemStack... items) {
        getInventory().setContents(items);
    }

    public static void addCorpse(Corpse corpse) {
        CORPSE_MAP.put(corpse.getUuid(), corpse);
    }

    public void remove() {
        getPlayer().remove();
        CORPSE_MAP.remove(getUuid());
    }
}
