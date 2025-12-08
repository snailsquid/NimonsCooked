package com.ark.nimonscooked.World;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Tile {
    private final World world;
    public Tile(World world){
        this.world=world;
    }
    private Map<Class<? extends Entity>, Entity> entities = new HashMap<>();
    public  Entity getEntity(Class<? extends Entity> type){
        return entities.get(Entity.getTileClass(type));
    }
    public <T extends Entity> Entity setEntity(Class<T> type, T entity){
        Entity prev = getEntity(type);
        Class<? extends Entity> t = Entity.getTileClass(type);
        if(prev != null){
            entities.replace(t, entity);
            prev.setWorld(null);
        }else{
            entities.put(t,entity);
        }
        if(entity!=null)
            entity.setWorld(world);

        return prev;
    }
    public <T extends Entity> void removeEntity(Class<T> type){
        entities.remove(type);
    }
    public <T extends Entity> Entity pickupEntity(Class<T> type){
        return setEntity(type, null);
    }
    public boolean isBlocking(){
        for(Map.Entry<Class<? extends Entity>, Entity> entry: entities.entrySet()){
            Entity e = entry.getValue();
            if(e==null) continue;
            if(e.isBlocking()) {System.out.println(e.getName()+e.getPosition());return true;}
        }
        return false;
    }
    @Override
    public String toString(){
        StringBuilder ret = new StringBuilder();
        ret.append("Tile: ");
        for(Map.Entry<Class<? extends Entity>, Entity> entry: entities.entrySet()){
            ret.append(entry.getValue().getName()).append(",");
        }
        return ret.toString();
    }
}
