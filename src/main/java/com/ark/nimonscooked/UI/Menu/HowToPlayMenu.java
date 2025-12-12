package com.ark.nimonscooked.UI.Menu;

import com.ark.nimonscooked.NimonsCooked;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.TextAlignment;

public class HowToPlayMenu extends VBox {

    private static final String GUIDE_TEXT =
            "Controls:\n" +
                    "WASD : Move Chef\n" +
                    "J : Pick Up / Drop Item\n" +
                    "I : Switch Chef\n" +
                    "K : Use\n" +
                    "P : Pause Game\n\n" +
                    "Gameplay:\n" +
                    "1. Take ingredients from storage.\n" +
                    "2. Process them at stations (Cut, Cook).\n" +
                    "3. Assemble dishes on a plate.\n" +
                    "4. Serve at the Serving Counter!\n" +
                    "5. Don't forget to wash dirty plates!";

    public HowToPlayMenu(NimonsCooked app) {
        this.setAlignment(Pos.CENTER);
        this.setSpacing(15);
        this.setStyle("-fx-background-color: #add8e6;");

        Label title = new Label("How To Play");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 36));

        Label content = new Label(GUIDE_TEXT);
        content.setFont(Font.font("Arial", 16));
        content.setTextAlignment(TextAlignment.JUSTIFY);
        content.setTextFill(Color.DARKSLATEGRAY);

        Button btnBack = new Button("Back to Main Menu");
        btnBack.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        btnBack.setPrefWidth(200);
        btnBack.setOnAction(e -> app.showMainMenu());

        this.getChildren().addAll(title, content, btnBack);
    }
}
