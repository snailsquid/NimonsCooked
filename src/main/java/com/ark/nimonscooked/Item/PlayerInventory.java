package com.ark.nimonscooked.Item;

public class PlayerInventory extends Inventory<Item>{
    public PlayerInventory() {
        super(1);
    }
    public Slot<Item> getSlot(){return getSlot(0);}
    public boolean hasItem(){return getSlot().isEmpty();}
}
