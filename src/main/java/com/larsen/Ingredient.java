package com.larsen;

class Ingredient extends MenuComponent {
    private double purchasePrice;
    private double packageQty;
    private String unitLabel;

    public Ingredient(String name, double purchasePrice, double packageQty, String unitLabel) {
        super(name);
        this.purchasePrice = purchasePrice;
        this.packageQty = packageQty;
        this.unitLabel = unitLabel;
    }

    public String getName() { return this.name; }

    @Override
    public double getCostPerUnit() { return purchasePrice / packageQty; }

    @Override
    public String getUnitLabel() { return unitLabel; }

    public void setPurchasePrice(double purchasePrice) { this.purchasePrice = purchasePrice; }
}
