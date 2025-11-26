package Input;

import com.ark.Player.Movement;
import com.ark.nimonscooked.World.Direction;
import javafx.scene.input.KeyCode;


public class MovementInputControls extends InputControls {

    public MovementInputControls(KeyCode up, KeyCode down, KeyCode left, KeyCode right){
        AddControl(up, 0, -1, Direction.Up);
        AddControl(down, 0, 1, Direction.Down);
        AddControl(left, -1, 0, Direction.Left);
        AddControl(right, 1, 0, Direction.Right);
    }

    private void AddControl(KeyCode c, int x, int y, Direction d){
        controls.add(new InputControl(c, new MoveAction(x,y, d)));
    }
}
