package com.ark.nimonscooked.World.Station;

import com.ark.nimonscooked.Item.Item;
import com.ark.nimonscooked.Item.Items.Utensil.Plate;
import com.ark.nimonscooked.World.Position;

public class WashingStation extends StationEntity implements Station {
    public WashingStation(Position position) {
        super("Washing Station", WorkstationType.WASHING, position);
    }

    @Override
    public boolean work(Item item) {
        // TODO: Implement washing logic
        System.out.println("Washing item: " + item);
        return false;
    }

    @Override
    public Item take() {
        // TODO: Implement take from inventory
        return null;
    }

    @Override
    public boolean canWork(Item item) {
        return item instanceof Plate;
    }
}
