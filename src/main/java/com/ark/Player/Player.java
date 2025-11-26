package com.ark.Player;

import Input.Action;
import com.ark.nimonscooked.NimonsCooked;
import com.ark.nimonscooked.World.Direction;
import com.ark.nimonscooked.World.Entity;
import com.ark.nimonscooked.World.Position;

public class Player extends MovableEntity {
    private String id;
    private Action currentAction;

    public Player(String id, String name, Position position, Direction direction){
        super(name, position, direction);
        this.id = id;
        this.direction = direction;
    }
    public Player(){
        this("001", "002", new Position(0,0), Direction.Left);
    }
}
