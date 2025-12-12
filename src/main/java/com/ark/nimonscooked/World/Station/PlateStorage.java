package com.ark.nimonscooked.World.Station;

import com.ark.Player.Player;
import com.ark.nimonscooked.Item.Item;
import com.ark.nimonscooked.Item.Items.Utensil.Plate;
import com.ark.nimonscooked.World.Position;

import java.util.Stack;

public class PlateStorage extends StationEntity implements Storage<Plate> {
    private Stack<Plate> plates = new Stack<>();
    public PlateStorage(Position position, int initialPlates) {
        super("PlateStorage", WorkstationType.PLATE_STORAGE, position);
        for(int i = 0; i<initialPlates; i++){
            store(new Plate());
        }
    }

    @Override
    public void store(Plate item) {
        if(item instanceof Plate plate){
            System.out.println("Plate stored");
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
