package com.larsen;

public class Testing {
    public static Kitchen createKitchen() {
        Kitchen kitchen = new Kitchen();

        Ingredient wings = new Ingredient("Chicken Wings", 38.50, 10, "lb");
        Ingredient groundBeef = new Ingredient("Ground Beef", 45.00, 10, "lb");
        Ingredient bun = new Ingredient("Burger Bun", 4.00, 8, "each");
        Ingredient fries = new Ingredient("Fries", 28.00, 30, "lb");
        Ingredient mayo = new Ingredient("Mayo", 15.00, 128, "fl oz");
        Ingredient ketchup = new Ingredient("Ketchup", 8.00, 128, "fl oz");


        kitchen.addIngredient(wings);
        kitchen.addIngredient(groundBeef);
        kitchen.addIngredient(bun);
        kitchen.addIngredient(fries);
        kitchen.addIngredient(mayo);
        kitchen.addIngredient(ketchup);

        Recipe houseSauce = new Recipe("House sauce", 32, "fl oz");
        houseSauce.addLine(mayo, 24);
        houseSauce.addLine(ketchup, 8);

        Recipe burger = new Recipe("Burger", 1, "plate");
        burger.addLine(bun, 1);
        burger.addLine(groundBeef, 0.5);
        burger.addLine(houseSauce, 1);
        burger.addLine(fries, 0.5);

        kitchen.addRecipe(houseSauce);
        kitchen.addRecipe(burger);

        kitchen.addMenuItem(new MenuItem(burger, 12.99, "burger"));

        return kitchen;
    }
}
