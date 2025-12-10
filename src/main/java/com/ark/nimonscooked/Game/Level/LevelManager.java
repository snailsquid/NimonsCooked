package com.ark.nimonscooked.Game.Level;

import java.util.ArrayList;
import java.util.List;

public class LevelManager {

    public static class LevelData {
        public int id;
        public String name;
        public String description;
        public int targetScore;
        public boolean isUnlocked;
        public boolean isCleared;

        public LevelData(int id, String name, String desc, int target, boolean unlocked){
            this.id = id;
            this.name = name;
            this.description = desc;
            this.targetScore = target;
            this.isUnlocked = unlocked;
            this.isCleared = false;
        }
    }

    private static LevelManager instance;
    private final List<LevelData> levels;

    private LevelManager() {
        levels = new ArrayList<>();

        levels.add(new LevelData(1, "Stage 1: Practice", "Sushi Map (Target: 100)", 100, true));
        levels.add(new LevelData(2, "Stage 2: Rush Hour", "Sushi Map (Target: 300)", 300, false));
        levels.add(new LevelData(3, "Stage 3: Master Chef", "Sushi Map (Target: 500)", 500, false));
    }

    public static LevelManager getInstance() {
        if (instance == null) {
            instance = new LevelManager();
        }
        return instance;
    }

    public List<LevelData> getLevels() { return levels; }

    public LevelData getLevel(int index) {
        if (index >= 0 && index < levels.size()) {
            return levels.get(index);
        }
        return null;
    }

    public void completeLevel (int levelIndex) {
        if (levelIndex >= 0 && levelIndex < levels.size()) {
            levels.get(levelIndex).isCleared = true;

            int nextIndex = levelIndex + 1;
            if (nextIndex < levels.size()) {
                levels.get(nextIndex).isUnlocked = true;
            }
        }
    }
}
