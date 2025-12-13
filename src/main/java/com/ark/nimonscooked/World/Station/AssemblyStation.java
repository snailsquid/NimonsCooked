package com.ark.nimonscooked.World.Station;

import com.ark.Player.Player;
import com.ark.nimonscooked.Item.Item;
import com.ark.nimonscooked.Item.Items.Ingredient;
import com.ark.nimonscooked.Item.Items.Utensil.Plate;
import com.ark.nimonscooked.World.Position;

public class AssemblyStation extends StationEntity implements Station {
    public AssemblyStation(Position position) {
        super("Assembly Station", WorkstationType.ASSEMBLY, position);
    }

    @Override
    public boolean canDrop(Item item) {
        return(item instanceof Ingredient || item instanceof Plate);
    }

    @Override
    public void dropPickup(Player player) {
        Item heldItem = player.getInventory().getSlot().peek();
        System.out.println(heldItem);
        if(heldItem instanceof Plate plate){
            plate.addItem(inventory.getSlot(0).takeItem());
        }
        else if(heldItem instanceof Ingredient ingredient){
            Item item = inventory.getSlot(0).takeItem();
            inventory.setSlot(0, ingredient);
            player.getInventory().getSlot().takeItem();
            player.getInventory().getSlot().place(item);
        }else if(heldItem == null){
            Item item = inventory.getSlot(0).takeItem();
            player.getInventory().getSlot().takeItem();
            player.getInventory().getSlot().place(item);
        }
    }

    @Override
    public boolean work(Item item) {
        // TODO: Implement assembly logic
        return false;
    }

    @Override
    public Item take() {
        // TODO: Implement take from inventory
        return null;
    }

    @Override
    public boolean canWork(Item item) {
        return true;
    }

    @Override
    public void stopWork() {

    }
}
