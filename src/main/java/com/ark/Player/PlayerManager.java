package com.ark.Player;

import com.ark.nimonscooked.World.Direction;
import com.ark.nimonscooked.World.Position;

import java.util.ArrayList;
import java.util.List;

public class PlayerManager {
    static private Player activePlayer;
    private List<Player> players = new ArrayList<>();

    public PlayerManager(int amount){
        for(int i = 0; i<amount; i++){
            players.add(new Player("j01", "Joe", new Position(0,0), Direction.Left));
        }
        activePlayer = players.getFirst();
    }

    static public Player getActivePlayer(){
        return activePlayer;
    }

}
