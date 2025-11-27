package com.ark.nimonscooked.Item;

import com.ark.nimonscooked.World.Entity;
import com.ark.nimonscooked.World.Position;

public class ItemEntity extends Entity {
    public ItemEntity(Item item, Position position){
        super(item.name, position, false, 5);
    }
}
