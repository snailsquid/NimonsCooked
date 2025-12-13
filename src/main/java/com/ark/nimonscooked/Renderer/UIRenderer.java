package com.ark.nimonscooked.Renderer;

import com.ark.Player.Player;
import com.ark.Player.PlayerManager;
import com.ark.nimonscooked.Item.Item;
import com.ark.nimonscooked.Item.Slot;
import com.ark.nimonscooked.UI.CountdownUI;
import com.ark.nimonscooked.UI.HeldItemUI;
import com.ark.nimonscooked.UI.OrderUI;
import com.ark.nimonscooked.UI.ProgressUI;
import com.ark.nimonscooked.UIElement;
import com.ark.nimonscooked.World.Position;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;

public class UIRenderer extends Renderer<UIElement> {

    private GraphicsContext gc;
    private final double ICON_SIZE = 64;
    private final double PADDING = 20;

    public UIRenderer(double width, double height, Position position) {
        super(width, height, position);
    }

    public void setGraphicsContext(GraphicsContext gc){
        this.gc = gc;
    }

    @Override
    public void render(UIElement e) {
        if (gc == null) return;

        if (e instanceof HeldItemUI) {
            renderHeldItem();
        } else if(e instanceof OrderUI orderUI){
            e.render(gc);
        } else if(e instanceof ProgressUI progressUI){
            if(progressUI.getProgressable().getProgress()!=0.0){
                e.render(gc);
            }
        } else {
            e.render(gc);
        }
    }

    private void renderHeldItem() {
        Player activePlayer = PlayerManager.getInstance().getActivePlayer();

        if (activePlayer == null) return;

        Slot<Item> slot = activePlayer.getInventory().getSlot();

        double xPos = this.width - ICON_SIZE - PADDING;
        double yPos = this.height - ICON_SIZE - PADDING;

        gc.setGlobalAlpha(0.5);
        gc.setFill(Color.GRAY);
        gc.fillRect(xPos, yPos, ICON_SIZE, ICON_SIZE);
        gc.setGlobalAlpha(1.0);
        gc.setStroke(Color.WHITE);
        gc.setLineWidth(2);
        gc.strokeRect(xPos, yPos, ICON_SIZE, ICON_SIZE);

        if (!slot.isEmpty()) {
            Item item = slot.peek();
            String itemName = item.getName();

            Image itemImage = SpriteManager.getItemImage(itemName);

            if (itemImage != null) {
                gc.drawImage(itemImage, xPos, yPos, ICON_SIZE, ICON_SIZE);
            } else {
                gc.setFill(Color.WHITE);
                gc.setFont(new Font("Arial", 14));
                gc.fillText(itemName, xPos + 5, yPos + ICON_SIZE / 2);
            }
        }
    }
}
