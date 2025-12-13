package com.ark.nimonscooked.Game.Round;

import com.ark.nimonscooked.World.World;

public class RoundManager {
    private Round activeRound;
    private RoundManager(){

    }
    private static RoundManager instance;
    public static RoundManager getInstance(){
        if(instance==null){
            instance = new RoundManager();
        }
        return instance;
    }
    private World defaultWorld;

    public void beginRound(Round round){
        System.out.println("RoundManager: Beginning new round.");
        if(activeRound != null)
            activeRound.end();
        activeRound = round;
        activeRound.begin();
    }

    public Round getActiveRound(){
        return activeRound;
    }
}
