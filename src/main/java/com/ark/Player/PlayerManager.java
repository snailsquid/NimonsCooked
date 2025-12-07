package com.ark.Player;

import com.ark.nimonscooked.World.Direction;
import com.ark.nimonscooked.World.Position;
import com.ark.nimonscooked.World.World;

import java.util.ArrayList;
import java.util.List;

public class PlayerManager {
    static private Player activePlayer;
    private List<Player> players = new ArrayList<>();

    public PlayerManager(int amount){
        System.out.println(amount);
        for(int i = 0; i<amount; i++){
            String name = "Joe"+i;
            System.out.println("Spawning "+name);
            players.add(new Player(name, new Position(0,i+1), Direction.Left));
        }
        activePlayer = players.getFirst();
    }

    public List<Player> getPlayers(){return players;}
    static public Player getActivePlayer(){
        return activePlayer;
    }
}
