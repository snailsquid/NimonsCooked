package com.ark.nimonscooked.UI;

import com.ark.nimonscooked.Game.Round.Round;
import com.ark.nimonscooked.NimonsCooked;
import com.ark.nimonscooked.UIElement;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class CountdownUI extends UIElement {
    Round round;
    public CountdownUI(Round round){
        this.round = round;
    }
    @Override
    public void render(GraphicsContext gc) {
        gc.setFill(Color.BLACK);
        gc.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        gc.fillText(String.valueOf((int) round.getCountdown()), 0+5, NimonsCooked.getHEIGHT()-20);
    }
}
