package com.ark.nimonscooked.Item;

import java.util.ArrayList;
import java.util.List;

public class Inventory<T> {
    private int size;
    private List<Slot<T>> slots = new ArrayList<>();
    public Inventory(int size){
        this.size = size;
        for(int i = 0; i<size; i++){
            slots.add(new Slot<T>());
        }
    }
    // starts from 0
    public Slot<T> getSlot(int n) throws IndexOutOfBoundsException{
        if(n >= size && n < 0){
            throw new IndexOutOfBoundsException("Index is out of bounds");
        }
        return slots.get(n);
    }

    public void setSlot(int n, T e){
        if(n >= size && n < 0){
            throw new IndexOutOfBoundsException("Index is out of bounds");
        }
        if(e == null){
            throw new NullPointerException("bruh ts is null");
        }
        slots.get(n).place(e);
    }

    public int getSize() {
        return size;
    }
}
