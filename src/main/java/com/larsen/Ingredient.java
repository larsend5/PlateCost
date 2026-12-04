package com.larsen;

public class Ingredient {
    private String name;
    private double purchasePrice;
    private double packageQty;
    private String unitLabel;

    public Ingredient(String name, double purchasePrice, double packageQty, String unitLabel) {
        this.name = name;
        this.purchasePrice = purchasePrice;
        this.packageQty = packageQty;
        this.unitLabel = unitLabel;
    }

    public double getCostPerUnit() { return purchasePrice / packageQty; }

    public double getCostFor(double amount) { return amount * this.getCostPerUnit(); }

}








// package com.larsen;
//
// class Ingredient extends MenuComponent {
//     private double purchasePrice;
//     private double packageQty;
//     private Unit packageUnit;
//     private double stockOnHand;
//     private double reorderLevel;
//
//     public Ingredient(String name, String category, double purchasePrice, double packageQty, Unit packageUnit, double stockOnHand, double reorderLevel) {
//         super(name, category);
//         this.purchasePrice = purchasePrice;
//         this.packageQty = packageQty;
//         this.packageUnit = packageUnit;
//         this.stockOnHand = stockOnHand;
//         this.reorderLevel = reorderLevel;
//     }
//
//
//     public double getPurchasePrice() { return purchasePrice; }
//
//     public void setPurchasePrice(double purchasePrice) { this.purchasePrice = purchasePrice; }
//
//     public double getPackageQty() { return packageQty; }
//
//     public void setPackageQty(double packageQty) { this.packageQty = packageQty; }
//
//     public Unit getPackageUnit() { return packageUnit; }
//
//     public void setPackageUnit(Unit packageUnit) { this.packageUnit = packageUnit; }
//
//     public double getStockOnHand() { return stockOnHand; }
//
//     public void setStockOnHand(double stockOnHand) { this.stockOnHand = stockOnHand; }
//
//     public double getReorderLevel() { return reorderLevel; }
//
//     public void setReorderLevel(double reorderLevel) { this.reorderLevel = reorderLevel; }
//
//     @Override
//     public void costPer(Unit unit) {
//         double costPerPackageUnit = this.getPurchasePrice() / this.getPackageQty();
//     }
//
//     @Override
//     public Unit getDefaultUnit() { return packageUnit; }
//
//     public boolean isLowStock() { return stockOnHand <= reorderLevel; }
// }
