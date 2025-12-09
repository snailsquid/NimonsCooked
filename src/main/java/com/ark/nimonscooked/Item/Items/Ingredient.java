package com.ark.nimonscooked.Item.Items;

import com.ark.nimonscooked.Item.Item;

import java.util.Objects;

public class Ingredient extends Item {
    IngredientState state;
    public Ingredient(String name){
        this.name = name;
        state = IngredientState.RAW;
    }
    public Ingredient(Ingredient ingredient){
        this.name = ingredient.name;
        this.state = ingredient.state;
    }
    public Ingredient(String name, IngredientState state){
        this.name = name;
        this.state = state;
    }

    public void changeState(IngredientState state){
        this.state = state;
    }

    @Override
    public boolean equals(Object obj) {
        if(obj instanceof Ingredient ingredient){
            return Objects.equals(ingredient.getName(), this.getName());
        }
        return false;
    }

    @Override
    public int hashCode() {
        return name.hashCode();
    }
}
