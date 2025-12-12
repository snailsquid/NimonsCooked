package com.ark.nimonscooked.Item.Items.Utensil;

import com.ark.nimonscooked.Item.Inventory;
import com.ark.nimonscooked.Item.Items.Ingredient;

import java.util.*;

public class Dish {
    final int capacity;
    public Dish(int capacity){
        this.capacity = capacity;
    }
    private List<Ingredient> contents = new ArrayList<>();
    public boolean canAddType(Ingredient ingredient){
        return contents.contains(ingredient);
    }
    public boolean add(Ingredient ingredient){
        if(contents.size()<capacity){
            return contents.add(ingredient);
        }
        return false;
    }
    public List<Ingredient> getContents(){
        return Collections.unmodifiableList(contents);
    }
    public void clear(){
        contents.clear();
    }

    @Override
    public String toString() {
        return "Dish{" +
                "capacity=" + capacity +
                ", contents=" + contents +
                '}';
    }

    public boolean isEmpty(){
        return contents.isEmpty();
    }
}
