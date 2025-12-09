package com.ark.nimonscooked.World.Station;

import com.ark.nimonscooked.Item.Item;
import com.ark.nimonscooked.World.Position;

public class PlateStorage extends StationEntity implements Storage {
    public PlateStorage(Position position) {
        super("Plate Storage", WorkstationType.PLATE_STORAGE, position);
    }

    @Override
    public void store(Item item) {
        // TODO: Implement storage logic
        System.out.println("Storing plate: " + item);
    }

    @Override
    public Item take() {
        // TODO: Implement take from storage
        return null;
    }
}
