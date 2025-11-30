package com.ark.nimonscooked.World.Station;

import com.ark.nimonscooked.Item.Item;

public interface Storage {
    void store(Item item);

    Item take();
}
