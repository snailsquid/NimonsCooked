package com.ark.nimonscooked.World.Maps;

import com.ark.Player.Player;
import com.ark.nimonscooked.Interactable.Storage.IngredientStorage;
import com.ark.nimonscooked.Interactable.Storage.PlateStorage;
import com.ark.nimonscooked.Item.Item;
import com.ark.nimonscooked.Item.ItemEntity;
import com.ark.nimonscooked.Item.Items.TestItem;
import com.ark.nimonscooked.World.Position;
import com.ark.nimonscooked.World.World;
import com.ark.nimonscooked.World.WorldManager;

import java.util.List;

public class SushiMap extends World {
    public SushiMap(WorldManager worldManager, int width, int height) {
        super(worldManager, width, height);
        name = "SushiMap";
    }

    @Override
    public void load() {
        Item test = new TestItem("Test3000");
        spawn(this, new ItemEntity(test, new Position(2,2)));
        List<Player> players = worldManager.getRound().getPlayerManager().getPlayers();
        for(Player p : players){
            spawn(this, p);
        }
        spawn(this, new PlateStorage(new Position(5,0),4));
        spawn(this, new IngredientStorage("fih", new Position(4,0)));
    }

    @Override
    public void unload() {

    }

    @Override
    public void importLayout() {

    }
}
