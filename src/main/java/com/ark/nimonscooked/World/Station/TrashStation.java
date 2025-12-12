package com.ark.nimonscooked.World.Station;

import com.ark.Player.Player;
import com.ark.nimonscooked.Item.Item;
import com.ark.nimonscooked.Item.Items.Ingredient;
import com.ark.nimonscooked.Item.Items.Utensil.KitchenUtensil;
import com.ark.nimonscooked.Item.Items.Utensil.Plate;
import com.ark.nimonscooked.World.Position;

public class TrashStation extends StationEntity implements Station {
    public TrashStation(Position position) {
        super("Trash Station", WorkstationType.TRASH, position);
    }

    @Override
    public boolean work(Item item) {
        // TODO: Implement trash disposal logic
        System.out.println("Disposing item: " + item);
        return false;
    }

    @Override
    public boolean canDrop(Item item) {
        return item instanceof KitchenUtensil || item instanceof Ingredient;
    }

    @Override
    public void dropPickup(Player player) {
        Item item = player.getInventory().getSlot().peek();
        if(item instanceof KitchenUtensil utensil){
            utensil.getCurrentDish().clear();
            if(item instanceof Plate plate){
                plate.setCleanState(false);
            }
        }else if(item instanceof Ingredient){
            player.getInventory().getSlot().takeItem();
        }
    }

    @Override
    public Item take() {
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
