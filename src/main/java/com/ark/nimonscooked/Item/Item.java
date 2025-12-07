package com.ark.nimonscooked.Item;

public abstract class Item {
    protected String name;
    public void onDropped(){};
    public String getName(){return name;}
}
