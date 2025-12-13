package com.ark.nimonscooked.World;

import com.ark.nimonscooked.Game.Order.Recipe;
import com.ark.nimonscooked.Game.Round.RoundManager;
import com.ark.nimonscooked.Interactable.BlockEntity;
import com.ark.nimonscooked.Interactable.InteractableEntity;
import com.ark.nimonscooked.Item.ItemEntity;
import com.ark.nimonscooked.World.Station.PlateStorage;
import javafx.geometry.Pos;

import java.util.ArrayList;
import java.util.List;

public abstract class World {
    protected String name;
    protected List<List<Tile>> layout = new ArrayList<>();
    protected List<Recipe> allowedRecipes = new ArrayList<>();
    protected final int WIDTH, HEIGHT;
    protected static Camera activeCamera;
    protected final WorldManager worldManager;
    private PlateStorage plateStorage;

    public int getWIDTH() {
        return WIDTH;
    }

    public int getHEIGHT() {
        return HEIGHT;
    }

    public World(WorldManager worldManager, int width, int height){
        this.worldManager = worldManager;
        WIDTH = width;
        HEIGHT = height;
        for(int i = 0; i < WIDTH; i++){
            List<Tile> row = new ArrayList<>();
            for(int j = 0; j < HEIGHT; j++){
                row.add(new Tile(this));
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
        if(x < 0 || x >= WIDTH || y < 0 || y >= HEIGHT){
            return null;
        }
        return layout.get(x).get(y);
    }
    public void moveEntity(Entity e, Position destination){
        Position prevPos = new Position(e.getPosition());
        getTile(prevPos).pickupEntity(e.getConcreteClass());
        getTile(destination).setEntity(e.getConcreteClass(), e);
        e.setPosition(destination);
    }
    public static <T extends Entity> boolean spawn(T entity){
        return spawn(RoundManager.getInstance().getActiveRound().getWorldManager().getCurrentWorld(), entity);
    }
    public static <T extends Entity> boolean spawn(World world, T entity){
        entity.setWorld(world);
        Tile t = world.getTile(entity.position);
        if(t == null) return false;
        Entity e = t.setEntity(entity.getConcreteClass(), entity);
        if(e != null){
            System.out.println("There's already "+e.getName()+" in this location, overriding");
        }
        System.out.println("Spawned "+ entity );
        return true;
    };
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
    public abstract List<Position> getChefSpawnPoints();

    public PlateStorage getPlateStorage(){
        return plateStorage;
    }
    protected void setPlateStorage(PlateStorage plateStorage){
        this.plateStorage = plateStorage;
    }
}
