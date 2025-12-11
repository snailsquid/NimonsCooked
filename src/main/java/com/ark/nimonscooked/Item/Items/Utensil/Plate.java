package com.ark.nimonscooked.Item.Items.Utensil;

import com.ark.nimonscooked.Item.Item;
import com.ark.nimonscooked.Item.ItemEntity;
import com.ark.nimonscooked.Item.Items.Ingredient;

public class Plate extends KitchenUtensil {
    private boolean cleanState = true;
    public Plate(){
        super(99);
        this.name = "Plate";
    }

    @Override
    protected boolean addItem(Ingredient ingredient) {
        if(!cleanState) return false;
        return super.addItem(ingredient);
    }

    public boolean isClean(){
        return cleanState;
    }
    public void setCleanState(boolean value){
        cleanState = value;
    }

    @Override
    public String toString() {
        return "Plate{" +
                "cleanState=" + cleanState +
                ", dish=" + getCurrentDish() +
                '}';
    }
}
