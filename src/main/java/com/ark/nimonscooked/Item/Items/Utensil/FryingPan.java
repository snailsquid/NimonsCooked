package com.ark.nimonscooked.Item.Items.Utensil;

import com.ark.nimonscooked.Item.Item;
import com.ark.nimonscooked.Item.Items.Ingredient;
import com.ark.nimonscooked.Item.Items.IngredientState;

public class FryingPan extends CookingDevice{
    public FryingPan() {
        super(true);
        name = "Frying Pan";
    }

    @Override
    public boolean canInputItem(Item item) {
        if(!(item instanceof Ingredient ingredient)) return false;
        return (ingredient.getState() == IngredientState.CHOPPED);
    }
}
