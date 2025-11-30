package com.ark.nimonscooked.World.Station;

import com.ark.Player.Player;
import com.ark.nimonscooked.Item.Inventory;
import com.ark.nimonscooked.World.Position;

public abstract class StationEntity extends InventoryInteractable {
    private final WorkstationType type;

    protected StationEntity(String name, WorkstationType type, Position position) {
        super(name, position, true, 5);
        this.type = type;
        this.inventory = new Inventory<>(1);
    }

    protected StationEntity(String name, WorkstationType type, Position position, int inventorySize) {
        super(name, position, true, 5);
        this.type = type;
        this.inventory = new Inventory<>(inventorySize);
    }

    public WorkstationType getStationType() {
        return type;
    }

    @Override
    public void interact(Player player) {
        System.out.printf("%s interacts with %s%n", 
            player != null ? player.getName() : "Unknown", getName());
    }
}
