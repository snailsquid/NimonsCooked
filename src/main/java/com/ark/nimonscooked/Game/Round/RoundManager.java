package com.ark.nimonscooked.Game.Round;

public class RoundManager {
    private static Round activeRound;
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
