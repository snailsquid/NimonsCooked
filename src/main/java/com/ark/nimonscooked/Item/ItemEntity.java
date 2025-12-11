package com.ark.nimonscooked.Item;

import com.ark.Player.Player;
import com.ark.nimonscooked.Interactable.InteractableEntity;
import com.ark.nimonscooked.World.Entity;
import com.ark.nimonscooked.World.Position;
import com.ark.nimonscooked.World.WorldManager;
import com.ark.nimonscooked.World.World;

public class ItemEntity extends InteractableEntity {
    private Item item;
    public ItemEntity(Item item, Position position){
        super(item.name, position, true, 5);
        this.item = item;
    }

    public Item getItem(){
        return item;
    }

    @Override
    public String toString() {
        return "ItemEntity{" +
                "item=" + item +
                '}';
    }
}
