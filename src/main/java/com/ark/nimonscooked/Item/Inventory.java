package com.ark.nimonscooked.Item;

import java.util.ArrayList;
import java.util.List;

public class Inventory<T> {
    private int size;
    private List<Slot<T>> slots = new ArrayList<>();
    public Inventory(int size){
        this.size = size;
    }
    // starts from 0
    public Slot<T> getSlot(int n) throws IndexOutOfBoundsException{
        if(n >= size && n < 0){
            throw new IndexOutOfBoundsException("Index is out of bounds");
        }
        return slots.get(n);
    }

    public int getSize() {
        return size;
    }
}
