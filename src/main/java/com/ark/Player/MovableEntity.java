package com.ark.Player;

import com.ark.nimonscooked.NimonsCooked;
import com.ark.nimonscooked.World.*;

public class MovableEntity extends Entity implements Movable, Directional {
    protected Direction direction;
    public MovableEntity(String name, Position position, Direction direction){
        super(name, position, true, 10);
        this.direction = direction;
    }

    @Override
    public void move(Movement movement) {
        // register to renderer
        direction = movement.direction;
        position.add(movement);
    }

    @Override
    public Direction getDirection() {
        return direction;
    }

    @Override
    public void setDirection(Direction direction) {
        this.direction = direction;
    }

    @Override
    public Position getFrontPosition() {
        return (Position) Vector.add(position, direction.getMovementVector());
    }

    protected Tile getFrontTile(){
        return world.getTile(getFrontPosition());
    }
}
