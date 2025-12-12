package Input;

import com.ark.Player.Actions.Action;
import javafx.scene.input.KeyCode;

public class InputControl {
    public final KeyCode input;
    public final Action action;
    public final String id;
    public InputControl(KeyCode input, Action action, String id){
        this.input = input;
        this.action = action;
        this.id = id;
    }
}
