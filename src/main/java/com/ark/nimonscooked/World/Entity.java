package com.ark.nimonscooked.World;

import com.ark.nimonscooked.NimonsCooked;
import com.ark.nimonscooked.Renderer.Renderable;

public class Entity implements Renderable {
    protected String name;
    protected Position position;
    protected boolean blocking;
    protected int layer;
    public final World world;

    public Entity(World world){
        this("entity", new Position(0,0), false, 1, world);
    }

    public Entity(String name, Position position, boolean blocking, int layer, World world){
        this.name = name;
        this.position = position;
        this.blocking = blocking;
        this.layer = layer;
        this.world = world;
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

}
