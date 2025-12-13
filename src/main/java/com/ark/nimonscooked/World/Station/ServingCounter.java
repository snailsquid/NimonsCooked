package com.ark.nimonscooked.World.Station;

import com.ark.Player.Player;
import com.ark.nimonscooked.Game.Round.RoundManager;
import com.ark.nimonscooked.Item.Item;
import com.ark.nimonscooked.Item.Items.Utensil.Plate;
import com.ark.nimonscooked.NimonsCooked;
import com.ark.nimonscooked.World.Position;

public class ServingCounter extends StationEntity implements Counter {
    public ServingCounter(Position position) {
        super("Serving Counter", WorkstationType.SERVING, position);
    }

    @Override
    public boolean canDrop(Item item) {
        return item instanceof Plate plate && !plate.getCurrentDish().isEmpty();
    }

    @Override
    public void dropPickup(Player player) {
        Item item = player.getInventory().getSlot().peek();
        if(!canDrop(item)) return;
        serve(item);
        Plate plate = new Plate();
        plate.setCleanState(false);
        player.getInventory().getSlot().takeItem();
        RoundManager.getInstance().getActiveRound().getWorldManager().getCurrentWorld().getPlateStorage().store(plate);
    }

    @Override
    public void serve(Item item) {
        if(!(item instanceof Plate plate)) return;
        if(plate.getCurrentDish().isEmpty()) return;

        System.out.println("Serving item: " + item);
        RoundManager.getInstance().getActiveRound().getOrderManager().finishDish(plate.getCurrentDish());
    }
}
