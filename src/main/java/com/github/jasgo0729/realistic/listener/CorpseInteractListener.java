package com.github.jasgo0729.realistic.listener;

import com.github.jasgo0729.realistic.util.Corpse;
import org.bukkit.Material;
import org.bukkit.entity.Mannequin;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.event.player.PlayerInteractAtEntityEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;

public class CorpseInteractListener implements Listener {

    @EventHandler
    public void onClickCorpse(PlayerInteractAtEntityEvent event) {
        if (!(event.getRightClicked() instanceof Mannequin)) return;
        String uuid = event.getRightClicked().getUniqueId().toString();
        Corpse corpse = Corpse.CORPSE_MAP.get(uuid);
        event.getPlayer().openInventory(corpse.getInventory());
    }

    @EventHandler
    public void onCloseCorpseInventory(InventoryCloseEvent event) {
        if (!Corpse.CORPSE_MAP.containsKey(event.getView().getTitle())) return;
        Corpse corpse = Corpse.CORPSE_MAP.get(event.getView().getTitle());
        if (corpse == null) return;
        corpse.setInventory(event.getInventory().getContents());
        if (isInventoryEmpty(corpse.getInventory())) corpse.remove();
    }

    private boolean isInventoryEmpty(Inventory inv) {
        for (ItemStack item : inv.getContents()) {
            if (item != null && item.getType() != Material.AIR) return false;
        }
        return true;
    }
}
