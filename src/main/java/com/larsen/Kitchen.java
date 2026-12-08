package com.larsen;
import java.util.ArrayList;

public class Kitchen {
    private ArrayList<Ingredient> ingredients;
    private ArrayList<Recipe> recipes;
    private ArrayList<MenuItem> menuItems;

    public Kitchen() {
        this.ingredients = new ArrayList<>();
        this.recipes = new ArrayList<>();
        this.menuItems = new ArrayList<>();
    }

    public void addIngredient(Ingredient ingredient) {
        ingredients.add(ingredient);
    }

    public void addRecipe(Recipe recipe) {
        recipes.add(recipe);
    }

    public void addMenuItem(MenuItem menuItem) {
        menuItems.add(menuItem);
    }

    public ArrayList<Ingredient> getIngredients() { return this.ingredients; }

    public ArrayList<Recipe> getRecipes() { return this.recipes; }

    public ArrayList<MenuItem> getMenuItems() { return this.menuItems; }
}
