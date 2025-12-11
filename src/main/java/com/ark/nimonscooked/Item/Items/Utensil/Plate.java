package com.ark.nimonscooked.Item.Items.Utensil;

import com.ark.nimonscooked.Item.Item;
import com.ark.nimonscooked.Item.ItemEntity;

public class Plate extends KitchenUtensil {
    private boolean cleanState = false;
    public Plate(){
        super(99);
        this.name = "Plate";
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
