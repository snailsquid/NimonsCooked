package com.ark.nimonscooked.Interactable.Station;

import com.ark.Player.Player;
import com.ark.nimonscooked.Interactable.InventoryInteractable;
import com.ark.nimonscooked.Item.Item;
import com.ark.nimonscooked.World.Position;

public abstract class Station extends InventoryInteractable {
    public Station(String name, Position position, boolean blocking, int layer) {
        super(name, position);
    }

    public void interact(Player player){
        work(player, player.getInventory().getSlot().takeItem());
    }
    public abstract Item work(Player player, Item item);
}
