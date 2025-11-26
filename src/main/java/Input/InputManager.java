package Input;

import com.ark.Player.Movement;
import javafx.scene.Scene;
import javafx.scene.input.KeyCode;

import java.util.HashMap;
import java.util.Map;

public class InputManager {
    public Map<KeyCode, Action> controls = new HashMap<>();
    public MovementInputControls wasd, arrows;
    public InputManager(){
        InputControls wasd = new MovementInputControls(KeyCode.W, KeyCode.S, KeyCode.A, KeyCode.D);
        InputControls arrows = new MovementInputControls(KeyCode.UP, KeyCode.DOWN, KeyCode.LEFT, KeyCode.RIGHT);
        registerControl(wasd);
    }
    public void setupControls(Scene scene){
        scene.setOnKeyPressed(e->{
            KeyCode code = e.getCode();
            Action action = controls.get(code);
            if(action != null){
                action.fire();
            }
        });
    }
    public void registerControl(InputControls controls){
        for(InputControl control : controls.controls){
            this.controls.putIfAbsent(control.input, control.action);
        }
    }
    public void registerControl(InputControl control){
        this.controls.putIfAbsent(control.input, control.action);
    }
}
