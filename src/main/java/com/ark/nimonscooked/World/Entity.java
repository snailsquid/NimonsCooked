package com.ark.nimonscooked.World;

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
    public int getLayer(){
        return layer;
    }
    public String getName() {return name;}
    public void setWorld(World world){this.world = world;}
    @SuppressWarnings("unchecked")
    protected final <T extends Entity> Class<T> getConcreteClass() {
        // The cast is performed ONLY here, where it is centralized.
        return (Class<T>) this.getClass();
    }
}
