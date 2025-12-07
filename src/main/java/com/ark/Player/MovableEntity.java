package com.ark.Player;

import com.ark.nimonscooked.NimonsCooked;
import com.ark.nimonscooked.World.*;

public class MovableEntity extends Entity implements Movable, Directional {
    protected Direction direction;
    public MovableEntity(String name, Position position, Direction direction, World world){
        super(name, position, true, 10, world);
        this.direction = direction;
    }

    @Override
    public void move(Movement movement) {
        // register to renderer
        direction = movement.direction;
        Position p = new Position(position);
        p.add(movement);
        Tile t = world.getTile(p);
        if(t == null || t.isBlocking()) {return;}

        world.moveEntity(this, p);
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
        Position p = new Position(position);
        p.add(direction.getMovementVector());
        return p;
    }

    protected Tile getFrontTile(){
        return world.getTile(getFrontPosition());
    }
}
