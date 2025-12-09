package com.ark.nimonscooked.World.Station;

import com.ark.nimonscooked.Item.Item;
import com.ark.nimonscooked.Item.Items.Utensil.CookingDevice;
import com.ark.nimonscooked.Item.Items.Utensil.KitchenUtensil;
import com.ark.nimonscooked.World.Position;

public class CookingStation extends StationEntity implements Station {
    CookingDevice placedDevice;
    public CookingStation(Position position) {
        super("Cooking Station", WorkstationType.COOKING, position);
    }
    public CookingStation(Position position, CookingDevice device){
        super("Cooking Station", WorkstationType.PLATE_STORAGE, position);
        placedDevice = device;
    }

    @Override
    public Item work(Item item) {
        // TODO: Implement cooking logic
        System.out.println("Cooking item: " + item);
        return item;
    }

    @Override
    public Item take() {
        // TODO: Implement take from inventory
        return null;
    }

    @Override
    public String toString() {
        return name+" ("+placedDevice.getName()+")"+getPosition();
    }
}
