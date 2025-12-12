package com.ark.Player.Actions;

import com.ark.Player.PlayerManager;

public class SwitchPlayerAction implements Action {

    @Override
    public void fire() {
        PlayerManager.getInstance().switchPlayer();
    }
}
