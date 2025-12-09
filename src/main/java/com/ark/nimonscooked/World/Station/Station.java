package com.ark.nimonscooked.World.Station;

import com.ark.nimonscooked.Item.Item;

public interface Station {
    Item work(Item item);

    Item take();
    boolean canWork(Item item);
}
