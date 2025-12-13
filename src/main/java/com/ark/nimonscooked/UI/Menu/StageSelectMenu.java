package com.ark.nimonscooked.UI.Menu;

import com.ark.nimonscooked.Game.Level.LevelManager;
import com.ark.nimonscooked.NimonsCooked;

import com.ark.nimonscooked.Renderer.SpriteManager;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;
import javafx.scene.text.TextAlignment;

public class StageSelectMenu extends VBox {
    private final NimonsCooked app;
    private final LevelManager levelManager;

    public StageSelectMenu(NimonsCooked app) {
        this.app = app;
        this.levelManager = LevelManager.getInstance();

        this.setAlignment(Pos.CENTER);
        this.setPadding(new Insets(30));
        this.setStyle("-fx-background-color: #fce4b0;");

        showStageList();
    }

    private void showStageList() {
        this.getChildren().clear();

        Label title = new Label("Select Stage");
        title.setFont(Font.font("Verdana", FontWeight.BOLD, 40));
        title.setTextFill(Color.SADDLEBROWN);
        Image titleImage = SpriteManager.getUIImage("selectStage");
        ImageView titleImageView = new ImageView(titleImage);
        titleImageView.setFitWidth(200);
        titleImageView.setSmooth(false);
        titleImageView.setPreserveRatio(true);

        VBox levelListContainer = new VBox(15);
        levelListContainer.setAlignment(Pos.CENTER);
        levelListContainer.setPadding(new Insets(20));

        for (int i = 0; i < levelManager.getLevels().size(); i++) {
            LevelManager.LevelData data = levelManager.getLevels().get(i);
            Button levelBtn = createLevelButton(data, i);
            levelListContainer.getChildren().add(levelBtn);
        }

        ScrollPane scrollPane = new ScrollPane(levelListContainer);
        scrollPane.setFitToWidth(true);
        scrollPane.setPrefSize(400, 300);
        scrollPane.setStyle("-fx-background: transparent; -fx-background-color: transparent;");
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);

        Button btnBackMain = new Button();
        btnBackMain.setPrefWidth(200);
        btnBackMain.setPrefHeight(40);
        Image image = SpriteManager.getUIImage("back");
        ImageView imageView = new ImageView(image);
        btnBackMain.setGraphic(imageView);
        btnBackMain.setStyle("-fx-background-color: transparent;");
        btnBackMain.setOnMouseEntered(e -> btnBackMain.setStyle("-fx-scale-x: 1.1; -fx-scale-y:1.05;-fx-background-color: transparent; -fx-border-color: transparent"));
        btnBackMain.setOnMouseExited(e -> btnBackMain.setStyle("-fx-scale-x: 1.0; -fx-scale-y: 1.0;-fx-background-color: transparent; -fx-border-color: transparent"));
        btnBackMain.setOnAction(e -> app.showMainMenu());

        this.setSpacing(20);
        this.getChildren().addAll(titleImageView, scrollPane, btnBackMain);
    }

    private void showPreview(LevelManager.LevelData data, int index) {
        this.getChildren().clear();

        Label lvlName = new Label(data.name);
        lvlName.setFont(Font.font("Verdana", FontWeight.BOLD, 36));
        lvlName.setTextFill(Color.DARKORANGE);

        VBox infoBox = new VBox(15);
        infoBox.setAlignment(Pos.CENTER);
        infoBox.setStyle("-fx-background-color: white; -fx-background-radius: 15; -fx-border-color: orange; -fx-border-width: 3; -fx-border-radius: 12;");
        infoBox.setMaxWidth(500);
        infoBox.setPadding(new Insets(30));

        Label mapDesc = new Label(data.description);
        mapDesc.setFont(Font.font("Arial", FontPosture.ITALIC, 18));
        mapDesc.setTextAlignment(TextAlignment.CENTER);
        mapDesc.setWrapText(true);

        StackPane mapImagePlaceholder = new StackPane();
        mapImagePlaceholder.setPrefSize(300, 180);
        mapImagePlaceholder.setStyle("-fx-background-color: #ddd; -fx-border-color: black;");
        Label imgLabel = new Label("Map Preview:\n" + data.description);
        imgLabel.setTextAlignment(TextAlignment.CENTER);
        mapImagePlaceholder.getChildren().add(imgLabel);

        Label target = new Label("Target Score: " + data.targetScore);
        target.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        target.setTextFill(Color.CRIMSON);

        infoBox.getChildren().addAll(mapDesc, mapImagePlaceholder, target);

        HBox actionButtons = new HBox(20);
        actionButtons.setAlignment(Pos.CENTER);

        Button btnBack = new Button();
        Image image = SpriteManager.getUIImage("back");
        ImageView imageView = new ImageView(image);
        btnBack.setGraphic(imageView);
        btnBack.setPrefWidth(150);
        btnBack.setPrefHeight(50);
        btnBack.setOnAction(e -> showStageList());
        btnBack.setStyle("-fx-background-color: transparent;");
        btnBack.setOnMouseEntered(e -> btnBack.setStyle("-fx-scale-x: 1.1; -fx-scale-y:1.05;-fx-background-color: transparent; -fx-border-color: transparent"));
        btnBack.setOnMouseExited(e -> btnBack.setStyle("-fx-scale-x: 1.0; -fx-scale-y: 1.0;-fx-background-color: transparent; -fx-border-color: transparent"));

        Button btnStart = new Button();
        Image imageStart = SpriteManager.getUIImage("start");
        ImageView imageStartView = new ImageView(imageStart);
        btnStart.setGraphic(imageStartView);
        btnStart.setPrefWidth(150);
        btnStart.setPrefHeight(50);
        btnStart.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        btnStart.setStyle("-fx-background-color: transparent;");
        btnStart.setOnMouseEntered(e -> btnStart.setStyle("-fx-scale-x: 1.1; -fx-scale-y:1.05;-fx-background-color: transparent; -fx-border-color: transparent"));
        btnStart.setOnMouseExited(e -> btnStart.setStyle("-fx-scale-x: 1.0; -fx-scale-y: 1.0;-fx-background-color: transparent; -fx-border-color: transparent"));

        btnStart.setOnAction(e -> {
            System.out.println("Starting level: " + data.name);
            app.startGame(index);
        });

        actionButtons.getChildren().addAll(btnBack, btnStart);

        this.setSpacing(30);
        this.getChildren().addAll(lvlName, infoBox, actionButtons);
    }

    private Button createLevelButton(LevelManager.LevelData data, int index) {
        Button btn = new Button();
        btn.setPrefWidth(300);
        btn.setPrefHeight(60);
        btn.setFont(Font.font("Arial", FontWeight.BOLD, 18));

        if (data.isUnlocked) {
            btn.setText(data.name);
            if (data.isCleared) {
                btn.setStyle("-fx-background-color: #32cd32; -fx-text-fill: white; -fx-background-radius: 15;");
                btn.setText(data.name + " (Done)");
            } else {
                btn.setStyle("-fx-background-color: #ff8c00; -fx-text-fill: white; -fx-background-radius: 15;");
            }

            btn.setOnAction(e -> showPreview(data, index));
        }  else {
            btn.setText("Locked");
            btn.setDisable(true);
            btn.setStyle("-fx-background-color: #808080; -fx-text-fill: #d3d3d3; -fx-background-radius: 15;");
        }
        return btn;
    }

    public LevelManager getLevelManager() {
        return levelManager;
    }
}
