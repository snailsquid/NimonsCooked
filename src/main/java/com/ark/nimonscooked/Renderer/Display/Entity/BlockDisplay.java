package com.ark.nimonscooked.Renderer.Display.Entity;

import com.ark.nimonscooked.Interactable.BlockEntity;
import com.ark.nimonscooked.Renderer.GameRenderer;
import com.ark.nimonscooked.Renderer.SpriteManager;
import com.ark.nimonscooked.World.Entity;
import com.ark.nimonscooked.World.Position;
import com.ark.nimonscooked.World.Station.*;
import com.ark.nimonscooked.Item.Items.Utensil.CookingDevice;
import com.ark.nimonscooked.Item.Items.Utensil.BoilingPot;
import com.ark.nimonscooked.Item.Items.Utensil.FryingPan;
import com.ark.nimonscooked.Item.Items.Ingredient;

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
            CookingDevice device = cs.getPlacedDevice();
            if (device != null) {
                String deviceImg = getDeviceImageName(device);
                if (deviceImg != null) {
                    drawImage(gc, deviceImg, p, size);
                }
            }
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

    private String getDeviceImageName(CookingDevice device) {
        String deviceType = (device instanceof BoilingPot) ? "boiling_pot" : "frying_pan";
        Ingredient contents = device.getIngredient();

        if (contents == null) {
            // frying_pan_empty / boiling_pot_empty
            // Cek apakah frying_pan punya suffix _empty di file Anda.
            // Jika di list file adanya "frying_pan_empty", gunakan ini:
            return deviceType + "_empty";
        } else {
            String ingName = contents.getName().toLowerCase();
            String state = contents.getState().toString().toLowerCase(); // raw, cooked, burned

            if (device instanceof BoilingPot) {
                // boiling_pot_filled_rice_raw
                return "boiling_pot_filled_" + ingName + "_" + state;
            } else {
                // frying_pan_filled_raw (tanpa nama ingredient, sesuai list file Anda)
                return "frying_pan_filled_" + state;
            }
        }
    }

        private void drawImage(GraphicsContext gc, String name, Position p, double size) {
            Image img = SpriteManager.getItemImage(name);
            if (img != null) {
                gc.drawImage(img, p.x * size, p.y * size, size, size);
            }
        }
}
