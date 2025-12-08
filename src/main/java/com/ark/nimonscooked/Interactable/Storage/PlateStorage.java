package com.ark.nimonscooked.Interactable.Storage;

import com.ark.Player.Player;
import com.ark.nimonscooked.Item.Item;
import com.ark.nimonscooked.Item.Items.Plate;
import com.ark.nimonscooked.World.Position;

import java.util.Stack;

public class PlateStorage extends Storage<Plate>{

    private Stack<Plate> plates = new Stack<>();
    public PlateStorage(Position position, int initialPlates) {
        super("PlateStorage", position);
        for(int i = 0; i<initialPlates; i++){
            store(new Plate());
        }
    }

    @Override
    public void store(Plate item) {
        if(item instanceof Plate plate){
            plates.push(plate);
        }
    }

    @Override
    public Plate take() {
        if(plates.isEmpty()) return null;
        return plates.pop();
    }

    @Override
    public void dropPickup(Player player) {
        Plate p = take();
        if(p == null) return;
        player.getInventory().setSlot(p);
    }

    @Override
    public boolean canDrop(Item item) {
        return item instanceof Plate;
    }
}
