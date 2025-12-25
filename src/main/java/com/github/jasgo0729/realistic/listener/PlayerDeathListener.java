package com.github.jasgo0729.realistic.listener;

import com.destroystokyo.paper.SkinParts;
import com.github.jasgo0729.realistic.Realistic;
import com.github.jasgo0729.realistic.util.Corpse;
import io.papermc.paper.datacomponent.item.ResolvableProfile;
import org.bukkit.Bukkit;
import org.bukkit.Color;
import org.bukkit.GameMode;
import org.bukkit.Location;
import org.bukkit.entity.*;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.scheduler.BukkitRunnable;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class PlayerDeathListener implements Listener {

    @EventHandler
    public void onPlayerDeath(PlayerDeathEvent event) {
        List<ItemStack> drops = event.getDrops();
        ItemStack[] itemsToSave = drops.toArray(new ItemStack[0]);
        drops.clear();
        Player victim = event.getEntity();
        Location deathLoc = victim.getLocation();
        Location viewLocation = deathLoc.clone().add(0, 3.5, 0);
        viewLocation.setPitch(90f);
        Entity anchor = viewLocation.getWorld().spawnEntity(viewLocation, EntityType.MARKER);
        spawnCorpse(victim, itemsToSave);
        new BukkitRunnable() {
            @Override
            public void run() {
                victim.spigot().respawn();
                victim.setGameMode(GameMode.SPECTATOR);
                victim.setFlySpeed(0.0f);
                victim.setWalkSpeed(0.0f);

                new BukkitRunnable() {
                    int elapsedTicks = 0;
                    final int durationTicks = 200;

                    @Override
                    public void run() {
                        if (!victim.isOnline() || elapsedTicks >= durationTicks || victim.getGameMode() != GameMode.SPECTATOR) {
                            this.cancel();
                            handleRespawn(victim, anchor);
                            return;
                        }
                        if (elapsedTicks % 20 == 0) {
                            int secondsLeft = 10 - (elapsedTicks / 20);
                            if (secondsLeft > 0) {
                                victim.sendTitle("§c§l사망!", "§e" + secondsLeft + "초 후 부활합니다", 0, 20, 0);
                            }
                        }

                        victim.setSpectatorTarget(anchor);
                        elapsedTicks += 2;
                    }
                }.runTaskTimer(Realistic.getInstance(), 0L, 2L);
            }
        }.runTaskLater(Realistic.getInstance(), 1L);
    }

    private void handleRespawn(Player player, Entity anchor) {
        player.setSpectatorTarget(null);
        anchor.remove();

        player.setGameMode(GameMode.SURVIVAL);
        player.setFlySpeed(0.1f);
        player.setWalkSpeed(0.2f);
        player.teleport(player.getWorld().getSpawnLocation());
        player.sendMessage("§a부활하였습니다.");
    }

    public void spawnCorpse(Player player, ItemStack... items) {
        Entity entity = player.getWorld().spawnEntity(player.getLocation().subtract(0, 0.25, 0), EntityType.MANNEQUIN);
        Mannequin mannequin = (Mannequin) entity;
        mannequin.setProfile(ResolvableProfile.resolvableProfile(player.getPlayerProfile()));
        mannequin.setMainHand(player.getMainHand());
        mannequin.getEquipment().setArmorContents(player.getEquipment().getArmorContents());
        mannequin.setInvulnerable(true);
        mannequin.setSkinParts(SkinParts.allParts());
        mannequin.setPose(Pose.SWIMMING);
        Inventory inventory = Bukkit.createInventory(null, 54, mannequin.getUniqueId().toString());
        inventory.setContents(items);
        Corpse.addCorpse(new Corpse(mannequin.getUniqueId().toString(), mannequin, inventory));

        TextDisplay textDisplay = (TextDisplay) player.getLocation().getWorld().spawnEntity(player.getLocation().clone().add(0, 1.2, 0), EntityType.TEXT_DISPLAY);

        textDisplay.setText("§f" + player.getName() + "의 시체\n§e10:00");
        textDisplay.setBillboard(Display.Billboard.CENTER);
        textDisplay.setBackgroundColor(Color.fromARGB(0, 0, 0, 0));
        // textDisplay.setScale(new Vector(1.5, 1.5, 1.5)); // 필요시 크기 조절
        new BukkitRunnable() {
            int timeLeft = 600;

            @Override
            public void run() {
                if (!Corpse.CORPSE_MAP.containsKey(mannequin.getUniqueId().toString()) || !mannequin.isValid()) {
                    textDisplay.remove();
                    this.cancel();
                    return;
                }
                Corpse corpse = Corpse.CORPSE_MAP.get(mannequin.getUniqueId().toString());
                if (timeLeft <= 0) {
                    corpse.remove();
                    textDisplay.remove();
                    this.cancel();
                    return;
                }

                int min = timeLeft / 60;
                int sec = timeLeft % 60;
                String timeStr = String.format("%02d:%02d", min, sec);
                String color = (timeLeft < 60) ? "§c" : "§e";

                textDisplay.setText("§f" + player.getName() + "의 시체\n" + color + timeStr);

                timeLeft--;
            }
        }.runTaskTimer(Realistic.getInstance(), 0L, 20L);
    }

}
