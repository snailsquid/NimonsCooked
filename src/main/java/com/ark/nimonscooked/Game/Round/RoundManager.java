package com.ark.nimonscooked.Game.Round;

public class RoundManager {
    private static Round activeRound;
    public void beginRound(Round round){
        System.out.println("Beginning round");
        activeRound.end();
        activeRound = round;
        activeRound.begin();
    }
    public RoundManager(){
        activeRound = new Round();
    }
    public static Round getActiveRound(){
        return activeRound;
    }
}
