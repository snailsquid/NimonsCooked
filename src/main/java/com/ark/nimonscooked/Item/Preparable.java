package com.ark.nimonscooked.Item;

import com.ark.nimonscooked.Item.Items.IngredientState;

public interface Preparable {
    boolean canBeChopped();
    boolean canBeCooked();
    boolean canBePlacedOnPlate();
    void chop();
    void cook();
    IngredientState getState();
    void setState(IngredientState state);
}
