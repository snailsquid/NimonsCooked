package com.ark.nimonscooked.Renderer.Display.Entity;

import com.ark.nimonscooked.Renderer.GameRenderer;
import com.ark.nimonscooked.Renderer.SpriteManager;
import com.ark.nimonscooked.World.Entity;
import com.ark.nimonscooked.World.Position;
import com.ark.nimonscooked.World.Station.*;
import com.ark.nimonscooked.Item.Item;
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
            imageName = "block_assembly";
        }

        else if (entity instanceof CuttingStation cs) {
            drawImage(gc, "block_cutting", p, size);

            if (cs.hasItem()) {
                Item item = cs.peek();
                if (item instanceof Ingredient ingredient) {
                    String name = ingredient.getName().toLowerCase().replace(" ", "_");
                    String state = ingredient.getState().toString().toLowerCase();
                    String itemImg = "item_" + name + "_" + state;
                    drawImage(gc, itemImg, p, size);
                }
            }
            return;

        } else if (entity instanceof ServingCounter) {
            imageName = "block_serving";
        } else if (entity instanceof TrashStation) {
            imageName = "block_trash";
        } else if (entity instanceof WashingStation ws) {

            int dirty = ws.getDirtyPlateCount();
            int clean = ws.getCleanPlateCount();

            if (dirty > 0 && clean > 0) {
                imageName = "block_washing_filled_cleandirty";
            } else if (dirty > 0) {
                imageName = "block_washing_filled_dirty";
            } else if (clean > 0) {
                imageName = "block_washing_filled";
            } else {
                imageName = "block_washing_empty";
            }

        } else if (entity instanceof IngredientStorage storage) {
            String ingName = storage.getIngredientName().toLowerCase().replace(" ", "_");
            String storageImg = "storage_ingredient_" + ingName;

            if (SpriteManager.getItemImage(storageImg) != null) {
                imageName = storageImg;
            } else {
                imageName = "block_assembly";
            }
        } else if (entity instanceof PlateStorage) {
            imageName = "storage_plate";
        } else if (entity instanceof CookingStation cs) {
            CookingDevice device = cs.getPlacedDevice();
            imageName = (device != null) ? "block_cooking_on" : "block_cooking_off";

            drawImage(gc, imageName, p, size);

            if (device != null) {
                String deviceImg = getDeviceImageName(device);
                if (deviceImg != null) drawImage(gc, deviceImg, p, size);
            }
            return;
        }

        if (imageName != null) {
            drawImage(gc, imageName, p, size);
        } else {
            gc.setFill(Color.BROWN);
            gc.fillRect(p.x * size, p.y * size, size, size);
        }
    }

    private String getDeviceImageName(CookingDevice device) {
        Ingredient contents = device.getIngredient();
        String state = (contents != null) ? contents.getState().toString().toLowerCase() : "empty";

        if (device instanceof BoilingPot) {
            if (contents == null) return "item_pot_empty";
            return "item_pot_filled_" + state;

        } else if (device instanceof FryingPan) {
            if (contents == null) return "item_pan_empty";
            return "pan_filled_" + state;
        }
        return null;
    }

        private void drawImage(GraphicsContext gc, String name, Position p, double size) {
            Image img = SpriteManager.getItemImage(name);
            if (img != null) {
                gc.drawImage(img, p.x * size, p.y * size, size, size);
            }
        }
}
