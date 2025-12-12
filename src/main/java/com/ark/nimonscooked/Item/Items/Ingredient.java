package com.ark.nimonscooked.Item.Items;

import com.ark.nimonscooked.Item.Item;
import com.ark.nimonscooked.Item.Preparable;

import java.util.Objects;

public class Ingredient extends Item implements Preparable, Comparable<Ingredient> {
    IngredientState state;
    private final boolean choppable;
    private final boolean cookable;
    private final boolean platable;
    double cookPercentage;
    public Ingredient(String name, IngredientState state, boolean choppable, boolean cookable, boolean platable){
        this.name = name;
        this.state = state;
        this.choppable = choppable;
        this.cookable = cookable;
        this.platable = platable;
    }
    public Ingredient(String name, boolean choppable, boolean cookable, boolean platable){
        this(name, IngredientState.RAW, choppable, cookable, platable);
    }
    public Ingredient(String name){
        this(name, IngredientState.RAW, true, true, true);
    }
    public Ingredient(String name, IngredientState state){
        this(name, state, true, true, true);
    }
    public Ingredient(Ingredient ingredient){
        this(ingredient.getName(), ingredient.getState(), true, true, true);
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


    @Override
    public boolean canBeChopped() {
        return choppable;
    }

    @Override
    public boolean canBeCooked() {
        return cookable;
    }

    @Override
    public boolean canBePlacedOnPlate() {
        return platable;
    }

    @Override
    public void chop() {
        state = IngredientState.CHOPPED;
    }

    @Override
    public void cook() {
        state = IngredientState.COOKED;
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

    @Override
    public int compareTo(Ingredient o) {
        return this.name.compareTo(o.name);
    }
}
