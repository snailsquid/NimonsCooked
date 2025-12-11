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
    public void dropPickup(Player player) {
        Item item = player.getInventory().getSlot().takeItem();
        serve(item);
        Plate plate = new Plate();
        plate.setCleanState(false);
        player.getInventory().setSlot(plate);
    }

    @Override
    public void serve(Item item) {
        if(!(item instanceof Plate plate)) return;
        if(plate.getCurrentDish().isEmpty()) return;

        System.out.println("Serving item: " + item);
        RoundManager.getActiveRound().getOrderManager().finishDish(plate.getCurrentDish());
    }
}
