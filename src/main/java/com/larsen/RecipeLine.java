package com.larsen;

public class RecipeLine {
    private MenuComponent menuComponent;
    private double amount;

    public RecipeLine(MenuComponent menuComponent, double amount) {
        this.menuComponent = menuComponent;
        this.amount = amount;
    }

    public double getCost() { return menuComponent.getCostFor(amount); }
}
