package com.ark.nimonscooked.Renderer.Display.Entity;

import com.ark.Player.Player;
import com.ark.nimonscooked.Renderer.GameRenderer;
import com.ark.nimonscooked.World.Entity;
import com.ark.nimonscooked.World.Position;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class PlayerDisplay extends EntityDisplay {

    public PlayerDisplay(Entity e) {
        super(e);
    }

    @Override
    public void draw(GraphicsContext gc) {
        double size = GameRenderer.getTileSize();
        Position p = entity.getPosition();
        gc.setGlobalAlpha(1.0);
        if(entity.getName().equals("Joe0")){
            gc.setFill(Color.BLUE);
            System.out.println("p1");
        }else {gc.setFill(Color.RED); System.out.println("p2");};
        System.out.println(entity.getName() + " : " +p);
        gc.fillRect(p.x*size, p.y*size, size, size);
    }
}
