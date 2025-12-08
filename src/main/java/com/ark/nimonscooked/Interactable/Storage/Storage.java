package com.ark.nimonscooked.Interactable.Storage;

import com.ark.nimonscooked.Interactable.BlockEntity;
import com.ark.nimonscooked.Interactable.InteractableEntity;
import com.ark.nimonscooked.Item.Item;
import com.ark.nimonscooked.World.Position;

// Storage is more like generator imo
public abstract class Storage<T extends Item> extends BlockEntity {
    public Storage(String name, Position position) {
        super(name, position);
    }
    public abstract void store(T item);
    public abstract T take();
}
