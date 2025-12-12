package com.ark.nimonscooked.Game.Order;

import com.ark.nimonscooked.Item.Items.Ingredient;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Recipe {
    final String name;
    final List<Ingredient> ingredients;
    public Recipe(String name, List<Ingredient> ingredients){
        this.name = name;
        this.ingredients = ingredients;
    }
    @Override
    public boolean equals(Object obj) {
        if(obj == null) return false;
        if(obj instanceof Recipe recipe){
            // LOGIC
            return recipe.ingredients.equals(ingredients);
        }
        return false;
    }

    public boolean hasSameIngredients(List<Ingredient> ingredients){
        List<Ingredient> sorted1 = new ArrayList<>(this.ingredients);
        List<Ingredient> sorted2 = new ArrayList<>(ingredients);
        Collections.sort(sorted1);
        Collections.sort(sorted2);
        System.out.println("Comparing : \n"+sorted1+"\n"+sorted2);
        return sorted1.equals(sorted2);
    }

    @Override
    public String toString() {
        return "Recipe{" +
                "name='" + name + '\'' +
                ", ingredients=" + ingredients +
                '}';
    }

    public String getName() {
        return name;
    }

    public List<Ingredient> getIngredients() {
        return ingredients;
    }
}
