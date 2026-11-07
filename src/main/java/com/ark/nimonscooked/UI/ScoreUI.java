package com.ark.nimonscooked.UI;

import com.ark.nimonscooked.Game.Score.ScoreManager;
import com.ark.nimonscooked.NimonsCooked;
import com.ark.nimonscooked.UIElement;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.TextAlignment;

public class ScoreUI extends UIElement {
    ScoreManager scoreManager;
    public ScoreUI(ScoreManager scoreManager){
        this.scoreManager = scoreManager;
    }
    static int lastScore = 0;
    float lastTime = 0;
    float countdown = 2;
    @Override
    public void render(GraphicsContext gc) {
        int currentScore = scoreManager.getCurrentScore();
        float currentTime = System.currentTimeMillis();
        if(lastScore < currentScore)
            gc.setFill(Color.LIMEGREEN);
        else if(lastScore > currentScore)
            gc.setFill(Color.RED);
        else
            gc.setFill(Color.BLACK);

        gc.setFont(Font.font("Arial", FontWeight.BOLD, 30));
        gc.setTextAlign(TextAlignment.CENTER);
        gc.fillText("SCORE: "+currentScore, NimonsCooked.getWIDTH()/2, NimonsCooked.getHEIGHT()-20);
        gc.fillRect(0,0,20,20);

        if(countdown<=0){
            lastScore = currentScore;
            countdown = 2;
        }
        lastTime = currentTime;
    }
}
