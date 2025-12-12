package com.ark.nimonscooked.Renderer;

import com.ark.nimonscooked.Game.Round.Round;
import com.ark.nimonscooked.Game.Round.RoundManager;
import com.ark.nimonscooked.UI.OrderUI;
import com.ark.nimonscooked.UIElement;
import com.ark.nimonscooked.World.Camera;
import com.ark.nimonscooked.World.Entity;
import com.ark.nimonscooked.World.Position;
import com.ark.nimonscooked.World.World;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

import java.util.List;
import java.util.Set;

public class RenderManager {
    private final UIRenderer uiRenderer;
    private final GameRenderer gameRenderer;
    private Canvas canvas;
    public RenderManager(double width, double height){
        uiRenderer = new UIRenderer(width, height, new Position(0,0));
        gameRenderer = new GameRenderer(this, width, height, new Position(0,0));
        canvas = new Canvas();
        gameRenderer.setGraphicsContext(canvas.getGraphicsContext2D());
        uiRenderer.setGraphicsContext(canvas.getGraphicsContext2D());
    }

    public void renderGame(){
        gameRenderer.renderGame(Camera.getActiveCamera());
    }
    public void renderUI(Round round){
        OrderUI.resetPosition();

        List<UIElement> uis = round.getUIElements();
        for(UIElement ui: uis){
            uiRenderer.render(ui);
        }
    }
    public Canvas getCanvas(){
        return canvas;
    }

    public void render(){
        renderGame();
        renderUI(RoundManager.getInstance().getActiveRound());
    }

    public void addEntity(Entity entity){
        gameRenderer.addEntity(entity);
    }

    public UIRenderer getUiRenderer() {
        return uiRenderer;
    }
}
