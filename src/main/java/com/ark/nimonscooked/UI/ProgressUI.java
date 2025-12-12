package com.ark.nimonscooked.UI;

import com.ark.nimonscooked.NimonsCooked;
import com.ark.nimonscooked.Renderer.GameRenderer;
import com.ark.nimonscooked.UIElement;
import com.ark.nimonscooked.World.Entity;
import com.ark.nimonscooked.World.Position;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class ProgressUI extends UIElement {
    Progressable progressable;
    Entity entity;
    public ProgressUI(Progressable progressable, Entity entity){
        this.progressable = progressable;
        this.entity = entity;
    }
    double height = GameRenderer.getTileSize()/4;
    double size = GameRenderer.getTileSize();
    double p = 2;
    @Override
    public void render(GraphicsContext gc) {
        float progress = progressable.getProgress();
        Position position = entity.getPosition();

        gc.setGlobalAlpha(1.0);
        gc.setFill(Color.WHITE);
        gc.fillRect(position.x*size, position.y*size, size, height);

        gc.setFill(getColor(progress));
        gc.fillRect(position.x*size+p, position.y*size+p, Math.min(progress*size-2*p, size-2*p), height-2*p);
    }

    public Color getColor(float percentage){
        if(percentage < 0.1) return Color.GREEN;
        else if(percentage < 0.25) return Color.GREENYELLOW;
        else if(percentage < 0.5) return Color.YELLOW;
        else if(percentage < 0.75) return Color.ORANGE;
        else if(percentage < 1.0) return Color.ORANGERED;
        else if(percentage < 1.5) return Color.RED;
        else if(percentage < 1.8) return Color.DARKRED;
        else if(percentage < 2) return Color.BLACK;
        return Color.PURPLE;
    }

    public Progressable getProgressable(){
        return progressable;
    }
}
