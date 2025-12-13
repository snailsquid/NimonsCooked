package com.ark.Player;

import com.ark.nimonscooked.NimonsCooked;
import com.ark.nimonscooked.World.*;

public class MovableEntity extends Entity implements Movable, Directional {
    protected Direction direction;
    public MovableEntity(String name, Position position, Direction direction){
        super(name, position, true, 10);
        this.direction = direction;
    }

    protected Position prevPosition = position;
    @Override
    public void move(Movement movement) {
        // register to renderer
        prevPosition = new Position(position);
        direction = movement.direction;
        Position p = new Position(position);
        p.add(movement);

        System.out.println("Player: " + p.x + ", " + p.y);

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

    public Position getPrevPosition() {
        return prevPosition;
    }
}
