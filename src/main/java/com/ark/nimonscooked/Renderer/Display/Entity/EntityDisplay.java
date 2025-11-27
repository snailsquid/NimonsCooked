package com.ark.nimonscooked.Renderer.Display.Entity;

import com.ark.nimonscooked.Renderer.Display.Display;
import com.ark.nimonscooked.World.Entity;
import javafx.scene.canvas.GraphicsContext;

public abstract class EntityDisplay implements Display {
    public final Entity entity;
    public EntityDisplay(Entity e){
        entity = e;
    }
}
