package com.larsen;

public class MenuItem {
    private Recipe recipe;
    private double sellPrice;
    private String name;

    public MenuItem(Recipe recipe, double sellPrice, String name) {
        this.recipe = recipe;
        this.sellPrice = sellPrice;
        this.name = name;
    }

    public double getPlateCost() { return recipe.getTotalCost(); }

    public double getProfit() {
        double profit = this.sellPrice - this.getPlateCost();
        return profit;
    }

    public double getFoodCostPercent() {
        if (sellPrice == 0) { return 0; }

        double foodCostPercent = (this.getPlateCost() / this.sellPrice) * 100;
        return foodCostPercent;
    }
}
