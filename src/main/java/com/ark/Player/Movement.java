package com.ark.Player;

import com.ark.nimonscooked.World.Direction;
import com.ark.nimonscooked.World.Vector;

public class Movement extends Vector {
    public Direction direction;
    public Movement(int x, int y, Direction direction) {
        super(x, y);
        this.direction = direction;
    }
}
