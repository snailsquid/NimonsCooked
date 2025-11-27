package com.ark.nimonscooked.Interactable;

import com.ark.Player.Player;
import com.ark.nimonscooked.World.Entity;

public abstract class InteractableEntity extends Entity {
    public abstract void interact(Player player);
}
