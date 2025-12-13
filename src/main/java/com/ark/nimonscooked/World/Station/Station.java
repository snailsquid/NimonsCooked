package com.ark.nimonscooked.World.Station;

import com.ark.nimonscooked.Item.Item;

public interface Station {
    boolean work(Item item);

    Item take();
    boolean canWork(Item item);

    void stopWork();
}
