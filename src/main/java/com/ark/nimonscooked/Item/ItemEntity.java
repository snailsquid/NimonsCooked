package com.ark.nimonscooked.Item;

import com.ark.Player.Player;
import com.ark.nimonscooked.Interactable.InteractableEntity;
import com.ark.nimonscooked.World.Entity;
import com.ark.nimonscooked.World.Position;
import com.ark.nimonscooked.World.WorldManager;

public class ItemEntity extends InteractableEntity {
    public ItemEntity(Item item, Position position){
        super(item.name, position, false, 5);
    }

    @Override
    public void interact(Player player) {
    }

}
