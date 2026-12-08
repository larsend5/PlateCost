package com.larsen;

abstract class MenuComponent {
    private String name;

    public MenuComponent(String name) {
        this.name = name;
    }

    public String getName() { return name; }

    public double getCostFor(double amount) { return amount * this.getCostPerUnit(); }

    abstract double getCostPerUnit();

    abstract String getUnitLabel();

    public String toString() { return name; }
}
