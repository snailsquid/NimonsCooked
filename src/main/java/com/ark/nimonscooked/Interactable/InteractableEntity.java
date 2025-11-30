package com.ark.nimonscooked.Interactable;

import com.ark.Player.Player;
import com.ark.nimonscooked.World.Entity;
import com.ark.nimonscooked.World.Position;

public abstract class InteractableEntity extends Entity {
    protected InteractableEntity() {
        super();
    }

    protected InteractableEntity(String name, Position position, boolean blocking, int layer) {
        super(name, position, blocking, layer);
    }

    public abstract void interact(Player player);
}
