package com.ark.nimonscooked.World.Station;

import com.ark.nimonscooked.Item.Item;
import com.ark.nimonscooked.World.Position;

public class IngredientStorage extends StationEntity implements Storage {
    public IngredientStorage(Position position) {
        super("Ingredient Storage", WorkstationType.INGREDIENT_STORAGE, position);
    }

    @Override
    public void store(Item item) {
        // TODO: Implement storage logic
        System.out.println("Storing ingredient: " + item);
    }

    @Override
    public Item take() {
        // TODO: Implement take from storage
        return null;
    }
}
