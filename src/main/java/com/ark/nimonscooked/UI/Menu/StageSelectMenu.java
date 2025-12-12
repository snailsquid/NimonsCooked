package com.ark.nimonscooked.UI.Menu;

import com.ark.nimonscooked.Game.Level.LevelManager;
import com.ark.nimonscooked.NimonsCooked;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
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

        Button btnBackMain = new Button("Back to Main Menu");
        btnBackMain.setPrefWidth(200);
        btnBackMain.setPrefHeight(40);
        btnBackMain.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        btnBackMain.setStyle("-fx-background-color: #A52A2A; -fx-text-fill: white; -fx-background-radius: 10;");
        btnBackMain.setOnAction(e -> app.showMainMenu());

        this.setSpacing(20);
        this.getChildren().addAll(title, scrollPane, btnBackMain);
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

        Button btnBack = new Button("Back");
        btnBack.setPrefWidth(150);
        btnBack.setPrefHeight(50);
        btnBack.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        btnBack.setOnAction(e -> showStageList());

        Button btnStart = new Button("Start Game");
        btnStart.setPrefWidth(150);
        btnStart.setPrefHeight(50);
        btnStart.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        btnStart.setStyle("-fx-background-color: #228B22; -fx-text-fill: white; -fx-background-radius: 10;");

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
