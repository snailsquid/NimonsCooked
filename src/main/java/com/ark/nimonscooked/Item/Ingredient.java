package com.ark.nimonscooked.Item;

public class Ingredient extends Item implements Preparable {
    private IngredientState state;
    private final boolean choppable;
    private final boolean cookable;
    private final IngredientState plateableState;

    public Ingredient(String name, boolean choppable, boolean cookable, IngredientState plateableState) {
        this.name = name;
        this.state = IngredientState.RAW;
        this.choppable = choppable;
        this.cookable = cookable;
        this.plateableState = plateableState;
    }

    @Override
    public boolean canBeChopped() {
        if (choppable == false) {
            return false;
        }
        if (state == IngredientState.RAW) {
            return true;
        }
        return false;
    }

    @Override
    public boolean canBeCooked() {
        if (cookable == false) {
            return false;
        }
        if (state == IngredientState.RAW) {
            return true;
        }
        if (state == IngredientState.CHOPPED) {
            return true;
        }
        return false;
    }

    @Override
    public boolean canBePlacedOnPlate() {
        if (state == plateableState) {
            return true;
        }
        return false;
    }

    @Override
    public void chop() {
        if (canBeChopped()) {
            state = IngredientState.CHOPPED;
        }
    }

    @Override
    public void cook() {
        if (canBeCooked()) {
            state = IngredientState.COOKED;
        }
    }

    @Override
    public IngredientState getState() {
        return state;
    }

    @Override
    public void setState(IngredientState state) {
        this.state = state;
    }

    public boolean isChoppable() {
        return choppable;
    }

    public boolean isCookable() {
        return cookable;
    }

    public IngredientState getPlateableState() {
        return plateableState;
    }
}
