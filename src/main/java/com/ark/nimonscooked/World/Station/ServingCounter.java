package com.ark.nimonscooked.World.Station;

import com.ark.nimonscooked.Item.Item;
import com.ark.nimonscooked.World.Position;

public class ServingCounter extends StationEntity implements Counter {
    public ServingCounter(Position position) {
        super("Serving Counter", WorkstationType.SERVING, position);
    }

    @Override
    public void serve(Item item) {
        // TODO: Implement serving logic
        System.out.println("Serving item: " + item);
    }
}
