package com.ark.Player.Actions;

import com.ark.Player.Movement;
import com.ark.Player.Player;
import com.ark.Player.PlayerManager;
import com.ark.nimonscooked.World.Direction;

public class MoveAction implements Action {
    private Movement movement;
    public MoveAction(Movement movement){
        this.movement = movement;
    }
    public MoveAction(int x, int y, Direction direction){
        this.movement = new Movement(x,y,direction);
    }

    @Override
    public void fire() {
        Player p = PlayerManager.getInstance().getActivePlayer();
        if(p==null) return;
        p.move(movement);
    }
}
