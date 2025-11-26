package Input;

import com.ark.Player.Movement;
import javafx.scene.input.KeyCode;

public class InputControl {
    public final KeyCode input;
    public final Action action;
    public InputControl(KeyCode input, Action action){
        this.input = input;
        this.action = action;
    }
}
