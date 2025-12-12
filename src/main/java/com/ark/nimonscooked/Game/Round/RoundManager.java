package com.ark.nimonscooked.Game.Round;

import com.ark.nimonscooked.World.World;

public class RoundManager {
    private static Round activeRound;
    private World defaultWorld;

    public RoundManager(){ }

    public void beginRound(Round round){
        System.out.println("RoundManager: Beginning new round.");
        if(activeRound != null)
            activeRound.end();
        activeRound = round;
        activeRound.begin();
    }

    public static Round getActiveRound(){
        return activeRound;
    }
}
