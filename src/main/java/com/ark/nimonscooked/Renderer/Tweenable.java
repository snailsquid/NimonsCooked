package com.ark.nimonscooked.Renderer;

public interface Tweenable<T> {
    void lerp(T v1, T v2, float percentage);
    void stopLerp();
}
