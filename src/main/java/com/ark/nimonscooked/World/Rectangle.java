package com.ark.nimonscooked.World;

public abstract class Rectangle {
    protected double width;
    protected double height;
    protected Position position;
    public Rectangle(double width, double height, Position position){
        this.width = width;
        this.height = height;
        this.position = position;
    }
    public boolean isInBounds(Position position){
        return position.x >= this.position.x && position.x < this.position.x+width && position.y >= this.position.y && position.y < this.position.y+height;
    }

    public Position getPosition() {
        return position;
    }

    public double getHeight() {
        return height;
    }

    public double getWidth() {
        return width;
    }
}
