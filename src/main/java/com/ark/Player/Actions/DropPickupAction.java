package com.ark.Player.Actions;

import com.ark.Player.Player;
import com.ark.Player.PlayerManager;

public class DropPickupAction implements Action {

    @Override
    public void fire() {
        Player p = PlayerManager.getInstance().getActivePlayer();
        if(p==null) return;
        p.dropPickup();
    }
}
