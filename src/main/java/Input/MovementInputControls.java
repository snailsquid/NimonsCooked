package Input;

import com.ark.Player.Actions.MoveAction;
import com.ark.nimonscooked.World.Direction;
import javafx.scene.input.KeyCode;


public class MovementInputControls extends InputControls {

    public MovementInputControls(KeyCode up, KeyCode down, KeyCode left, KeyCode right){
        AddControl(up, 0, -1, Direction.Up, "walk_up");
        AddControl(down, 0, 1, Direction.Down, "walk_down");
        AddControl(left, -1, 0, Direction.Left, "walk_left");
        AddControl(right, 1, 0, Direction.Right, "walk_right");
    }

    private void AddControl(KeyCode c, int x, int y, Direction d, String id){
        controls.add(new InputControl(c, new MoveAction(x,y, d), id));
    }
}
