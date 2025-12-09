package com.ark.nimonscooked.World.Maps;

import com.ark.nimonscooked.Game.Order.Recipe;
import com.ark.nimonscooked.World.Position;
import com.ark.nimonscooked.World.Tile;

import java.util.List;

public interface Map {
    String getName();

    Tile[][] getLayout();

    Recipe[] getAllowedRecipes();

    void load();

    void unload();

    void importLayout(String json);
}
