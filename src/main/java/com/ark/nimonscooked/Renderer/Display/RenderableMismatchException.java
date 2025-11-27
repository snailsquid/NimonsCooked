package com.ark.nimonscooked.Renderer.Display;

public class RenderableMismatchException extends RuntimeException {
    public RenderableMismatchException(){
        super("Renderable does not match the factory's type");
    }
    public RenderableMismatchException(String message){
        super(message);
    }
}
