package com.ark.nimonscooked.World;

import com.ark.nimonscooked.Game.Order.Recipe;

import java.util.ArrayList;
import java.util.List;

public abstract class World {
    private String name;
    private List<List<Tile>> layout;
    private List<Recipe> allowedRecipes;

    public World(){
        layout = new ArrayList<>();
    }

    public abstract void load();
    public abstract void unload();
    public abstract void importLayout();
}
