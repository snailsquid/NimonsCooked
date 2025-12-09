package com.ark.nimonscooked.World.Station;

import com.ark.nimonscooked.Item.Item;
import com.ark.nimonscooked.World.Position;

public class CookingStation extends StationEntity implements Station {
    public CookingStation(Position position) {
        super("Cooking Station", WorkstationType.COOKING, position);
    }

    @Override
    public Item work(Item item) {
        // TODO: Implement cooking logic
        System.out.println("Cooking item: " + item);
        return item;
    }

    @Override
    public Item take() {
        // TODO: Implement take from inventory
        return null;
    }
}
