package com.ark.nimonscooked.World;

import com.ark.Player.Player;
import com.ark.nimonscooked.Interactable.InteractableEntity;
import com.ark.nimonscooked.Interactable.MiscEntity;
import com.ark.nimonscooked.Item.ItemEntity;
import com.ark.nimonscooked.NimonsCooked;
import com.ark.nimonscooked.Renderer.Renderable;

public class Entity implements Renderable {
    protected String name;
    protected Position position;
    protected boolean blocking;
    protected int layer;
    protected World world;

    public Entity(){
        this("entity", new Position(0,0), false, 1);
    }

    public Entity(String name, Position position, boolean blocking, int layer){
        this.name = name;
        this.position = position;
        this.blocking = blocking;
        this.layer = layer;
        NimonsCooked.getRenderManager().addEntity(this);
    }

    public boolean isBlocking(){
        return blocking;
    }
    public Position getPosition(){
        return position;
    }
    public void setPosition(Position p) {position = p;}
    public int getLayer(){
        return layer;
    }
    public String getName() {return name;}
    public void setWorld(World world){this.world = world;}

    @Override
    public String toString() {
        return getName()+getPosition();
    }

    @SuppressWarnings("unchecked")
    protected final <T extends Entity> Class<T> getConcreteClass() {
        return (Class<T>) getTileClass(this.getClass());
    }
    protected static Class<? extends Entity> getTileClass(Class<? extends Entity> type){
        if(InteractableEntity.class.isAssignableFrom(type)){
            return InteractableEntity.class;
        }else if(Player.class.isAssignableFrom(type)){
            return Player.class;
        }else return MiscEntity.class;
    }
}
