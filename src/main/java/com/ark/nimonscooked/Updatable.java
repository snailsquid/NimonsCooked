package com.ark.nimonscooked;

public interface Updatable {
    // Dont forget to call NimonsCooked.registerUpdate(this)
    public abstract void update(double dt);
}
