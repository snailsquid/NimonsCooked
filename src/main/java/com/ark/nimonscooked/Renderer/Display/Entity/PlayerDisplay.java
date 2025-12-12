package com.ark.nimonscooked.Renderer.Display.Entity;

import com.ark.Player.Player;
import com.ark.nimonscooked.Renderer.GameRenderer;
import com.ark.nimonscooked.Renderer.SpriteManager;
import com.ark.nimonscooked.World.Entity;
import com.ark.nimonscooked.World.Position;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class PlayerDisplay extends EntityDisplay {

    public PlayerDisplay(Entity e) {
        super(e);
    }

    @Override
    public void draw(GraphicsContext gc) {
        double size = GameRenderer.getTileSize();
        Position p = entity.getPosition();
        String imageName = "chef_1";

        if (entity instanceof Player player) {
            if (player.getName().endsWith("1")) imageName = "chef_2";
        }

        var img = SpriteManager.getItemImage(imageName);

        if (img != null) {
            gc.drawImage(img, p.x * size, p.y * size, size, size);
        } else {
            gc.setFill(Color.BLUE);
            gc.fillRect(p.x * size, p.y * size, size, size);
        }
    }
}
