package com.ark.nimonscooked.Item;

import com.ark.nimonscooked.World.Entity;
import com.ark.nimonscooked.World.Position;
import com.ark.nimonscooked.World.World;

public class ItemEntity extends Entity {
    public ItemEntity(Item item, Position position, World world){
        super(item.name, position, false, 5, world);
    }
}
