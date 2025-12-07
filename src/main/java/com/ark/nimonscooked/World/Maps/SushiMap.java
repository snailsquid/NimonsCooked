package com.ark.nimonscooked.World.Maps;

import com.ark.Player.Player;
import com.ark.Player.PlayerManager;
import com.ark.nimonscooked.Game.Round.RoundManager;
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
        layout.getFirst().getFirst().setEntity(Player.class, PlayerManager.getActivePlayer());
        spawn(this, new ItemEntity(new TestItem(), new Position(2,2)));
        List<Player> players = worldManager.getRound().getPlayerManager().getPlayers();
        for(Player p : players){
            spawn(this, p);
        }
    }

    @Override
    public void unload() {

    }

    @Override
    public void importLayout() {

    }
}
