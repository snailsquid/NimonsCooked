package com.ark.nimonscooked.World;

public abstract class Rectangle {
    protected int width;
    protected int height;
    protected Position position;
    public Rectangle(int width, int height, Position position){
        this.width = width;
        this.height = height;
        this.position = position;
    }
    public boolean isInBounds(Position position){
        return position.x >= this.position.x && position.x < this.position.x+width && position.y >= this.position.y && position.y < this.position.y+height;
    }
}
