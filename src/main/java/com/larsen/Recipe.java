package com.larsen;
import java.util.ArrayList;

class Recipe extends MenuComponent {
    private ArrayList<RecipeLine> lines;
    private double yieldQty;
    private String yieldUnitLabel;

    public Recipe(String name, double yieldQty, String yieldUnitLabel) {
        super(name);
        this.lines = new ArrayList<>();
        this.yieldUnitLabel = yieldUnitLabel;

        if (yieldQty <= 0) { throw new IllegalArgumentException("Yield quantity must be greater than zero"); }
        else this.yieldQty = yieldQty;
    }

    public void addLine(MenuComponent menuComponent, double amount) {
        RecipeLine line = new RecipeLine(menuComponent, amount);
        lines.add(line);
    }

    public double getTotalCost() {
        double totalCost = 0;
        for (RecipeLine line : lines) {
            totalCost += line.getCost();
        }

        return totalCost;
    }

    public ArrayList<RecipeLine> getLines() { return lines; }

    @Override
    public double getCostPerUnit() { return this.getTotalCost() / this.yieldQty; }

    @Override
    public String getUnitLabel() { return yieldUnitLabel; }

    public double getYieldQuantity() { return yieldQty; }
}
