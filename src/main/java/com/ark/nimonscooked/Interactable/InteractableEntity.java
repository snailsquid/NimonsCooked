package com.ark.nimonscooked.Interactable;

import com.ark.Player.PlayerEntity;
import com.ark.nimonscooked.World.Entity;
import com.ark.nimonscooked.World.World;

public abstract class InteractableEntity extends Entity {
    public InteractableEntity(World world) {
        super(world);
    }

    public abstract void interact(PlayerEntity playerEntity);
}
