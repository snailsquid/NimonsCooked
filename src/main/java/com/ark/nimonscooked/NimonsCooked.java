package com.ark.nimonscooked;

import Input.InputManager;

import com.ark.nimonscooked.Game.Order.OrderManager;
import com.ark.nimonscooked.Game.Round.Round;
import com.ark.nimonscooked.Game.Round.RoundManager;
import com.ark.nimonscooked.Renderer.RenderManager;
import com.ark.nimonscooked.UI.Menu.HowToPlayMenu;
import com.ark.nimonscooked.UI.Menu.MainMenu;
import com.ark.nimonscooked.UI.Menu.StageSelectMenu;
import com.ark.nimonscooked.UI.Menu.ResultMenu;
import com.ark.nimonscooked.Game.Level.LevelManager;
import com.ark.nimonscooked.UI.Menu.PauseMenu;
import com.ark.Player.PlayerManager;

import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.layout.Pane;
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
    public NimonsCooked(){
        if(instance!=null)
            instance = this;
    }
    private static RenderManager renderManager;
    private static RoundManager roundManager;
    private InputManager inputManager;
    private static double WIDTH = 800, HEIGHT = 500;
    private static List<Updatable> updateList = new CopyOnWriteArrayList<>();
    private static List<Startable> startList = new ArrayList<>();

    public static double getWIDTH() {
        return WIDTH;
    }

    public static double getHEIGHT() {
        return HEIGHT;
    }

    private static NimonsCooked instance;
    public static NimonsCooked getInstance(){
        if(instance == null){
            instance = new NimonsCooked();
        }
        return instance;
    }

    private static Stage primaryStage;
    private static Scene scene;
    private static StackPane root;

    private AnimationTimer timer;
    private int currentLevelIndex = 0;
    private boolean isPaused = false;
    private PauseMenu pauseMenu;

    @Override
    public void start(Stage stage) throws IOException {
        primaryStage = stage;
        root = new StackPane();
        scene = new Scene(root, WIDTH, HEIGHT);

        stage.setTitle("Nimons!");
        stage.setScene(scene);
        stage.show();

        showMainMenu();
    }

    public void showMainMenu() {
        stopGameLoop();
        cleanup();
        MainMenu mainMenu = new MainMenu (this);
        setRoot(mainMenu);
    }

    public void showHowToPlay() {
        HowToPlayMenu helpMenu = new HowToPlayMenu(this);
        setRoot(helpMenu);
    }

    public void goToStageSelect() {
        StageSelectMenu selectMenu = new StageSelectMenu(this);
        setRoot(selectMenu);
    }

    public void startGame(int levelIndex) {
        this.currentLevelIndex = levelIndex;
        System.out.println("Starting Level Index: " + levelIndex);
        startGame();
    }

    final static float DEFAULT_TIME = 300;
    public void startGame() {
        stopGameLoop();

        cleanup();

        root.getChildren().clear();

        renderManager = new RenderManager(WIDTH, HEIGHT);
        roundManager = RoundManager.getInstance();

        Round round = new Round(DEFAULT_TIME);
        roundManager.beginRound(round);

        inputManager = new InputManager(this);
        inputManager.setupControls(scene);

        Canvas canvas = renderManager.getCanvas();
        canvas.setWidth(WIDTH);
        canvas.setHeight(HEIGHT);

        canvas.setFocusTraversable(true);
        setRoot(new StackPane(canvas));

        startGameLoop();
    }

    private void cleanup() {
        updateList.clear();
        startList.clear();
        isPaused = false;
        pauseMenu = null;

        if (PlayerManager.getInstance() != null) {
            PlayerManager.getInstance().reset();
        }
    }

    private void startGameLoop(){
        if(timer != null) timer.stop();

        timer = new AnimationTimer() {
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

    private void stopGameLoop() {
        if(timer != null) {
            timer.stop();
        }
    }

    private void setRoot(Pane pane) {
        root.getChildren().clear();
        root.getChildren().add(pane);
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

    public void exitGame() {
        primaryStage.close();;
        System.exit(0);
    }

    public void retryGame() {
        startGame(currentLevelIndex);
    }

    public void showStageSelect() {
        stopGameLoop();
        cleanup();
        StageSelectMenu selectMenu = new StageSelectMenu(this);
        setRoot(selectMenu);
    }

    public void endGame(){
        if(RoundManager.getInstance().getActiveRound().getScoreManager().getCurrentScore()>=LevelManager.getInstance().getLevelFromID(currentLevelIndex).targetScore){
            finishGame(true);
        }else finishGame(false);
    }

    public void finishGame(boolean isWin) {
        int score = RoundManager.getInstance().getActiveRound().getScoreManager().getCurrentScore();
        OrderManager orderManager = RoundManager.getInstance().getActiveRound().getOrderManager();
        int failed = orderManager.getFailCount();
        int passed = orderManager.getSuccessCount();
        stopGameLoop();
        if (isWin) {
            LevelManager.getInstance().completeLevel(currentLevelIndex);
        }

        cleanup();
        int targetScore = LevelManager.getInstance().getLevel(currentLevelIndex).targetScore;;
        ResultMenu resultScreen = new ResultMenu(this, score, targetScore, passed, failed, isWin);
        setRoot(resultScreen);
    }

    public void togglePause() {
        if (isPaused) {
            resumeGame();
        } else {
            pauseGame();
        }
    }

    public void pauseGame() {
        if (!isPaused) {
            isPaused = true;
            stopGameLoop();

            pauseMenu = new PauseMenu(this);
            root.getChildren().add(pauseMenu);
        }
    }

    public boolean isGamePaused() {
        return isPaused;
    }

    public void resumeGame() {
        if (isPaused) {
            isPaused = false;
            root.getChildren().remove(pauseMenu);
            pauseMenu = null;

            timer.start();
        }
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
