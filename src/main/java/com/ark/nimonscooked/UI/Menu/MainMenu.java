package com.ark.nimonscooked.UI.Menu;

import com.ark.nimonscooked.NimonsCooked;
import com.ark.nimonscooked.Renderer.RenderManager;
import com.ark.nimonscooked.Renderer.SpriteManager;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class MainMenu extends VBox {
    private final NimonsCooked app;

    public MainMenu(NimonsCooked app) {
        this.app = app;

        VBox vbox = new VBox();
        vbox.setAlignment(Pos.CENTER);
        vbox.setSpacing(20);
        this.setStyle("-fx-background-color: #f0e68c");
        this.setAlignment(Pos.CENTER);
        this.setSpacing(-350);

        HBox anchorPane = new HBox();
        Image titleImage = SpriteManager.getUIImage("titleImage");
        ImageView titleImageView = new ImageView(titleImage);
        titleImageView.setFitWidth(350);
        titleImageView.setFitHeight(350);
        titleImageView.setSmooth(false);
        anchorPane.setAlignment(Pos.CENTER);
        anchorPane.setStyle("-fx-translate-x: -150");
        anchorPane.getChildren().add(titleImageView);

        Image image = SpriteManager.getUIImage("titleText");
        ImageView titleText = new ImageView(image);

        Button btnStart = createMenuButton("playButton");
        btnStart.setOnAction(e -> app.goToStageSelect());

        Button btnHowTo = createMenuButton("howTo");
        btnHowTo.setOnAction(e -> app.showHowToPlay());

        Button btnExit = createMenuButton("quit");
        btnExit.setOnAction(e -> app.exitGame());

        vbox.getChildren().addAll(titleText, btnStart, btnHowTo, btnExit);
        this.getChildren().addAll(anchorPane, vbox);
    }

    private Button createMenuButton(String text){
        Button btn = new Button();
        btn.setPrefWidth(200);
        btn.setPrefHeight(40);
        Image image = SpriteManager.getUIImage(text);
        ImageView imageView = new ImageView(image);
        btn.setGraphic(imageView);
        btn.setStyle("-fx-background-color: transparent; -fx-border-color: transparent");

        btn.setOnMouseEntered(e -> btn.setStyle("-fx-scale-x: 1.1; -fx-scale-y:1.05;-fx-background-color: transparent; -fx-border-color: transparent"));
        btn.setOnMouseExited(e -> btn.setStyle("-fx-scale-x: 1.0; -fx-scale-y: 1.0;-fx-background-color: transparent; -fx-border-color: transparent"));

        return btn;
    }
}
