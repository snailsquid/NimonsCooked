package com.ark.nimonscooked.Renderer.Display.Entity;

import com.ark.nimonscooked.Renderer.Display.Display;
import com.ark.nimonscooked.Renderer.Tweenable;
import com.ark.nimonscooked.World.Entity;
import com.ark.nimonscooked.World.Position;
import com.ark.nimonscooked.World.Vector;

public abstract class EntityDisplay implements Display{
    public final Entity entity;
    public EntityDisplay(Entity e){
        entity = e;
    }

}
