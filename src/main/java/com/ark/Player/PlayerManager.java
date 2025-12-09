package com.ark.Player;

import com.ark.nimonscooked.World.Direction;
import com.ark.nimonscooked.World.Position;
import com.ark.nimonscooked.World.World;

import java.util.ArrayList;
import java.util.List;

public class PlayerManager {
    static private int activePlayerId;
    private static List<Player> players = new ArrayList<>();
    private static PlayerManager instance;

    public PlayerManager(int amount){
        instance = this;
        System.out.println(amount);
        for(int i = 0; i<amount; i++){
            String name = "Joe"+i;
            System.out.println("Spawning "+name);
            players.add(new Player(name, new Position(0,i+1), Direction.Left));
        }
        activePlayerId = 0;
    }

    public static PlayerManager getInstance() {return instance;}
    public List<Player> getPlayers(){return players;}
    static public Player getActivePlayer(){
        return players.get(activePlayerId);
    }
    public static void setActivePlayer(int p){
        activePlayerId = p;
    }
    public static void switchPlayer(){
        if(activePlayerId == players.size()-1){
            activePlayerId = 0;
        }else activePlayerId += 1;
    }
}
