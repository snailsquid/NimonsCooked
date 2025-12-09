package com.ark.nimonscooked.Item;

public interface Preparable {
    boolean canBeChopped();
    boolean canBeCooked();
    boolean canBePlacedOnPlate();
    void chop();
    void cook();
    IngredientState getState();
    void setState(IngredientState state);
}
