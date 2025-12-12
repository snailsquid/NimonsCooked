package com.ark.nimonscooked.Item;

public class Slot<T> {
    private T item;
    public T takeItem(){
        T ret = item;
        item = null;
        return ret;
    }
    public T replace(T item){
        T ret = item;
        this.item = item;
        return item;
    }
    public void place(T item){
        this.item = item;
    }
    public T peek(){
        return item;
    }
    public boolean isEmpty(){
        return item == null;
    }
}
