package com.ark.nimonscooked.Game.Score;

import com.ark.nimonscooked.Game.Manager;
import com.ark.nimonscooked.Game.Round.Round;
import com.ark.nimonscooked.NimonsCooked;
import com.ark.nimonscooked.UI.ScoreUI;

public class ScoreManager implements Manager {
    Round round;
    public ScoreManager(Round round){
        this.round = round;
//        round.addUIElement(new ScoreUI(this));
    }
    public int currentScore = 0;

    public void addScore(int score){
        currentScore += score;
    }
    public int getCurrentScore(){
        return currentScore;
    }

    @Override
    public void reset() {
        currentScore = 0;
    }
}
