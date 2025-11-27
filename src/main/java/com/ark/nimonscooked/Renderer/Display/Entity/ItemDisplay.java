package com.ark.nimonscooked.Renderer.Display.Entity;

import com.ark.nimonscooked.Item.ItemEntity;
import com.ark.nimonscooked.Renderer.Display.Display;
import com.ark.nimonscooked.Renderer.GameRenderer;
import com.ark.nimonscooked.World.Position;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class ItemDisplay extends EntityDisplay {

    public ItemDisplay(ItemEntity item){
        super(item);
    }
    @Override
    public void draw(GraphicsContext gc) {
        double size = GameRenderer.getTileSize();
        Position p = entity.getPosition();
        gc.setGlobalAlpha(1.0);
        gc.setFill(Color.ORANGE);
        gc.fillRect(p.x*size, p.y*size, size, size);
    }
}
