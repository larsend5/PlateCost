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

    public double getSuggestedPrice(double targetPercent) {
        if (targetPercent <= 0 || targetPercent >= 100) { throw new IllegalArgumentException("Targeted percentage must be between 1 and 99"); }

        double suggestedPrice = this.getPlateCost() / (targetPercent / 100);
        return suggestedPrice;
    }

    public boolean isOverTarget(double targetPercent) { return this.getFoodCostPercent() > targetPercent; }

    public String getName() { return this.name; }

    public double getSellPrice() { return this.sellPrice; }

    public Recipe getRecipe() { return this.recipe; }

    public void setSellPrice(double sellPrice) { this.sellPrice = sellPrice; }
}
