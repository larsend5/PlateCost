package com.larsen;

public class RecipeLine {
    private MenuComponent menuComponent;
    private double amount;

    public RecipeLine(MenuComponent menuComponent, double amount) {
        this.menuComponent = menuComponent;
        this.amount = amount;
    }

    public double getCost() { return menuComponent.getCostFor(amount); }

    public MenuComponent getMenuComponent() { return this.menuComponent; }

    public double getAmount() { return this.amount; }
}
