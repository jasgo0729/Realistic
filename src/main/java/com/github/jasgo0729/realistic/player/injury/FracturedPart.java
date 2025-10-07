package com.github.jasgo0729.realistic.player.injury;

public enum FracturedPart {

    BODY("BODY"), ARM("ARM"), LEG("LEG"), NONE("NONE");

    private final String fracturedPart;
    FracturedPart(String fracturedPart) {
        this.fracturedPart = fracturedPart;
    }

    public String getFracturedPart() {
        return fracturedPart;
    }

    public static FracturedPart fromString(String name) {
        for (FracturedPart fracturedPart : values()) {
            if (fracturedPart.fracturedPart.equals(name)) {
                return fracturedPart;
            }
        }
        return null;
    }

}
