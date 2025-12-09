package com.ark.nimonscooked.World.Station;

import com.ark.nimonscooked.Interactable.InteractableEntity;
import com.ark.nimonscooked.Item.Inventory;
import com.ark.nimonscooked.Item.Item;

public abstract class InventoryInteractable extends InteractableEntity {
    protected Inventory<Item> inventory;

    protected InventoryInteractable() {
        super();
    }

    protected InventoryInteractable(String name, com.ark.nimonscooked.World.Position position, boolean blocking, int layer) {
        super(name, position, blocking, layer);
    }

    public Inventory<Item> getInventory() {
        return inventory;
    }

    protected void setInventory(Inventory<Item> inventory) {
        this.inventory = inventory;
    }
}
