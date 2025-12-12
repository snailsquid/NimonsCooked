package com.ark.Player;

import com.ark.nimonscooked.Game.Manager;
import com.ark.nimonscooked.Game.Round.RoundManager;
import com.ark.nimonscooked.World.Direction;
import com.ark.nimonscooked.World.Position;
import com.ark.nimonscooked.World.World;
import com.ark.nimonscooked.World.WorldManager;

import java.util.ArrayList;
import java.util.List;

public class PlayerManager implements Manager {
    int activePlayerId;
    private List<Player> players = new ArrayList<>();
    private static PlayerManager instance;

    private PlayerManager(){
        reset();
    }

    public static PlayerManager getInstance() {
        if(instance == null){
            instance = new PlayerManager();
        }
        return instance;
    }
    public List<Player> getPlayers(){return players;}
    public void spawnPlayers(){
        players.clear();

        World world = RoundManager.getInstance().getActiveRound().getWorldManager().getCurrentWorld();
        if (world == null) return;

        for(Position p : world.getChefSpawnPoints()){
            Player player = new Player("p"+players.size(), p, Direction.Left);
            world.spawnEntity(Player.class, player);
            players.add(player);
        }

        activePlayerId = 0;
    }

    public Player getActivePlayer(){
        if(players.isEmpty()) return null;
        if(activePlayerId >= players.size()) activePlayerId = 0;
        return players.get(activePlayerId);
    }

    public void setActivePlayer(int p){
        activePlayerId = p;
    }

    public  void switchPlayer(){
        if(players.isEmpty()) return;

        if(activePlayerId == players.size()-1){
            activePlayerId = 0;
        }else activePlayerId += 1;
    }

    @Override
    public void reset() {
        players.clear();
        activePlayerId = 0;
        System.out.println("PlayerManager reset.");
    }
}
