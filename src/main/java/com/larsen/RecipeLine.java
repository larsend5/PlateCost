package com.larsen;

public class RecipeLine {
    private Ingredient ingredient;
    private double amount;

    public RecipeLine(Ingredient ingredient, double amount) {
        this.ingredient = ingredient;
        this.amount = amount;
    }

    public double getCost() { return ingredient.getCostFor(amount); }
}
