package com.ark.nimonscooked.Item.Items.Utensil;

import com.ark.nimonscooked.Item.Inventory;
import com.ark.nimonscooked.Item.Items.Ingredient;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.Stack;

public class Dish {
    final int capacity;
    public Dish(int capacity){
        this.capacity = capacity;
    }
    private Set<Ingredient> contents = new HashSet<>();
    public boolean canAddType(Ingredient ingredient){
        return contents.contains(ingredient);
    }
    public boolean add(Ingredient ingredient){
        if(contents.size()<capacity){
            return contents.add(ingredient);
        }
        return false;
    }
    public Set<Ingredient> getContents(){
        return Collections.unmodifiableSet(contents);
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
}
