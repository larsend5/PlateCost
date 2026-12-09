package com.larsen;

class Ingredient extends MenuComponent {
    private double purchasePrice;
    private double packageQty;
    private String unitLabel;

    public Ingredient(String name, double purchasePrice, double packageQty, String unitLabel) {
        super(name);

        if (purchasePrice < 0) { throw new IllegalArgumentException("Purchase price must be zero or greater"); }
        else this.purchasePrice = purchasePrice;

        if (packageQty <= 0) { throw new IllegalArgumentException("Package quantity must be greater than zero"); }
        else this.packageQty = packageQty;

        if (unitLabel.trim().isBlank()) { throw new IllegalArgumentException("Unit label can not be blank"); }
        else this.unitLabel = unitLabel;
    }

    @Override
    public double getCostPerUnit() { return purchasePrice / packageQty; }

    @Override
    public String getUnitLabel() { return unitLabel; }

    public void setPurchasePrice(double purchasePrice) {
        if (purchasePrice < 0) { throw new IllegalArgumentException("Purchase price must be greater than zero"); }
        else this.purchasePrice = purchasePrice;
    }

    public double getPurchasePrice() { return this.purchasePrice; }

    public double getPackageQty() { return this.packageQty; }
}
