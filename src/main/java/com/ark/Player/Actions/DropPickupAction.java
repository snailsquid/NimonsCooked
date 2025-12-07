package com.ark.Player.Actions;

import com.ark.Player.PlayerManager;

public class DropPickupAction implements Action {

    @Override
    public void fire() {
        PlayerManager.getActivePlayer().dropPickup();
    }
}
