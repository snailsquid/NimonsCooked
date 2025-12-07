package com.ark.Player;

import com.ark.Player.Actions.Action;
import com.ark.nimonscooked.Item.Item;
import com.ark.nimonscooked.Item.ItemEntity;
import com.ark.nimonscooked.Item.PlayerInventory;
import com.ark.nimonscooked.World.*;

public class Player extends MovableEntity {
    private String id;
    private Action currentAction;
    private final PlayerInventory inventory;

    public Player(String id, String name, Position position, Direction direction){
        super(name, position, direction);
        this.id = id;
        this.direction = direction;
        this.inventory = new PlayerInventory();
    }
    public Player(){
        this("000", "unnamed", new Position(0,0), Direction.Left);
    }

    public void dropPickup(){
        // only drop pickup first
        boolean hasItem = inventory.hasItem();
        boolean hasFront = getFrontTile().getEntity(ItemEntity.class) != null;
        Item item = inventory.getSlot().takeItem();
        pickup();
        drop(item);
    }

    private void drop(Item item){
        if(item == null) return;
        ItemEntity e = new ItemEntity(item, getFrontPosition());
        World.spawn(world, e);
        System.out.println("dropped " + e.getName());
    }


    private void pickup(){
        Tile t = getFrontTile();
        if(t == null) return;
        ItemEntity e = t.pickupEntity(ItemEntity.class);
        if(e == null) return;
        inventory.setSlot(e.getItem());
        System.out.println("picked up " + e.getName());
    }
}
