package com.ark.nimonscooked.Interactable;

import com.ark.Player.Player;
import com.ark.nimonscooked.Item.Inventory;
import com.ark.nimonscooked.Item.Item;
import com.ark.nimonscooked.World.Direction;
import com.ark.nimonscooked.World.Directional;
import com.ark.nimonscooked.World.Position;

public abstract class InventoryInteractable extends BlockEntity implements Directional {
    private Inventory<Item> inventory;
    private Direction direction;
    public InventoryInteractable(String name, Position position) {
        super(name, position);
    }

    @Override
    public Direction getDirection() {
        return direction;
    }

    @Override
    public void setDirection(Direction direction) {
        this.direction = direction;
    }

    public Inventory<Item> getInventory(){return inventory;}
}
