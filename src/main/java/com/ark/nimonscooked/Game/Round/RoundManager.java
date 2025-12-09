package com.ark.nimonscooked.Game.Round;

import com.ark.nimonscooked.World.World;

public class RoundManager {
    private static Round activeRound;
    private World defaultWorld;
    public void beginRound(Round round){
        System.out.println("Beginning round");
        if(activeRound != null)
            activeRound.end();
        activeRound = round;
        activeRound.begin();
    }
    public RoundManager(){
    }
    public static Round getActiveRound(){
        return activeRound;
    }
}
