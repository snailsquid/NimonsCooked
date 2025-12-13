package com.ark.nimonscooked.Renderer.Display.Entity;

import com.ark.nimonscooked.Item.ItemEntity;
import com.ark.nimonscooked.Item.Items.Ingredient;
import com.ark.nimonscooked.Renderer.GameRenderer;
import com.ark.nimonscooked.Renderer.SpriteManager;
import com.ark.nimonscooked.World.Entity;
import com.ark.nimonscooked.World.Position;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class IngredientDisplay extends EntityDisplay {
    public IngredientDisplay(ItemEntity e) {
        super(e);
    }

    @Override
    public void draw(GraphicsContext gc) {
        double size = GameRenderer.getTileSize();
        Position p = entity.getPosition();


        if (((ItemEntity)entity).getItem() instanceof Ingredient ingredient) {

            String name = ingredient.getName().toLowerCase().replace(" ", "_");
            String state = ingredient.getState().toString().toLowerCase(); // raw, chopped, cooked, burned

            String imageName = "item_" + name + "_" + state;

            var img = SpriteManager.getItemImage(imageName);

            if (img != null) {
                gc.drawImage(img, p.x * size, p.y * size, size, size);
            } else {
                gc.setFill(colorFromString(ingredient.getName()));
                gc.fillRect(p.x * size, p.y * size, size, size);
            }
        }
    }
    public static Color colorFromString(String input) {
        int hash = input.hashCode();

        // Use hash bits to get HSB values
        double hue = (hash & 0xFF) * 360.0 / 255.0;          // 0–360
        double saturation = 0.6 + (((hash >> 8) & 0xFF) / 255.0) * 0.4;  // 0.6–1.0
        double brightness = 0.5 + (((hash >> 16) & 0xFF) / 255.0) * 0.5; // 0.5–1.0

        return Color.hsb(hue, saturation, brightness);
    }
}
