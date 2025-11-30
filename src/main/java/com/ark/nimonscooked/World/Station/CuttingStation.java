package com.ark.nimonscooked.World.Station;

import com.ark.nimonscooked.Item.Item;
import com.ark.nimonscooked.World.Position;

public class CuttingStation extends StationEntity implements Station {
    public CuttingStation(Position position) {
        super("Cutting Station", WorkstationType.CUTTING, position);
    }

    @Override
    public Item work(Item item) {
        // TODO: Implement cutting logic
        System.out.println("Cutting item: " + item);
        return item;
    }

    @Override
    public Item take() {
        // TODO: Implement take from inventory
        return null;
    }
}
