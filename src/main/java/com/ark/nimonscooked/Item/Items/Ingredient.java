package com.ark.nimonscooked.Item.Items;

import com.ark.nimonscooked.Item.Item;

import java.util.Objects;

public class Ingredient extends Item {
    IngredientState state;
    double cookPercentage;
    public Ingredient(String name){
        this.name = name;
        state = IngredientState.RAW;
    }
    public Ingredient(Ingredient ingredient){
        this.name = ingredient.name;
        this.state = ingredient.state;
    }
    public Ingredient(String name, IngredientState state){
        this.name = name;
        this.state = state;
    }

    public void changeState(IngredientState state){
        this.state = state;
    }

    @Override
    public boolean equals(Object obj) {
        if(obj instanceof Ingredient ingredient){
            return Objects.equals(ingredient.getName(), this.getName());
        }
        return false;
    }

    @Override
    public int hashCode() {
        return name.hashCode();
    }

    public double getCookPercentage(){
        return cookPercentage;
    }
    public void setCookPercentage(float cookPercentage){
        this.cookPercentage = cookPercentage;
    }


    public IngredientState getState() {
        return state;
    }
    public void setState(IngredientState state){
        System.out.println(state);
        this.state = state;
    }

    @Override
    public String toString() {
        return getName()+"{" +
                "state=" + state +
                ", cookPercentage=" + cookPercentage +
                '}';
    }

    public String getUIString(){
        return getName()+"("+state+")";
    }
}
