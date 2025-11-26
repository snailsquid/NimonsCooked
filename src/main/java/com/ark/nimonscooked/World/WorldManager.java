package com.ark.nimonscooked.World;

import com.ark.nimonscooked.World.Maps.SushiMap;

public class WorldManager {
    private static World currentWorld;
    public WorldManager(){
    }

    public void switchMap(World world){
        currentWorld = world;
    }
    public static World getCurrentWorld(){
        return currentWorld;
    }
}
