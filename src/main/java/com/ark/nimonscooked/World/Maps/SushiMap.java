package com.ark.nimonscooked.World.Maps;

import com.ark.Player.PlayerEntity;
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
        spawnEntity(PlayerEntity.class, PlayerManager.getActivePlayer());
        spawnEntity(ItemEntity.class, new ItemEntity(new TestItem(), new Position(2,2), this));
    }

    @Override
    public void unload() {

    }

    @Override
    public void importLayout() {

    }
}
