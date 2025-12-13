package com.ark.nimonscooked.Renderer.Display.Entity;

import com.ark.nimonscooked.Game.Order.Recipe;
import com.ark.nimonscooked.Game.Round.RoundManager;
import com.ark.nimonscooked.Item.ItemEntity;
import com.ark.nimonscooked.Item.Items.Ingredient;
import com.ark.nimonscooked.Item.Items.Utensil.*;
import com.ark.nimonscooked.Renderer.GameRenderer;
import com.ark.nimonscooked.Renderer.SpriteManager;
import com.ark.nimonscooked.World.Maps.Map;
import com.ark.nimonscooked.World.Position;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.image.Image;

public class ItemDisplay extends EntityDisplay {
    public ItemDisplay(ItemEntity item){
        super(item);
    }

    @Override
    public void draw(GraphicsContext gc) {
        double size = GameRenderer.getTileSize();
        Position p = entity.getPosition();
        String imageName = null;
        var item = ((ItemEntity)entity).getItem();

        if (item instanceof Plate plate) {
            if (!plate.isClean()) {
                imageName = "item_plate_dirty";
            }
            else if (plate.getCurrentDish() != null && !plate.getCurrentDish().isEmpty()) {
                imageName = "item_plate_filled";

                var currentWorld = RoundManager.getInstance().getActiveRound().getWorldManager().getCurrentWorld();
                if (currentWorld instanceof Map map) {
                    for (Recipe recipe : map.getAllowedRecipes()) {
                        if (recipe.hasSameIngredients(plate.getCurrentDish().getContents())) {
                            String rawName = recipe.getName().toLowerCase().replace(" ", "");
                            if (SpriteManager.getItemImage("item_" + rawName) != null) {
                                imageName = "item_" + rawName;
                            }
                            else if (rawName.contains("fishcucumber")) {
                                imageName = "item_fishcucumber";
                            }
                            break;
                        }
                    }
                }
            } else {
                imageName = "item_plate_empty";
            }
        }

        else if (item instanceof CookingDevice device) {
            imageName = getDeviceImageName(device);
        }

        else if (item instanceof Ingredient ingredient) {
            String name = ingredient.getName().toLowerCase().replace(" ", "_");
            String state = ingredient.getState().toString().toLowerCase();
            imageName = "item_" + name + "_" + state;
        }

        Image img = SpriteManager.getItemImage(imageName);
        if (img != null) {
            gc.drawImage(img, p.x * size, p.y * size, size, size);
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
}
