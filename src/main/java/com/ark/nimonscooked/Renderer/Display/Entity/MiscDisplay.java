package com.ark.nimonscooked.Renderer.Display.Entity;

import com.ark.nimonscooked.Renderer.GameRenderer;
import com.ark.nimonscooked.World.Entity;
import com.ark.nimonscooked.World.Position;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class MiscDisplay extends EntityDisplay {
    public MiscDisplay(Entity e) {
        super(e);
    }

    @Override
    public void draw(GraphicsContext gc) {
        double size = GameRenderer.getTileSize();
        Position p = entity.getPosition();
        gc.setGlobalAlpha(1.0);
        gc.setFill(Color.DIMGRAY); // Default white for now
        gc.fillRect(p.x * size, p.y * size, size, size);
    }
}
