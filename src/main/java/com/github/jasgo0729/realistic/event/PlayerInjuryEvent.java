package com.github.jasgo0729.realistic.event;

import com.github.jasgo0729.realistic.player.injury.FracturedPart;
import com.github.jasgo0729.realistic.player.Injury;
import com.github.jasgo0729.realistic.player.injury.InjuryType;
import org.bukkit.entity.Player;
import org.bukkit.event.HandlerList;
import org.bukkit.event.player.PlayerEvent;
import org.jetbrains.annotations.NotNull;

public class PlayerInjuryEvent extends PlayerEvent {

    private static final HandlerList handlers = new HandlerList();
    private final Injury injury;

    public PlayerInjuryEvent(Player player, Injury injury) {
        super(player);
        this.injury = injury;
    }

    public Injury getInjury() {
        return injury;
    }

    public @NotNull HandlerList getHandlers() {
        return handlers;
    }

    public static HandlerList getHandlerList() {
        return handlers;
    }

}
