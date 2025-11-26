package com.ark.Player;

import com.ark.nimonscooked.NimonsCooked;
import com.ark.nimonscooked.World.Direction;
import com.ark.nimonscooked.World.Entity;
import com.ark.nimonscooked.World.Position;

public class MovableEntity extends Entity implements Movable{
    protected Direction direction;
    public MovableEntity(String name, Position position, Direction direction){
        super(name, position, true, 10);
        this.direction = direction;
    }

    @Override
    public void move(Movement movement) {
        // register to renderer
        prevPosition = new Position(position);
        direction = movement.direction;
        position.add(movement);
        NimonsCooked.getRenderManager().addEntity(this);
    }
}
