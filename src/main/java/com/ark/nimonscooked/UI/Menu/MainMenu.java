package com.ark.nimonscooked.UI.Menu;

import com.ark.nimonscooked.NimonsCooked;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.effect.DropShadow;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class MainMenu extends VBox {
    private final NimonsCooked app;

    public MainMenu(NimonsCooked app) {
        this.app = app;

        this.setAlignment(Pos.CENTER);
        this.setSpacing(20);
        this.setStyle("-fx-background-color: #f0e68c");

        Label title = new Label("Nimons!");
        title.setFont(Font.font("Verdana", FontWeight.BOLD, 48));
        title.setTextFill(Color.ORANGERED);
        title.setEffect(new DropShadow(5, Color.BLACK));

        Button btnStart = createMenuButton("Start Game");
        btnStart.setOnAction(e -> app.goToStageSelect());

        Button btnHowTo = createMenuButton("How to Play");
        btnHowTo.setOnAction(e -> app.showHowToPlay());

        Button btnExit = createMenuButton("Exit");
        btnExit.setOnAction(e -> app.exitGame());

        this.getChildren().addAll(title, btnStart, btnHowTo, btnExit);
    }

    private Button createMenuButton(String text){
        Button btn = new Button(text);
        btn.setPrefWidth(200);
        btn.setPrefHeight(40);
        btn.setFont(Font.font("Arial", FontWeight.BOLD, 16));

        btn.setStyle("-fx-background-color: #ff8c00; -fx-text-fill: white; -fx-background-radius: 10;");

        btn.setOnMouseEntered(e -> btn.setStyle("-fx-background-color: #ff4500; -fx-text-fill: white; -fx-background-radius: 10;"));
        btn.setOnMouseExited(e -> btn.setStyle("-fx-background-color: #ff8c00; -fx-text-fill: white; -fx-background-radius: 10;"));

        return btn;
    }
}
