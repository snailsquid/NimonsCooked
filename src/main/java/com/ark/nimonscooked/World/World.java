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
    protected final WorldManager worldManager;

    public World(WorldManager worldManager, int width, int height){
        this.worldManager = worldManager;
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

    public Tile getTile(int x, int y){
        return layout.get(x).get(y);
    }
    public Tile getTile(Position p){
        return layout.get((int)p.x).get((int)p.y);
    }
    public static <T extends Entity> T spawn(T entity){
        return spawn(WorldManager.getCurrentWorld(), entity);
    }
    public static <T extends Entity> T spawn(World world, T entity){
        entity.setWorld(world);
        return world.getTile(entity.position).setEntity(entity.getConcreteClass(),entity);
    };
    public abstract void load();
    public abstract void unload();
    public abstract void importLayout();
    public static Camera getActiveCamera() {
        return activeCamera;
    }
}
