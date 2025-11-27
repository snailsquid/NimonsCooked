package com.ark.nimonscooked.Renderer;

import com.ark.nimonscooked.NimonsCooked;
import com.ark.nimonscooked.Renderer.Display.EntityDisplayFactory;
import com.ark.nimonscooked.World.Camera;
import com.ark.nimonscooked.World.Entity;
import com.ark.nimonscooked.World.Position;
import com.ark.nimonscooked.World.Rectangle;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class GameRenderer extends Renderer<Entity> {
    private static final double TILE_SIZE = 50;
    private GraphicsContext gc;
    private RenderManager rm;
    private static Color BACKGROUND_COLOR = Color.WHITE;
    private EntityDisplayFactory factory ;

    public GameRenderer(RenderManager rm){
        this(rm, 200, 500, new Position(0,0));
    }
    public GameRenderer(RenderManager rm, double width, double height, Position position){
        super(width, height, position);
        this.rm = rm;
        entitiesToRender = new ArrayList<>();
    }
    public void setGraphicsContext(GraphicsContext gc){
        this.gc = gc;
        factory = new EntityDisplayFactory(gc);
    }
    @Override
    public void render(Entity entity) throws NullPointerException {
        if(gc == null){
            throw new NullPointerException("Graphics Context is null, set it first before rendering");
        }
        Position p = entity.getPosition();
        clear();
        factory.create(entity).draw(gc);
    }

    public void clear(){
        gc.setGlobalAlpha(1.0);
        gc.setFill(BACKGROUND_COLOR);
        gc.fillRect(0,0, width, height);
    }

    public List<Entity> entitiesToRender;
    public void renderGame(Camera camera){
        Set<Entity> entities = camera.intersectViewport(entitiesToRender);
        for(Entity entity: entities){
            render(entity);
        }
    }
    private void clearEntities(){
        entitiesToRender.clear();
    }
    public void addEntity(Entity entity){
        entitiesToRender.add(entity);
    }
    public static double getTileSize(){
        return TILE_SIZE;
    }
}
