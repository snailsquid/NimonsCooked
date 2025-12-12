package com.ark.nimonscooked.World.Environment;

import com.ark.nimonscooked.World.Entity;
import com.ark.nimonscooked.World.Position;

public class Wall extends Entity {
    public Wall(Position position) {
        super("Wall", position, true, 1);
    }
}
