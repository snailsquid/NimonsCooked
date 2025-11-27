package com.ark.nimonscooked.World;

import com.ark.nimonscooked.Game.Order.Recipe;

import java.util.ArrayList;
import java.util.List;

public abstract class World {
    protected String name;
    protected List<List<Tile>> layout = new ArrayList<>();
    protected List<Recipe> allowedRecipes;
    protected final int WIDTH, HEIGHT;
    protected static Camera activeCamera;

    public World(int width, int height){
        WIDTH = width;
        HEIGHT = height;
        for(int i = 0; i < WIDTH; i++){
            List<Tile> row = new ArrayList<>();
            for(int j = 0; j < HEIGHT; j++){
                row.add(new Tile());
            }
            layout.add(row);
        }
        new Camera(this, WIDTH, HEIGHT, new Position(0,0));
        load();
    }

    public Tile getTile(Position p){
        return getTile((int) p.x,(int) p.y);
    }
    public Tile getTile(int x, int y){
        return layout.get(x).get(y);
    }
    public abstract void load();
    public abstract void unload();
    public abstract void importLayout();
    public static Camera getActiveCamera() {
        return activeCamera;
    }
    public <T extends Entity> void spawnEntity(Class<T> type, T e){
        getTile(e.getPosition()).setEntity(type, e);
    }
    public <T extends Entity> void despawnEntity(Class<T> type, T e){
        getTile(e.getPosition()).setEntity(type, null);
    }
    public <T extends Entity> void moveEntity(Class<T> type, T e, Position newPos){
        despawnEntity(type, e);
        e.setPosition(newPos);
        spawnEntity(type, e);
    }
}
