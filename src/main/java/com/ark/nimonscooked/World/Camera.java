package com.ark.nimonscooked.World;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Camera extends Rectangle{
    private static Camera activeCamera;
    public final World WORLD;

    public Camera(World world, int width, int height, Position position){
        super(width, height, position);
        this.WORLD = world;
        if(activeCamera == null){
            setActiveCamera();
        }
    }

    public void setActiveCamera(){
        activeCamera = this;
    }
    public static Camera getActiveCamera(){
        return activeCamera;
    }
    public double getRatio(){
        return width/height;
    }
    public Set<Entity> intersectViewport(List<Entity> elements){
        Set<Entity> result = new HashSet<Entity>();

        for(Entity entity: elements){
            if(this.isInBounds(entity.getPosition()) && entity.world != null && this.WORLD == entity.world){
                result.add(entity);
            }
        }
        return result;
    }
}
