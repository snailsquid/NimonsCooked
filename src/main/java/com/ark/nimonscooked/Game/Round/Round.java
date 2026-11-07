package com.ark.nimonscooked.Game.Round;

import com.ark.Player.PlayerManager;
import com.ark.nimonscooked.Game.Manager;
import com.ark.nimonscooked.Game.Order.OrderManager;
import com.ark.nimonscooked.Game.Score.ScoreManager;
import com.ark.nimonscooked.NimonsCooked;
import com.ark.nimonscooked.UI.CountdownUI;
import com.ark.nimonscooked.UI.HeldItemUI;
import com.ark.nimonscooked.UI.ScoreUI;
import com.ark.nimonscooked.UIElement;
import com.ark.nimonscooked.Updatable;
import com.ark.nimonscooked.World.Maps.SushiMap;
import com.ark.nimonscooked.World.WorldManager;
import com.ark.nimonscooked.UI.CountdownUI;

import java.util.ArrayList;
import java.util.List;

public class Round implements Updatable {
    private PlayerManager playerManager;
    private WorldManager worldManager;
    private OrderManager orderManager;
    private ScoreManager scoreManager;
    private final int PLAYER_COUNT = 2;
    private final double initialTime;
    private double countdown;

    private List<UIElement> elements = new ArrayList<>();

    public Round(double time){
        System.out.println("Initializing Round...");
        worldManager = new WorldManager(this);
        playerManager = PlayerManager.getInstance();
        orderManager = new OrderManager(this);
        scoreManager = new ScoreManager(this);
        initialTime = time;
        countdown = time;
        elements = new ArrayList<>();

        elements.add(new HeldItemUI());
        elements.add(new CountdownUI(this));
        elements.add(new ScoreUI(scoreManager));

        NimonsCooked.registerUpdate(this);
    }
    public void begin(){
        System.out.println("Round Begin: Switching Map...");
        worldManager.switchMap(new SushiMap(worldManager));
    }

    public void end(){
        System.out.println("Round Ended.");
    }

    public List<UIElement> getUIElements(){
        return elements;
    }
    public void addUIElement(UIElement element){elements.add(element);}
    public void removeUIElement(UIElement element){elements.remove(element);}
    public WorldManager getWorldManager(){return worldManager;}
    public ScoreManager getScoreManager(){return scoreManager;}

    public OrderManager getOrderManager() {
        return orderManager;
    }

    @Override
    public void update(double dt) {
        countdown -= dt;
        if(countdown <= 0){
            NimonsCooked.getInstance().endGame();
        }
    }

    public double getCountdown(){
        return countdown;
    }
}
