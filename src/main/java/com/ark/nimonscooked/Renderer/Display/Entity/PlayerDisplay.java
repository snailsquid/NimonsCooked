package com.ark.nimonscooked.Renderer.Display.Entity;

import com.ark.Player.Player;
import com.ark.nimonscooked.Renderer.GameRenderer;
import com.ark.nimonscooked.Renderer.SpriteManager;
import com.ark.nimonscooked.World.Direction;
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

        String imageName = "player1";

        if (entity instanceof Player player) {
            String baseName = player.getName().contains("2") ? "player2" : "player1";

            Direction dir = player.getDirection();
            String suffix = "";

            if (dir == Direction.Up) suffix = "_up";
            else if (dir == Direction.Down) suffix = "_down";
            else if (dir == Direction.Left) suffix = "_left";
            else if (dir == Direction.Right) suffix = "_right";

            imageName = baseName + suffix;

            if (SpriteManager.getItemImage(imageName) == null) {
                imageName = baseName;
            }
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
