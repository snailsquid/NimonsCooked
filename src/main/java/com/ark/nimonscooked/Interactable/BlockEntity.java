package com.ark.nimonscooked.Interactable;

import com.ark.nimonscooked.World.Position;

public class BlockEntity extends InteractableEntity {
    public BlockEntity(String name, Position position) {
        super(name, position, true, 4);
    }
}
