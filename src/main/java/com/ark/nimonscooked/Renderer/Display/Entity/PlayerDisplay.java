package com.ark.nimonscooked.Renderer.Display.Entity;

import com.ark.Player.Player;
import com.ark.nimonscooked.Renderer.GameRenderer;
import com.ark.nimonscooked.Renderer.SpriteManager;
import com.ark.nimonscooked.World.Direction;
import com.ark.nimonscooked.World.Entity;
import com.ark.nimonscooked.Renderer.VectorTweener;
import com.ark.nimonscooked.World.Position;
import com.ark.nimonscooked.World.Vector;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

import java.util.HashMap;
import java.util.Map;

public class PlayerDisplay extends EntityDisplay {

    private static Map<Integer, VectorTweener> tweenPlayers = new HashMap<>();

    Player player;
    Vector renderPosition;
    public PlayerDisplay(Player e) {
        super(e);
        player = e;
        renderPosition = new Vector(player.getPrevPosition());
        VectorTweener newTween =new VectorTweener(renderPosition, player.getPosition(), 0.2f, VectorTweener.Ease.CUBIC_OUT) ;
        tweenPlayers.putIfAbsent(player.getId(), newTween);
        VectorTweener tween = tweenPlayers.get(player.getId());
        if(!tween.isLerping()){
            if(!tween.getTargetVector().equals(player.getPosition())){
                tweenPlayers.put(player.getId(), newTween);
            }
        }else{
            if(!tween.getTargetVector().equals(player.getPosition())){
                tween.endLerp();
                tweenPlayers.put(player.getId(), newTween);
            }
        }
    }

    @Override
    public void draw(GraphicsContext gc) {
        double size = GameRenderer.getTileSize();
        Vector p = tweenPlayers.get(player.getId()).getCurrentVector();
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
        } else
        {
            gc.setFill(Color.BLUE);
            gc.fillRect(p.x * size, p.y * size, size, size);
        }
    }
}
