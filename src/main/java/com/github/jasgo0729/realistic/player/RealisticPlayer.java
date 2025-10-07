package com.github.jasgo0729.realistic.player;

import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class RealisticPlayer {

    private final Player player;
    private double temperature;
    private double thirst;
    private double fatigue;
    private List<Injury> injuries;

    public RealisticPlayer(Player player) {
        this.player = player;
        this.temperature = 5.0;
        this.thirst = 10.0;
        this.fatigue = 10.0;
        this.injuries = new ArrayList<>();
    }

    public RealisticPlayer(Player player, double temperature, double thirst, double fatigue, Injury... injuries) {
        this.player = player;
        this.temperature = temperature;
        this.thirst = thirst;
        this.fatigue = fatigue;
        this.injuries = Arrays.stream(injuries).toList();
    }

    public Player getPlayer() {
        return player;
    }

    public double getTemperature() {
        return temperature;
    }

    public void setTemperature(double temperature) {
        this.temperature = temperature;
    }

    public void addTemperature(double temperature) {
        this.temperature += temperature;
    }

    public double getThirst() {
        return thirst;
    }

    public void setThirst(double thirst) {
        this.thirst = thirst;
    }

    public void addThirst(double thirst) {
        this.thirst += thirst;
    }

    public double getFatigue() {
        return fatigue;
    }

    public void setFatigue(double fatigue) {
        this.fatigue = fatigue;
    }

    public void addFatigue(double fatigue) {
        this.fatigue += fatigue;
    }

    public List<Injury> getInjuries() {
        return injuries;
    }

    public void setInjuries(List<Injury> injuries) {
        this.injuries = injuries;
    }

    public void addInjury(Injury injury) {
        this.injuries.add(injury);
    }
}
