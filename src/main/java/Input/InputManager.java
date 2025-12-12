package Input;

import com.ark.Player.Actions.*;
import com.ark.nimonscooked.NimonsCooked;
import javafx.scene.Scene;
import javafx.scene.input.KeyCode;

import java.util.HashMap;
import java.util.Map;

public class InputManager {
    public Map<KeyCode, Action> controls = new HashMap<>();
    private final NimonsCooked app;
    public MovementInputControls wasd, arrows;
    public InputManager(NimonsCooked app){
        this.app = app;
        InputControls wasd = new MovementInputControls(KeyCode.W, KeyCode.S, KeyCode.A, KeyCode.D);
        InputControls arrows = new MovementInputControls(KeyCode.UP, KeyCode.DOWN, KeyCode.LEFT, KeyCode.RIGHT);
        InputControl dropPickup = new InputControl(KeyCode.J, new DropPickupAction(), "drop_pickup");
        InputControl switchPlayer = new InputControl(KeyCode.I, new SwitchPlayerAction(), "switch_player");
        InputControl use = new InputControl(KeyCode.K, new UseAction(), "use");
        InputControl throwControl = new InputControl(KeyCode.L, new ThrowAction(), "throw");
        InputControl dash = new InputControl(KeyCode.SPACE, new DashAction(), "dash");
        registerControl(wasd);
        registerControl(dropPickup);
        registerControl(switchPlayer);
        registerControl(throwControl);
        registerControl(dash);

        registerControl(new InputControl(KeyCode.P, new PauseAction(), "pause_game"));
        registerControl(use);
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

    private class PauseAction implements Action {
        @Override
        public void fire() {
            app.togglePause(); // Memanggil method di NimonsCooked
        }
    }
}
