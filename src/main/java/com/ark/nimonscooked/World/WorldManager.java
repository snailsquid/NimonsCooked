package com.ark.nimonscooked.World;

import com.ark.Player.Player;
import com.ark.nimonscooked.Game.Manager;
import com.ark.nimonscooked.Game.Round.Round;
import com.ark.nimonscooked.Game.Round.RoundManager;
import com.ark.nimonscooked.World.Maps.SushiMap;

public class WorldManager implements Manager {
    private static World currentWorld;
    private final Round round;
    public WorldManager(){
        this(RoundManager.getActiveRound());
    }
    public WorldManager(Round round){
        this.round = round;
    }

    public void switchMap(World world){
        currentWorld = world;
        getRound().getPlayerManager().spawnPlayers();
    }
    public static World getCurrentWorld(){
        return currentWorld;
    }
    public Round getRound(){return round;}

    @Override
    public void reset() {
        currentWorld = null;
    }
}
