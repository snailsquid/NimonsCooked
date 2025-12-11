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
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

import static javafx.scene.paint.Color.BLUE;

public class NimonsCooked extends Application {
    private static RenderManager renderManager;
    private static RoundManager roundManager;
    private InputManager inputManager;
    private static double WIDTH = 640, HEIGHT = 480;
    private static List<Updatable> updateList = new CopyOnWriteArrayList<>();
    private static List<Startable> startList = new ArrayList<>();

    @Override
    public void start(Stage stage) throws IOException {
        StackPane root = new StackPane();
        renderManager = new RenderManager(WIDTH, HEIGHT);
        roundManager = new RoundManager();

        Round round = new Round();
        roundManager.beginRound(round);

        Canvas canvas = renderManager.getCanvas();


        root.getChildren().add(canvas);
        canvas.widthProperty().bind(root.widthProperty());
        canvas.heightProperty().bind(root.heightProperty());
        Scene scene = new Scene(root, WIDTH, HEIGHT);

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
        for(Startable startable : startList){
            startable.start();
        }
        timer.start();
    }

    private void update(double dt){
        for(Updatable u : updateList){
            u.update(dt);
        }
    }

    private void render(){
        renderManager.render();
    }

    public static RenderManager getRenderManager(){
        return renderManager;
    }

    public static void registerUpdate(Updatable updatable){
        updateList.add(updatable);
    }

    public static void unregisterUpdate(Updatable updatable){
        updateList.remove(updatable);
    }

    public static void registerStart(Startable startable){
        startList.add(startable);
    }

    public static RoundManager getRoundManager(){
        return roundManager;
    }
}
