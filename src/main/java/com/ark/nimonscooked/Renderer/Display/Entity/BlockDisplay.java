package com.ark.nimonscooked.Renderer.Display.Entity;

import com.ark.nimonscooked.Interactable.BlockEntity;
import com.ark.nimonscooked.Renderer.GameRenderer;
import com.ark.nimonscooked.Renderer.SpriteManager;
import com.ark.nimonscooked.World.Entity;
import com.ark.nimonscooked.World.Position;
import com.ark.nimonscooked.World.Station.*;
import com.ark.nimonscooked.Item.Items.Utensil.CookingDevice;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.image.Image;

public class BlockDisplay extends EntityDisplay{
    public BlockDisplay(Entity e) {
        super(e);
    }

    @Override
    public void draw(GraphicsContext gc) {
        double size = GameRenderer.getTileSize();
        Position p = entity.getPosition();
        String imageName = null;

        if (entity instanceof AssemblyStation) {
            imageName = "assembly_station";
        } else if (entity instanceof CuttingStation) {
            imageName = "cutting_station";
        } else if (entity instanceof ServingCounter) {
            imageName = "serving_counter";
        } else if (entity instanceof TrashStation) {
            imageName = "trash_station";
        } else if (entity instanceof WashingStation ws) {
            if (ws.hasDirtyPlates()) {
                imageName = "washing_station_dirty_plates";
            } else {
                imageName = "washing_station";
            }
        } else if (entity instanceof IngredientStorage storage) {
            String ingName = storage.take().getName().toLowerCase();
            imageName = "storage_ingredient_" + ingName;
        } else if (entity instanceof PlateStorage) {
            imageName = "storage_plate";
        } else if (entity instanceof CookingStation cs) {
            imageName = "stove";
            drawImage(gc, imageName, p, size);
            return;
        }

        if (imageName != null) {
            drawImage(gc, imageName, p, size);
        } else {
            // Fallback
            gc.setFill(Color.BROWN);
            gc.fillRect(p.x * size, p.y * size, size, size);
        }
    }

        private void drawImage(GraphicsContext gc, String name, Position p, double size) {
            Image img = SpriteManager.getItemImage(name);
            if (img != null) {
                gc.drawImage(img, p.x * size, p.y * size, size, size);
            }
        }
}
