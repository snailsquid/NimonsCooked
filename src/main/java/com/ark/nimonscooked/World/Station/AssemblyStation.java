package com.ark.nimonscooked.World.Station;

import com.ark.nimonscooked.Item.Item;
import com.ark.nimonscooked.World.Position;

public class AssemblyStation extends StationEntity implements Station {
    public AssemblyStation(Position position) {
        super("Assembly Station", WorkstationType.ASSEMBLY, position);
    }

    @Override
    public Item work(Item item) {
        // TODO: Implement assembly logic
        System.out.println("Assembling item: " + item);
        return item;
    }

    @Override
    public Item take() {
        // TODO: Implement take from inventory
        return null;
    }

    @Override
    public boolean canWork(Item item) {
        return true;
    }
}
