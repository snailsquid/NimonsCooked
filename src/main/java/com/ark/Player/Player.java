package com.ark.Player;

import com.ark.Player.Actions.Action;
import com.ark.nimonscooked.Interactable.BlockEntity;
import com.ark.nimonscooked.Item.Inventory;
import com.ark.nimonscooked.Item.Item;
import com.ark.nimonscooked.Item.ItemEntity;
import com.ark.nimonscooked.Item.PlayerInventory;
import com.ark.nimonscooked.World.*;

import java.util.HashSet;
import java.util.Set;

public class Player extends MovableEntity {
    private int id;
    private Action currentAction;
    private final PlayerInventory inventory;
    private static int lastId = 0;

    public Player(String name, Position position, Direction direction){
        super(name, position, direction);
        this.id = lastId+1;
        lastId = this.id;
        this.direction = direction;
        this.inventory = new PlayerInventory();
    }
    public Player(){
        this("unnamed", new Position(0,0), Direction.Left);
    }

    public void dropPickup(){
        // only drop pickup first
        Item item = inventory.getSlot().takeItem();
        pickup();
        drop(item);
        if(inventory.hasItem()){
            Tile front = getFrontTile();
            if(front == null) return;
            Entity b = front.getEntity(BlockEntity.class);
            if(b instanceof BlockEntity be)
                be.dropPickup(this);
        }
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
        Entity e = t.getEntity(ItemEntity.class);
        if(e instanceof ItemEntity ie) {
            t.pickupEntity(ItemEntity.class);
            inventory.setSlot(ie.getItem());
            System.out.println("picked up " + e.getName());
        }
    }

    public PlayerInventory getInventory(){return inventory;}
}
