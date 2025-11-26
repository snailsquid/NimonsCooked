package Input;

import com.ark.Player.Movement;
import com.ark.Player.PlayerManager;
import com.ark.nimonscooked.NimonsCooked;
import com.ark.nimonscooked.Renderer.RenderManager;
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
        PlayerManager.getActivePlayer().move(movement);
    }
}
