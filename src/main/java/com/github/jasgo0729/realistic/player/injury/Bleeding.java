package com.github.jasgo0729.realistic.player.injury;

import com.github.jasgo0729.realistic.player.Injury;

public class Bleeding extends Injury {

    private double bleedingDegree;

    public Bleeding(double bleedingDegree) {
        super(InjuryType.BLEEDING);
        this.bleedingDegree = bleedingDegree;
    }

    public double getBleedingDegree() {
        return bleedingDegree;
    }

    public void setBleedingDegree(double bleedingDegree) {
        this.bleedingDegree = bleedingDegree;
    }
}
