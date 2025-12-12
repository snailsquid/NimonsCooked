package com.ark.nimonscooked.Renderer.Display.Entity;

import com.ark.nimonscooked.Item.ItemEntity;
import com.ark.nimonscooked.Renderer.Display.Display;
import com.ark.nimonscooked.Renderer.GameRenderer;
import com.ark.nimonscooked.World.Position;
import com.ark.nimonscooked.Item.Items.Ingredient;
import com.ark.nimonscooked.Item.Items.Utensil.*;
import com.ark.nimonscooked.Renderer.SpriteManager;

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
            if (plate.getCurrentDish() != null && !plate.getCurrentDish().isEmpty()) {
                // Default image
                imageName = "plate_filled";

                // Cek apakah isi piring cocok dengan salah satu resep di Map saat ini
                // untuk menampilkan gambar spesifik (misal: kappa_maki)
                var currentWorld = RoundManager.getActiveRound().getWorldManager().getCurrentWorld();
                if (currentWorld instanceof Map map) {
                    for (Recipe recipe : map.getAllowedRecipes()) {
                        // Gunakan method hasSameIngredients dari Recipe.java
                        if (recipe.hasSameIngredients(plate.getCurrentDish().getContents())) {
                            // Convert nama resep ke format file: "Kappa Maki" -> "kappa_maki"
                            String recipeImgName = recipe.getName().toLowerCase().replace(" ", "_");

                            // Cek apakah gambar ada di SpriteManager
                            if (SpriteManager.getItemImage(recipeImgName) != null) {
                                imageName = recipeImgName;
                            }
                            break;
                        }
                    }
                }
            } else {
                imageName = "plate_empty";
            }
        }

        else if (item instanceof CookingDevice device) {
            String deviceType = "";
            if (device instanceof BoilingPot) deviceType = "boiling_pot";
            else if (device instanceof FryingPan) deviceType = "frying_pan";


            Ingredient contents = device.getIngredient();
            if (contents == null) {
                imageName = deviceType + "_empty";
            } else {
                String ingName = contents.getName().toLowerCase();
                String state = contents.getState().toString().toLowerCase();

                if (device instanceof BoilingPot) {
                    imageName = "boiling_pot_filled_" + ingName + "_" + state;
                } else {
                    imageName = "frying_pan_filled_" + state;
                }
            }
        }
        else if (item instanceof Ingredient) {
        }

        Image img = SpriteManager.getItemImage(imageName);
        if (img != null) {
            gc.drawImage(img, p.x * size, p.y * size, size, size);
        } else {
        }
    }
}
