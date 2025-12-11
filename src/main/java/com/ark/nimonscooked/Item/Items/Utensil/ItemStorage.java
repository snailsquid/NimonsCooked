package com.ark.nimonscooked.Item.Items.Utensil;

import com.ark.nimonscooked.Item.Item;
import com.ark.nimonscooked.Item.Items.Ingredient;

public abstract class ItemStorage extends Item {
    public ItemStorage(int capacity){
        currentDish = new Dish(capacity);
    }
    private Dish currentDish;
    public boolean addItem(Item item){
        if(item instanceof Ingredient ingredient){
            return addItem(ingredient);
        }
        return false;
    }
    protected boolean addItem(Ingredient ingredient){
        return currentDish.add(ingredient);
    }

    public Dish getCurrentDish() {
        return currentDish;
    }
}
