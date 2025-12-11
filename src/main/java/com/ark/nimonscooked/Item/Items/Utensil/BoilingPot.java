package com.ark.nimonscooked.Item.Items.Utensil;

import com.ark.nimonscooked.Item.Item;
import com.ark.nimonscooked.Item.Items.Ingredient;

import java.util.Objects;

public class BoilingPot extends CookingDevice {
    public BoilingPot() {
        super(true);
        name = "Boiling Pot";
    }

    @Override
    public boolean canInputItem(Item item) {
        if(!(item instanceof Ingredient)) return false;
        return Objects.equals(item.getName(), "rice") || Objects.equals(item.getName(), "pasta");
    }
}
