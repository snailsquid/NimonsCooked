package com.ark.nimonscooked.Item.Items.Utensil;

import com.ark.nimonscooked.Item.Item;
import com.ark.nimonscooked.Item.Items.Ingredient;

import java.util.Objects;

public class Oven extends CookingDevice{
    public Oven() {
        super(false);
        name = "Oven";
    }

    @Override
    public boolean canInputItem(Item item) {
        if(!(item instanceof Plate plate)) return false;
        Dish dish = plate.getCurrentDish();
        return isPizza(dish);
    }

    private boolean isPizza(Dish dish){
        return true;
    }
}
