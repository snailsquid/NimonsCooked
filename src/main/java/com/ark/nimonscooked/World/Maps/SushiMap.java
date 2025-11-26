package com.ark.nimonscooked.World.Maps;

import com.ark.Player.Player;
import com.ark.nimonscooked.World.World;

public class SushiMap extends World {
    public SushiMap(int width, int height) {
        super(width, height);
        name = "SushiMap";
    }

    @Override
    public void load() {
        layout.getFirst().getFirst().setEntity(Player.class, new Player());
    }

    @Override
    public void unload() {

    }

    @Override
    public void importLayout() {

    }
}
