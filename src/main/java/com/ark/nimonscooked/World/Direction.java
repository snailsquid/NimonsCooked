package com.ark.nimonscooked.World;

public enum Direction {
    Left(new Vector(-1,0)),
    Right(new Vector(1,0)),
    Up(new Vector(0,-1)),
    Down(new Vector(0,1));

    private final Vector movementVector;

    Direction(Vector movementVector){
        this.movementVector = movementVector;
    }

    public Vector getMovementVector(){
        return movementVector;
    }
}
