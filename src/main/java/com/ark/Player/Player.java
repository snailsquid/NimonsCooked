package com.ark.Player;

import com.ark.Player.Actions.Action;
import com.ark.nimonscooked.Item.Item;
import com.ark.nimonscooked.Item.ItemEntity;
import com.ark.nimonscooked.Item.PlayerInventory;
import com.ark.nimonscooked.World.*;

public class Player extends MovableEntity {
    private String id;
    private Action currentAction;
    private PlayerInventory inventory;

    public Player(String id, String name, Position position, Direction direction){
        super(name, position, direction);
        this.id = id;
        this.direction = direction;
    }
    public Player(){
        this("000", "unnamed", new Position(0,0), Direction.Left);
    }

    public void dropPickup(){
        // only drop pickup first
        if(inventory.hasItem()){
            Item item = inventory.getSlot().takeItem();
            drop(item);
        }
    }

    private void drop(Item item){
        ItemEntity e = new ItemEntity(item, getFrontPosition());
        World.spawn(world, e);
    }


    private void pickup(){

    }
}
