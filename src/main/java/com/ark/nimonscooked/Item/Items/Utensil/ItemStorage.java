package com.ark.nimonscooked.Item.Items.Utensil;

import com.ark.nimonscooked.Item.Item;
import com.ark.nimonscooked.Item.Items.Ingredient;

public abstract class ItemStorage extends Item {
    public ItemStorage(int capacity){
        currentDish = new Dish(capacity);
    }
    private Dish currentDish;
    public void addItem(Item item){
        if(item instanceof Ingredient ingredient){
            addItem(ingredient);
        }
    }
    public void addItem(Ingredient ingredient){
        currentDish.add(ingredient);
    }

    public Dish getCurrentDish() {
        return currentDish;
    }
}
