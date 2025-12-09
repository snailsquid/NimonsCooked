package com.ark.nimonscooked.Interactable;

import com.ark.Player.Player;
import com.ark.nimonscooked.Item.Item;
import com.ark.nimonscooked.World.Entity;
import com.ark.nimonscooked.World.Position;

public abstract class InteractableEntity extends Entity {
    public InteractableEntity(String name, Position position, boolean blocking, int layer) {
        super(name, position, blocking, layer);
    }

    public void interact(Player player){};
    public void dropPickup(Player player){};
    public boolean canDrop(Item item){return false;};
    protected InteractableEntity() {
        super();
    }

}
