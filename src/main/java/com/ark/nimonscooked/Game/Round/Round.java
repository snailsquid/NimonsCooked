package com.ark.nimonscooked.Game.Round;

import com.ark.Player.PlayerManager;
import com.ark.nimonscooked.Game.Order.OrderManager;
import com.ark.nimonscooked.Game.Score.ScoreManager;
import com.ark.nimonscooked.UI.HeldItemUI;
import com.ark.nimonscooked.UIElement;
import com.ark.nimonscooked.World.Maps.SushiMap;
import com.ark.nimonscooked.World.WorldManager;

import java.util.ArrayList;
import java.util.List;

public class Round {
    private PlayerManager playerManager;
    private WorldManager worldManager;
    private OrderManager orderManager;
    private ScoreManager scoreManager;
    private final int PLAYER_COUNT = 2;

    private List<UIElement> elements;

    public Round(){
        System.out.println("Initializing Round...");
        worldManager = new WorldManager(this);
        playerManager = new PlayerManager();
        orderManager = new OrderManager(this);
        scoreManager = new ScoreManager();
        elements = new ArrayList<>();

        elements.add(new HeldItemUI());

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
    public PlayerManager getPlayerManager() {return playerManager;}
    public ScoreManager getScoreManager(){return scoreManager;}

    public OrderManager getOrderManager() {
        return orderManager;
    }
}
