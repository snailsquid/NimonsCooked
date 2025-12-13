package com.ark.nimonscooked.UI;

import com.ark.nimonscooked.Game.Round.Round;
import com.ark.nimonscooked.NimonsCooked;
import com.ark.nimonscooked.Renderer.SpriteManager;
import com.ark.nimonscooked.UIElement;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.TextAlignment;

public class CountdownUI extends UIElement {
    Round round;
    public CountdownUI(Round round){
        this.round = round;
    }
    @Override
    public void render(GraphicsContext gc) {
        double width = 80;
        double height = width;
        Image image = SpriteManager.getUIImage("clock");
        gc.drawImage(image, 5, NimonsCooked.getHEIGHT()-10-height, width, height);
        gc.setFill(Color.BLACK);
        double fontSize = 25;
        gc.setFont(Font.font("Arial", FontWeight.BOLD, fontSize));
        gc.setTextAlign(TextAlignment.CENTER);
        gc.fillText(String.valueOf((int) round.getCountdown()), width/2+5, NimonsCooked.getHEIGHT()-height/2+2);
    }
}
