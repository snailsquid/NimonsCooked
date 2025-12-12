package com.ark.nimonscooked.World.Station;

import com.ark.nimonscooked.Interactable.BlockEntity;
import com.ark.nimonscooked.Interactable.InteractableEntity;
import com.ark.nimonscooked.Item.Inventory;
import com.ark.nimonscooked.Item.Item;

public abstract class InventoryInteractable extends BlockEntity {
    protected Inventory<Item> inventory;

    protected InventoryInteractable(String name, com.ark.nimonscooked.World.Position position) {
        super(name, position);
    }

    public Inventory<Item> getInventory() {
        return inventory;
    }

    protected void setInventory(Inventory<Item> inventory) {
        this.inventory = inventory;
    }
}
