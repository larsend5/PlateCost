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
        if (findIngredient(ingredient.getName()) != null) { throw new IllegalArgumentException(ingredient.getName() + " already exists"); }
        ingredients.add(ingredient);
    }

    public void addRecipe(Recipe recipe) {
        if (findRecipe(recipe.getName()) != null) { throw new IllegalArgumentException(recipe.getName() + " already exists"); }
        recipes.add(recipe);
    }

    public void addMenuItem(MenuItem menuItem) {
        menuItems.add(menuItem);
    }

    public ArrayList<Ingredient> getIngredients() { return this.ingredients; }

    public ArrayList<Recipe> getRecipes() { return this.recipes; }

    public ArrayList<MenuItem> getMenuItems() { return this.menuItems; }

    public Ingredient findIngredient(String name) {
        if (name == null) { return null; }

        String cleanedName = name.trim();
        for (Ingredient ingredient : ingredients) {
            if (ingredient.getName().trim().equalsIgnoreCase(cleanedName)) { return ingredient; }
        }
        return null;
    }

    public Recipe findRecipe(String name) {
        if (name == null) { return null; }

        String cleanedName = name.trim();
        for (Recipe recipe : recipes) {
            if (recipe.getName().trim().equalsIgnoreCase(cleanedName)) { return recipe; }
        }
        return null;
    }

    public MenuItem findMenuItem(String name) {
        if (name == null) { return null; }

        String cleanedName = name.trim();
        for (MenuItem menuItem : menuItems) {
            if (menuItem.getName().trim().equalsIgnoreCase(cleanedName)) { return menuItem; }
        }
        return null;
    }

    public Recipe findRecipeUsing(MenuComponent menuComponent) {
        for (Recipe recipe : recipes) {
            for (RecipeLine line : recipe.getLines()) {
                if (line.getMenuComponent() == menuComponent) { return recipe; }
            }
        }
        return null;
    }

    public void removeIngredient(Ingredient ingredient) {
        if (this.findRecipeUsing(ingredient) != null) { throw new IllegalArgumentException("Cant delete " + ingredient.getName() + " becasue its being used in " + this.findRecipeUsing(ingredient).getName()); }
        else ingredients.remove(ingredient);
    }

}
