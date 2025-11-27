package com.ark.Player;

import Input.Action;
import com.ark.nimonscooked.World.Direction;
import com.ark.nimonscooked.World.Position;
import com.ark.nimonscooked.World.World;

public class PlayerEntity extends MovableEntity {
    private String id;
    private Action currentAction;

    public PlayerEntity(String id, String name, Position position, Direction direction, World world){
        super(name, position, direction, world);
        this.id = id;
        this.direction = direction;
    }
    public PlayerEntity(World world){
        this("001", "002", new Position(0,0), Direction.Left, world);
    }
}
