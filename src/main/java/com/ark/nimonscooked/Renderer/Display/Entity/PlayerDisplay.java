package com.ark.nimonscooked.Renderer.Display.Entity;

import com.ark.Player.Player;
import com.ark.nimonscooked.Renderer.GameRenderer;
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
        tweenPlayers.putIfAbsent(player.getId(), new VectorTweener(renderPosition, player.getPosition(), 0.1f, VectorTweener.Ease.CUBIC_OUT));
        VectorTweener tween = tweenPlayers.get(player.getId());
        if(!tween.isLerping()){
            if(!tween.getTargetVector().equals(player.getPosition())){
                tweenPlayers.put(player.getId(), new VectorTweener(renderPosition, player.getPosition(), 0.1f, VectorTweener.Ease.CUBIC_OUT));
            }
        }else{
            if(!tween.getTargetVector().equals(player.getPosition())){
                tween.endLerp();
                tweenPlayers.put(player.getId(), new VectorTweener(renderPosition, player.getPosition(), 0.1f, VectorTweener.Ease.CUBIC_OUT));
            }
        }
    }

    @Override
    public void draw(GraphicsContext gc) {
        double size = GameRenderer.getTileSize();
        Vector p = tweenPlayers.get(player.getId()).getCurrentVector();
        gc.setGlobalAlpha(1.0);
        if(entity.getName().equals("Joe0")){
            gc.setFill(Color.BLUE);
        }else {gc.setFill(Color.RED); };
        gc.fillRect(p.x*size, p.y*size, size, size);
    }
}
