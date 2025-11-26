package com.ark.nimonscooked.Renderer;

import com.ark.nimonscooked.NimonsCooked;
import com.ark.nimonscooked.World.Camera;
import com.ark.nimonscooked.World.Entity;
import com.ark.nimonscooked.World.Position;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class GameRenderer extends Renderer<Entity> {
    private static final int TILE_SIZE = 50;
    private GraphicsContext gc;
    private RenderManager rm;
    private static Color BACKGROUND_COLOR = Color.WHITE;

    public GameRenderer(RenderManager rm){
        this.rm = rm;
        entitiesToRender = new ArrayList<>();
    }
    public void setGraphicsContext(GraphicsContext gc){
        this.gc = gc;
    }
    @Override
    public void render(Entity entity) {
        Position prev = entity.getPreviousPosition();
        Position p = entity.getPosition();
        gc.setGlobalAlpha(1.0);
        gc.setFill(BACKGROUND_COLOR);
        gc.fillRect(prev.x*TILE_SIZE, prev.y*TILE_SIZE, TILE_SIZE, TILE_SIZE);
        gc.setFill(Color.BLUE);
        gc.fillRect(p.x*TILE_SIZE, p.y*TILE_SIZE, TILE_SIZE, TILE_SIZE);
        System.out.println("Render Entity: "+entity.getName() + " " + prev + " -> " + p);
    }

    public List<Entity> entitiesToRender;
    public void renderGame(Camera camera){
        Set<Entity> entities = camera.intersectViewport(entitiesToRender);
        for(Entity entity: entities){
            render(entity);
        }
        clearEntities();
    }
    private void clearEntities(){
        entitiesToRender.clear();
    }
    public void addEntity(Entity entity){
        entitiesToRender.add(entity);
    }
}
