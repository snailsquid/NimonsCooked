package com.ark.Player;

import com.ark.Player.Actions.Action;
import com.ark.nimonscooked.Game.Round.Round;
import com.ark.nimonscooked.Interactable.BlockEntity;
import com.ark.nimonscooked.Interactable.InteractableEntity;
import com.ark.nimonscooked.Item.Inventory;
import com.ark.nimonscooked.Item.Item;
import com.ark.nimonscooked.Item.ItemEntity;
import com.ark.nimonscooked.Item.Items.Ingredient;
import com.ark.nimonscooked.Item.Items.Utensil.CookingDevice;
import com.ark.nimonscooked.Item.Items.Utensil.Plate;
import com.ark.nimonscooked.Item.PlayerInventory;
import com.ark.nimonscooked.World.*;
import com.ark.nimonscooked.World.Station.ServingCounter;
import com.ark.nimonscooked.World.Station.Station;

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
        Item item = inventory.getSlot().peek();
        Tile front = getFrontTile();
        if(front == null) return;
        Entity e = front.getEntity(InteractableEntity.class);
        System.out.println(e);
        if(e instanceof ItemEntity itemEntity){
            if(itemEntity.getItem() instanceof CookingDevice cookingDevice){
                if(item == null){
                    pickup();
                }else {
                    pickup();
                    drop(item);
                }
            }else if(itemEntity.getItem() instanceof Plate plate){
                if(item == null){
                    pickup();
                }else if(plate.addItem(item)){
                    getInventory().getSlot().takeItem();
                }
            }
            else if(itemEntity.getItem() instanceof Ingredient ingredient){
                if(item instanceof Plate plate && plate.addItem(ingredient)){
                    Tile t = getFrontTile();
                    t.pickupEntity(InteractableEntity.class);
                }else{
                    pickup();
                    drop(item);
                }
            }
            else {
                pickup();
                drop(item);
            }
        }else if(e instanceof BlockEntity be){
            if(inventory.hasItem()){
                if(be.canDrop(item)){
                    be.dropPickup(this);
                }
            }else{
                be.dropPickup(this);
            }
        }else if(e == null){
            drop(item);
            inventory.getSlot().takeItem();
        }
    }

    private boolean drop(Item item){
        if(item == null) return false;
        ItemEntity e = new ItemEntity(item, getFrontPosition());
        return World.spawn(world, e);
    }

    private Station workingStation;
    public void use(){
        Tile front = getFrontTile();
        if(front == null) return;
        Entity entity = front.getEntity(InteractableEntity.class);
        Item item = inventory.getSlot().peek();
        if((entity instanceof Station station)) {
            if(station.work(item)){
                inventory.getSlot().takeItem();
                workingStation = station;
            }else{
                if(item == null){
                    Item took = station.take();
                    if(took != null)
                        inventory.setSlot(took);
                }
            }
        }else if(entity instanceof ServingCounter servingCounter){
            servingCounter.dropPickup(this);
        }
        else if(entity instanceof ItemEntity itemEntity){
            System.out.println(itemEntity);
            if(itemEntity.getItem() instanceof CookingDevice cookingDevice){
                if(item == null){
                    inventory.getSlot().place(cookingDevice.takeIngredient());
                }else{
                    Ingredient ingredient = cookingDevice.getIngredient();
                    if(cookingDevice.addItem(item)){
                        inventory.getSlot().takeItem();
                        inventory.getSlot().place(ingredient);
                    }
                }
            }else if(itemEntity.getItem() instanceof Plate plate){
                if(item!=null && plate.addItem(item)){
                    inventory.getSlot().takeItem();
                }
            }
        }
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

    public void throwHeld(){
        Position p = getFrontPosition();
        p.add(direction.getMovementVector());
        Tile t = world.getTile(p);
        if(t==null)return;
        Entity entity = t.getEntity(InteractableEntity.class);
        if(entity == null){
            t.setEntity(ItemEntity.class,new ItemEntity(getInventory().getSlot().takeItem(), p));
        }
    }

    @Override
    public void move(Movement movement) {
        super.move(movement);
        Position p = new Position(position);
        p.add(movement);
        Tile t = world.getTile(p);
        if(t == null || t.isBlocking() || workingStation == null) {return;}
        workingStation.stopWork();
    }

    public void dash(){
        prevPosition = new Position(getPosition());
        Position p = getFrontPosition();
        p.add(direction.getMovementVector());
        Tile t = world.getTile(p);
        if(t==null)return;
        Entity entity = t.getEntity(InteractableEntity.class);
        if(entity == null && !t.isBlocking()){
            world.moveEntity(this, p);
            if(workingStation!=null)
                workingStation.stopWork();
        }
    }

    public PlayerInventory getInventory(){return inventory;}

    public int getId() {
        return id;
    }
}
