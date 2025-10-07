package com.github.jasgo0729.realistic.player.injury;

public enum InjuryType {

    BLEEDING("BLEEDING"), FRACTURED("FRACTURED");

    private final String injuryType;

    InjuryType(String injuryType) {
        this.injuryType = injuryType;
    }

    public String getInjuryType() {
        return injuryType;
    }

    public static InjuryType fromString(String name) {
        for (InjuryType type : InjuryType.values()) {
            if (type.injuryType.equals(name)) {
                return type;
            }
        }
        return null;
    }

}
