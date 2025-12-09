package com.ark.nimonscooked.Item.Items.Utensil;

import com.ark.nimonscooked.Item.Items.Ingredient;
import com.ark.nimonscooked.NimonsCooked;
import com.ark.nimonscooked.Updatable;

import java.util.ArrayList;
import java.util.List;

public abstract class CookingDevice extends KitchenUtensil {
    private final boolean portable;
    public CookingDevice(boolean portable){
        super(1);
        this.portable = portable;
    }
    public Ingredient getIngredient(){
        Dish dish = getCurrentDish();
        List<Ingredient> ingredients = new ArrayList<>(dish.getContents());
        if(ingredients.isEmpty()) return null;
        return new ArrayList<Ingredient>(getCurrentDish().getContents()).getFirst();
    }
    public boolean isPortable(){return portable;};
}
