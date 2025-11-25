package com.ark.nimonscooked;

import com.ark.nimonscooked.Game.Round.RoundManager;
import com.ark.nimonscooked.Renderer.GameRenderer;
import com.ark.nimonscooked.Renderer.Renderer;
import com.ark.nimonscooked.Renderer.UIRenderer;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {
    private RoundManager roundManager;
    private GameRenderer gameRenderer;
    private UIRenderer uiRenderer;
    @Override
    public void start(Stage stage) throws IOException {
        Group root = new Group();

        Scene scene = new Scene(root, 320, 240);

        stage.setTitle("Hello!");
        stage.setScene(scene);
        stage.show();
    }
}
