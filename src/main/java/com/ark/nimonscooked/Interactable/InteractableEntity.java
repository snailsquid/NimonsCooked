package com.ark.nimonscooked.Interactable;

import com.ark.Player.Player;
import com.ark.nimonscooked.World.Entity;
import com.ark.nimonscooked.World.Position;

public abstract class InteractableEntity extends Entity {
    public InteractableEntity(String name, Position position, boolean blocking, int layer) {
        super(name, position, blocking, layer);
    }

    protected InteractableEntity() {
        super();
    }

    public abstract void interact(Player player);
}
