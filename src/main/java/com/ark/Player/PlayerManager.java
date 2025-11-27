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
            playerEntities.add(new PlayerEntity("j0"+i, "Joe"+i, new Position(0,0), Direction.Left, world));
        }
        activePlayerEntity = playerEntities.getFirst();
    }

    static public PlayerEntity getActivePlayer(){
        return activePlayerEntity;
    }


}
