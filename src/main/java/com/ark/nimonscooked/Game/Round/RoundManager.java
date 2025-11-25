package com.ark.nimonscooked.Game.Round;

public class RoundManager {
    private Round activeRound;
    public void beginRound(Round round){
        activeRound.end();
        activeRound = round;
        activeRound.begin();
    }
    public RoundManager(){
        activeRound = new Round();
    }
}
