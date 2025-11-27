package com.ark.nimonscooked.Renderer;

import com.ark.nimonscooked.World.Position;
import com.ark.nimonscooked.World.Rectangle;

public abstract class Renderer<T> extends Rectangle {
    public Renderer(double width, double height, Position position) {
        super(width, height, position);
    }

    public abstract void render(T e);
}
