package com.ark.nimonscooked.World.Station;

import com.ark.nimonscooked.Item.Item;

public interface Storage<T extends Item> {
    void store(T item);

    T take();
}
