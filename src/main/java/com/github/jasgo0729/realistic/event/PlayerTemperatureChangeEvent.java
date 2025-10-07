package com.github.jasgo0729.realistic.event;

import com.github.jasgo0729.realistic.player.RealisticPlayer;
import org.bukkit.event.HandlerList;
import org.bukkit.event.player.PlayerEvent;
import org.jetbrains.annotations.NotNull;

public class PlayerTemperatureChangeEvent extends PlayerEvent {

    public final static HandlerList handlerList = new HandlerList();
    private final RealisticPlayer realisticPlayer;
    private double amount;

    public PlayerTemperatureChangeEvent(RealisticPlayer rp, double amount) {
        super(rp.getPlayer());
        this.realisticPlayer = rp;
        this.amount = amount;
    }

    public RealisticPlayer getRealisticPlayer() {
        return realisticPlayer;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public @NotNull HandlerList getHandlers() {
        return handlerList;
    }

    public static HandlerList getHandlerList() {
        return handlerList;
    }
}
