package com.ark.nimonscooked;

import Input.InputManager;
import com.ark.nimonscooked.Game.Round.Round;
import com.ark.nimonscooked.Game.Round.RoundManager;
import com.ark.nimonscooked.Renderer.RenderManager;
import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

import javax.annotation.processing.ProcessingEnvironment;
import java.io.IOException;

import static javafx.scene.paint.Color.BLUE;

public class NimonsCooked extends Application {
    private static RenderManager renderManager;
    private RoundManager roundManager;
    private InputManager inputManager;
    @Override
    public void start(Stage stage) throws IOException {
        renderManager = new RenderManager();
        roundManager = new RoundManager();
        roundManager.beginRound(new Round());

        StackPane root = new StackPane();
        Canvas canvas = renderManager.getCanvas();


        root.getChildren().add(canvas);
        canvas.widthProperty().bind(root.widthProperty());
        canvas.heightProperty().bind(root.heightProperty());
        Scene scene = new Scene(root, 320, 240);

        stage.setTitle("Nimons!");
        stage.setScene(scene);
        stage.show();

        inputManager = new InputManager();
        inputManager.setupControls(scene);

        startGameLoop();
    }

    private void startGameLoop(){
        AnimationTimer timer = new AnimationTimer() {
            private long lastUpdate = 0;
            @Override
            public void handle(long now) {
                if(lastUpdate == 0){
                    lastUpdate = now;
                    return;
                }

                double deltaTime = (now - lastUpdate) / 1_000_000_000.0;
                lastUpdate = now;
                update(deltaTime);
                render();
            }
        };
        timer.start();
    }

    private void update(double dt){
    }

    private void render(){
        renderManager.render();
    }

    public static RenderManager getRenderManager(){
        return renderManager;
    }
}
