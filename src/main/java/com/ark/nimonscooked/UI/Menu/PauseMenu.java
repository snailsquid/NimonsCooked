package com.ark.nimonscooked.UI.Menu;

import com.ark.nimonscooked.NimonsCooked;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class PauseMenu extends VBox {

    public PauseMenu(NimonsCooked app) {
        this.setAlignment(Pos.CENTER);
        this.setSpacing(20);
        this.setStyle("-fx-background-color: rgba(0, 0, 0, 0.7);");

        Label title = new Label("PAUSED");
        title.setFont(Font.font("Verdana", FontWeight.BOLD, 40));
        title.setTextFill(Color.WHITE);

        Button btnResume = createButton("Continue");
        btnResume.setOnAction(e -> app.resumeGame());

        Button btnRetry = createButton("Retry");
        btnRetry.setOnAction(e -> app.retryGame());

        Button btnMenu = createButton("Back to Menu");
        btnMenu.setOnAction(e -> app.showMainMenu());

        this.getChildren().addAll(title, btnResume, btnRetry, btnMenu);
    }

    private Button createButton(String text) {
        Button btn = new Button(text);
        btn.setPrefWidth(200);
        btn.setFont(Font.font("Arial", 16));
        btn.setStyle("-fx-background-color: white; -fx-text-fill: black;");
        return btn;
    }
}