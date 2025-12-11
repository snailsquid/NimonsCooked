package com.ark.nimonscooked.World.Station;

import com.ark.nimonscooked.Item.Item;
import com.ark.nimonscooked.Item.Items.Ingredient;
import com.ark.nimonscooked.Item.Items.IngredientState;
import com.ark.nimonscooked.World.Position;

public class CuttingStation extends StationEntity implements Station {
    public CuttingStation(Position position) {
        super("Cutting Station", WorkstationType.CUTTING, position);
    }

    @Override
    public boolean work(Item item) {
        // TODO: Implement cutting logic
        System.out.println("Cutting item: " + item);
        return false;
    }

    @Override
    public Item take() {
        // TODO: Implement take from inventory
        return null;
    }

    @Override
    public boolean canWork(Item item) {
        if(item instanceof Ingredient ingredient && ingredient.getState() == IngredientState.RAW) {
            return true;
        }

        return false;
    }
}
