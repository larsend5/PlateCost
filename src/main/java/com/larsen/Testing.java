package com.larsen;

public class Testing {
    public static void main(String[] args) {
        Ingredient wings = new Ingredient("Wings", 10.00, 5.00, "lb");

        System.out.println("chicken wings: " + wings.getCostPerUnit() + " per lb");
    }
}
