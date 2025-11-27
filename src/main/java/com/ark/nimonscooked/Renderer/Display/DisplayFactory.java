package com.ark.nimonscooked.Renderer.Display;

import com.ark.nimonscooked.Renderer.Renderable;

public interface DisplayFactory<T extends Display> {
    public T create(Renderable r);
}
