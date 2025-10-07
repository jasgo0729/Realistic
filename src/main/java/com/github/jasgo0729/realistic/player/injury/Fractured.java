package com.github.jasgo0729.realistic.player.injury;

import com.github.jasgo0729.realistic.player.Injury;

public class Fractured extends Injury {

    private FracturedPart fracturedPart;

    public Fractured(FracturedPart fracturedPart) {
        super(InjuryType.FRACTURED);
        this.fracturedPart = fracturedPart;
    }

    public FracturedPart getFracturedPart() {
        return fracturedPart;
    }

    public void setFracturedPart(FracturedPart fracturedPart) {
        this.fracturedPart = fracturedPart;
    }
}
