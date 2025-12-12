package com.ark.Player.Actions;

import com.ark.Player.Player;
import com.ark.Player.PlayerManager;

public class DashAction implements Action{
    @Override
    public void fire() {
        PlayerManager.getActivePlayer().dash();
    }
}
