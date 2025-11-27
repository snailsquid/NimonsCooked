package com.ark.nimonscooked.World;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Tile {
    private Map<Class<? extends Entity>, Entity> entities = new HashMap<>();
    public <T extends Entity> T getEntity(Class<T> type){
        return type.cast(entities.get(type));
    }
    public <T extends Entity> T setEntity(Class<T> type, T entity){
        T prev = getEntity(type);
        if(prev != null){
            entities.replace(type, entity);
        }else{
            entities.put(type,entity);
        }

        return prev;
    }
    public <T extends Entity> void removeEntity(Class<T> type){
        entities.remove(type);
    }
}
