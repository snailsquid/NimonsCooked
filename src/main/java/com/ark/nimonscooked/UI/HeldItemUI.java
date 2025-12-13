package com.ark.nimonscooked.UI;

import com.ark.Player.Player;
import com.ark.Player.PlayerManager;
import com.ark.nimonscooked.Item.Item;
import com.ark.nimonscooked.Item.Items.Ingredient;
import com.ark.nimonscooked.Item.Items.Utensil.BoilingPot;
import com.ark.nimonscooked.Item.Items.Utensil.CookingDevice;
import com.ark.nimonscooked.Item.Items.Utensil.FryingPan;
import com.ark.nimonscooked.Item.Items.Utensil.Plate;
import com.ark.nimonscooked.Item.Slot;
import com.ark.nimonscooked.NimonsCooked;
import com.ark.nimonscooked.Renderer.SpriteManager;
import com.ark.nimonscooked.UIElement;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class HeldItemUI extends UIElement {

    private final double BOX_SIZE = 80; // Ukuran kotak UI
    private final double PADDING = 20;  // Jarak dari pinggir layar

    @Override
    public void render(GraphicsContext gc) {
        Player activePlayer = PlayerManager.getInstance().getActivePlayer();
        if (activePlayer == null) return;

        double canvasWidth = gc.getCanvas().getWidth();
        double canvasHeight = gc.getCanvas().getHeight();

        double x = canvasWidth - BOX_SIZE - PADDING;
        double y = canvasHeight - BOX_SIZE - PADDING;


        gc.save();

        gc.setGlobalAlpha(0.7);
        gc.setFill(Color.BLACK);
        gc.fillRoundRect(x, y, BOX_SIZE, BOX_SIZE, 15, 15); // Kotak dengan sudut melengkung

        gc.setGlobalAlpha(1.0);
        gc.setStroke(Color.WHITE);
        gc.setLineWidth(3);
        gc.strokeRoundRect(x, y, BOX_SIZE, BOX_SIZE, 15, 15);

        Slot<Item> slot = activePlayer.getInventory().getSlot();
        if (!slot.isEmpty()) {
            Item item = slot.peek();

            String imageName = getImageNameForItem(item);
            Image img = SpriteManager.getItemImage(imageName);

            if (img != null) {
                double imgSize = BOX_SIZE - 20; // Margin dalam 10px
                gc.drawImage(img, x + 10, y + 10, imgSize, imgSize);
            } else {
                gc.setFill(Color.WHITE);
                gc.setFont(Font.font("Arial", FontWeight.BOLD, 12));
                gc.fillText(item.getName(), x + 5, y + BOX_SIZE / 2);
            }
        } else {
        }

        gc.restore();
    }

    private String getImageNameForItem(Item item) {
        if (item instanceof Plate plate) {
            if (!plate.isClean()) return "item_plate_dirty";
            if (plate.getCurrentDish() != null && !plate.getCurrentDish().isEmpty()) {
                return "item_plate_filled";
            }
            return "item_plate_empty";
        }
        else if (item instanceof CookingDevice device) {
            Ingredient contents = device.getIngredient();
            String state = (contents != null) ? contents.getState().toString().toLowerCase() : "empty";

            if (device instanceof BoilingPot) {
                if (contents == null) return "item_pot_empty";
                return "item_pot_filled_" + state;
            } else if (device instanceof FryingPan) {
                if (contents == null) return "item_pan_empty";
                return "pan_filled_" + state;
            }
        }
        else if (item instanceof Ingredient ingredient) {
            String name = ingredient.getName().toLowerCase().replace(" ", "_");
            String state = ingredient.getState().toString().toLowerCase();
            return "item_" + name + "_" + state;
        }
        return null;
    }
}