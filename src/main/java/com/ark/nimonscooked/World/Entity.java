package com.ark.nimonscooked.World;

import com.ark.nimonscooked.NimonsCooked;

public class Entity {
    protected String name;
    protected Position position;
    protected boolean blocking;
    protected int layer;
    protected Position prevPosition;

    public Entity(){
        this("entity", new Position(0,0), false, 1);
    }

    public Entity(String name, Position position, boolean blocking, int layer){
        this.name = name;
        this.position = position;
        this.prevPosition = position;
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
    public Position getPreviousPosition(){
        return prevPosition;
    }
    public int getLayer(){
        return layer;
    }
    public String getName() {return name;}
}
