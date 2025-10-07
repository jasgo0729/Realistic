package com.github.jasgo0729.realistic.player;

import com.github.jasgo0729.realistic.player.injury.InjuryType;

public class Injury {

    private final InjuryType injuryType;

    public Injury(InjuryType injuryType) {
        this.injuryType = injuryType;
    }

    public InjuryType getInjuryType() {
        return injuryType;
    }

}
