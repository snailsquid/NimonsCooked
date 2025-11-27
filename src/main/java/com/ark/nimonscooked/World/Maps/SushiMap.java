package com.ark.nimonscooked.World.Maps;

import com.ark.Player.Player;
import com.ark.Player.PlayerManager;
import com.ark.nimonscooked.Item.ItemEntity;
import com.ark.nimonscooked.Item.Items.TestItem;
import com.ark.nimonscooked.World.Position;
import com.ark.nimonscooked.World.World;

public class SushiMap extends World {
    public SushiMap(int width, int height) {
        super(width, height);
        name = "SushiMap";
    }

    @Override
    public void load() {
        layout.getFirst().getFirst().setEntity(Player.class, PlayerManager.getActivePlayer());
        getTile(2,2).setEntity(ItemEntity.class, new ItemEntity(new TestItem(), new Position(2,2)));
    }

    @Override
    public void unload() {

    }

    @Override
    public void importLayout() {

    }
}
