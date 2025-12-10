package com.ark.nimonscooked.UI.Menu;

import com.ark.nimonscooked.Game.Level.LevelManager;
import com.ark.nimonscooked.NimonsCooked;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.effect.DropShadow;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;
import javafx.scene.text.TextAlignment;

public class StageSelectMenu extends VBox {
    private final NimonsCooked app;
    private final VBox previewPanel;
    private LevelManager.LevelData selectedLevel = null;

    public StageSelectMenu(NimonsCooked app) {
        this.app = app;
        LevelManager levelManager = LevelManager.getInstance();

        this.setSpacing(20);
        this.setAlignment(Pos.CENTER);
        this.setPadding(new Insets(30));
        this.setStyle("-fx-background-color: #fce4b0;");

        Label title = new Label("Select Stage");
        title.setFont(Font.font("Verdana", FontWeight.BOLD, 36));
        title.setTextFill(Color.SADDLEBROWN);

        HBox contentLayout = new HBox(30);
        contentLayout.setAlignment(Pos.CENTER);

        VBox levelList = new VBox(10);
        levelList.setAlignment(Pos.TOP_CENTER);

        for (int i = 0; i < levelManager.getLevels().size(); i++) {
            LevelManager.LevelData data = levelManager.getLevels().get(i);
            Button levelBtn = createLevelButton(data, i);
            levelList.getChildren().add(levelBtn);
        }

        ScrollPane scrollPane = new ScrollPane(levelList);
        scrollPane.setFitToWidth(true);
        scrollPane.setPrefSize(250, 300);
        scrollPane.setStyle("-fx-background: transparent; -fx-background-color: transparent;");

        previewPanel = new VBox(15);
        previewPanel.setPrefSize(300, 300);
        previewPanel.setStyle("-fx-background-color: white; -fx-background-radius: 15; -fx-border-color: orange; -fx-border-width: 3; -fx-border-radius: 12;");
        previewPanel.setPadding(new Insets(20));
        previewPanel.setEffect(new DropShadow(5, Color.GRAY));

        Label placeHolder = new Label("Select a stage to preview");
        placeHolder.setFont(Font.font("Arial", 16));
        previewPanel.getChildren().add(placeHolder);

        contentLayout.getChildren().addAll(scrollPane, previewPanel);

        Button btnBack = new Button("Back to Main Menu");
        btnBack.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        btnBack.setOnAction(e -> app.showMainMenu());

        this.getChildren().addAll(title, contentLayout, btnBack);
    }

    private Button createLevelButton(LevelManager.LevelData data, int index) {
        Button btn = new Button();
        btn.setPrefWidth(220);
        btn.setPrefHeight(50);
        btn.setFont(Font.font("Arial", FontWeight.BOLD, 14));

        if (data.isUnlocked) {
            btn.setText(data.name);
            if (data.isCleared) {
                btn.setStyle("-fx-background-color: #32cd32; -fx-text-fill: white;");
                btn.setText(data.name + " (Done)");
            } else {
                btn.setStyle("-fx-background-color: #ff8c00; -fx-text-fill: white;");
            }

            btn. setOnAction(e -> showPreview(data, index));
        } else {
            btn.setText("Locked");
            btn.setDisable(true);
            btn.setStyle("-fx-background-color: #808080; -fx-text-fill: #d3d3d3;");
        }

        return btn;
    }

    private void showPreview(LevelManager.LevelData data, int index) {
        selectedLevel = data;
        previewPanel.getChildren().clear();

        Label lvlName = new Label(data.name);
        lvlName.setFont(Font.font("Verdana", FontWeight.BOLD, 22));
        lvlName.setTextFill(Color.DARKORANGE);

        Label mapDesc = new Label(data.description);
        mapDesc.setFont(Font.font("Arial", FontPosture.ITALIC, 14));

        StackPane mapImagePlaceholder = new StackPane();
        mapImagePlaceholder.setPrefSize(200, 120);
        mapImagePlaceholder.setStyle("-fx-background-color: #ddd; -fx-border-color: black;");
        mapImagePlaceholder.getChildren().add(new Label("(Map Preview Image)"));

        Label target = new Label("Target Score: " + data.targetScore);
        target.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        target.setTextFill(Color.CRIMSON);

        Button btnStart = new Button("Start Game");
        btnStart.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        btnStart.setStyle("-fx-background-color: green; -fx-text-fill: white; -fx-background-radius: 20;");
        btnStart.setPrefWidth(150);
        btnStart.setOnAction(e -> {
            System.out.println("Starting level: " + data.name);
            app.startGame(index);
        });

        previewPanel.getChildren().addAll(lvlName, mapDesc, mapImagePlaceholder, target, btnStart);
    }

}
