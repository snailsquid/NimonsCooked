package com.ark.nimonscooked.World.Station;

import com.ark.nimonscooked.Item.Item;
import com.ark.nimonscooked.World.Position;

public class TrashStation extends StationEntity implements Station {
    public TrashStation(Position position) {
        super("Trash Station", WorkstationType.TRASH, position);
    }

    @Override
    public boolean work(Item item) {
        // TODO: Implement trash disposal logic
        System.out.println("Disposing item: " + item);
        return false;
    }

    @Override
    public Item take() {
        return null;
    }

    @Override
    public boolean canWork(Item item) {
        return true;
    }
}
