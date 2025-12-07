package com.ark.Player;

import com.ark.nimonscooked.World.Direction;
import com.ark.nimonscooked.World.Position;
import com.ark.nimonscooked.World.World;

import java.util.ArrayList;
import java.util.List;

public class PlayerManager {
    static private PlayerEntity activePlayerEntity;
    private List<PlayerEntity> playerEntities = new ArrayList<>();
    private final World world;

    public PlayerManager(int amount, World world){
        this.world = world;
        System.out.println(amount);
        for(int i = 0; i<amount; i++){
            String name = "Joe"+i;
            System.out.println("Spawning "+name);
            players.add(new Player(name, new Position(0,i+1), Direction.Left));
        }
        activePlayerEntity = playerEntities.getFirst();
    }

    public List<PlayerEntity> getPlayers(){return playerEntities;}
    static public PlayerEntity getActivePlayer(){
        return activePlayerEntity;
    }
}
