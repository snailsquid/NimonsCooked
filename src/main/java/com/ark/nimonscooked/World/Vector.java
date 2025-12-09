package com.ark.nimonscooked.World;

import java.util.Objects;

public class Vector {
    public double x;
    public double y;

    public Vector(int x, int y){
        this.x = x;
        this.y = y;
    }
    public Vector(double x, double y){
        this.x = x;
        this.y = y;
    }

    public Vector(Vector v){
        x = v.x;
        y = v.y;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Vector vector = (Vector) o;
        return x == vector.x && y == vector.y;
    }

    @Override
    public int hashCode() {
        return Objects.hash(x, y);
    }

    @Override
    public String toString() {
        return "{x: "+x+", y: "+y+"}";
    }

    public void add(Vector v){
        x += v.x;
        y += v.y;
    }

    public static Vector add(Vector v1, Vector v2){
        Vector v = new Vector(v1);
        v.add(v2);
        return v;
    }
}
