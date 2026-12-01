package com.larsen;

public class Unit {
    public enum Type { WEIGHT, VOLUME, COUNT }

    private final String abbreviation;
    private final Type type;
    private final double factor;

    public Unit(String abbreviation, Type type, double factor) {
        this.abbreviation = abbreviation;
        this.type = type;
        this.factor = factor;
    }

    public Type getType() { return type; }

    public String getAbbreviation() { return abbreviation; }

    public boolean isCompatible(Unit other) { return other != null && this.type == other.type; }
}
