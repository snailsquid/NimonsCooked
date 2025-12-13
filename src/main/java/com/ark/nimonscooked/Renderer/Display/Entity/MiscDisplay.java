package com.ark.nimonscooked.Renderer.Display.Entity;

import com.ark.nimonscooked.Renderer.GameRenderer;
import com.ark.nimonscooked.Renderer.SpriteManager;
import com.ark.nimonscooked.World.Entity;
import com.ark.nimonscooked.World.Position;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;

public class MiscDisplay extends EntityDisplay {
    public MiscDisplay(Entity e) {
        super(e);
    }

    @Override
    public void draw(GraphicsContext gc) {
        double size = GameRenderer.getTileSize();
        Position p = entity.getPosition();
        String name = entity.getName().toLowerCase();
        String imageName = null;

        if (name.contains("wall")) {
            imageName = "wall";
        }

        if (imageName != null) {
            Image img = SpriteManager.getItemImage(imageName);
            if (img != null) {
                gc.drawImage(img, p.x * size, p.y * size, size, size);
            }
        }
    }
}
