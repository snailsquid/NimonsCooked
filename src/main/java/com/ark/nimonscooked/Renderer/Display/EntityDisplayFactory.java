package com.ark.nimonscooked.Renderer.Display;

import com.ark.Player.Player;
import com.ark.nimonscooked.Item.ItemEntity;
import com.ark.nimonscooked.Renderer.Display.Entity.EntityDisplay;
import com.ark.nimonscooked.Renderer.Display.Entity.ItemDisplay;
import com.ark.nimonscooked.Renderer.Display.Entity.MiscDisplay;
import com.ark.nimonscooked.Renderer.Display.Entity.PlayerDisplay;
import com.ark.nimonscooked.Renderer.Renderable;
import com.ark.nimonscooked.World.Entity;
import javafx.scene.canvas.GraphicsContext;

public class EntityDisplayFactory implements DisplayFactory<EntityDisplay> {
    private GraphicsContext gc;
    public EntityDisplayFactory(GraphicsContext gc){
        this.gc = gc;
    }
    @Override
    public EntityDisplay create(Renderable r) throws RenderableMismatchException {
        EntityDisplay ret = null;
        if(!(r instanceof Entity)){
            throw new RenderableMismatchException();
        }
        if(r instanceof Player e) {
            ret = new PlayerDisplay(e);
        }
        else if(r instanceof ItemEntity e){
            ret = new ItemDisplay(e);
        }
        else if(r instanceof Entity e) {
            ret = new MiscDisplay(e);
        }
        return ret;
    }
}
