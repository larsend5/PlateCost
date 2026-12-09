package com.larsen;

abstract class MenuComponent {
    private String name;

    public MenuComponent(String name) {
        if (name == null || name.isBlank()) { throw new IllegalArgumentException("Name cant be empty"); }
        this.name = name.trim();
    }

    public String getName() { return name; }

    public double getCostFor(double amount) { return amount * this.getCostPerUnit(); }

    abstract double getCostPerUnit();

    abstract String getUnitLabel();

    public String toString() { return name; }
}
