package com.ark.nimonscooked.UI.Menu;

import com.ark.nimonscooked.NimonsCooked;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.effect.DropShadow;

public class ResultMenu extends VBox {

    public ResultMenu(NimonsCooked app, int score, int targetScore, int successOrders, int failedOrders, boolean isWin) {
        this.setAlignment(Pos.CENTER);
        this.setSpacing(20);
        this.setStyle("-fx-background-color: rgba(0, 0, 0, 0.85);");

        Label statusLabel = new Label(isWin ? "STAGE CLEARED!" : "STAGE FAILED");
        statusLabel.setFont(Font.font("Verdana", FontWeight.BOLD, 48));
        statusLabel.setTextFill(isWin ? Color.LIMEGREEN : Color.RED);
        statusLabel.setEffect(new DropShadow(10, Color.BLACK));

        String statsText = String.format(
                "Score: %d / %d\nSuccessful Orders: %d\nFailed Orders: %d",
                score, targetScore, successOrders, failedOrders
        );
        Label statsLabel = new Label(statsText);
        statsLabel.setFont(Font.font("Arial", FontWeight.BOLD, 20));
        statsLabel.setTextFill(Color.WHITE);
        statsLabel.setAlignment(Pos.CENTER);

        VBox buttonsBox = new VBox(15);
        buttonsBox.setAlignment(Pos.CENTER);

        if (isWin) {
            Button btnMenu = createButton("Back to Menu", Color.ORANGE);
            btnMenu.setOnAction(e -> app.showStageSelect());
            buttonsBox.getChildren().add(btnMenu);
        } else {
            Button btnRetry = createButton("Retry", Color.GREEN);
            btnRetry.setOnAction(e -> app.retryGame());

            Button btnMenu = createButton("Back to Menu", Color.GRAY);
            btnMenu.setOnAction(e -> app.showMainMenu());

            buttonsBox.getChildren().addAll(btnRetry, btnMenu);
        }

        this.getChildren().addAll(statusLabel, statsLabel, buttonsBox);
    }

    private Button createButton(String text, Color baseColor) {
        Button btn = new Button(text);
        btn.setPrefWidth(200);
        btn.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        String colorHex = toHexString(baseColor);
        btn.setStyle("-fx-background-color: " + colorHex + "; -fx-text-fill: white; -fx-background-radius: 10;");
        return btn;
    }

    private String toHexString(Color c) {
        return String.format("#%02X%02X%02X",
                (int)(c.getRed() * 255),
                (int)(c.getGreen() * 255),
                (int)(c.getBlue() * 255));
    }
}
