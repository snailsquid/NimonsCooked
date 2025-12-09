package com.ark.nimonscooked.Item.Items;

import com.ark.nimonscooked.Item.Item;

public class Ingredient extends Item {
    public Ingredient(String name){
        this.name = name;
    }
    public Ingredient(Ingredient ingredient){
        this.name = ingredient.name;
    }
}
