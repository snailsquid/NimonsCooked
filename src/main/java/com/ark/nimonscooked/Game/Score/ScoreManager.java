package com.ark.nimonscooked.Game.Score;

import com.ark.nimonscooked.Game.Manager;

public class ScoreManager implements Manager {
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
