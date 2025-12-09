package com.ark.nimonscooked.Item;

import java.util.ArrayList;
import java.util.List;

public class Plate extends Item {
    private PlateState state;
    private final List<Preparable> contents;

    public Plate() {
        this.name = "Plate";
        this.state = PlateState.CLEAN;
        this.contents = new ArrayList<>();
    }

    public PlateState getState() {
        return state;
    }

    public void setState(PlateState state) {
        this.state = state;
    }

    public boolean isClean() {
        return state == PlateState.CLEAN;
    }

    public boolean isDirty() {
        return state == PlateState.DIRTY;
    }

    public void wash() {
        this.state = PlateState.CLEAN;
        this.contents.clear();
    }

    public void makeDirty() {
        this.state = PlateState.DIRTY;
    }

    public boolean addIngredient(Preparable ingredient) {
        if (!isClean()) return false;
        if (!ingredient.canBePlacedOnPlate()) return false;
        contents.add(ingredient);
        return true;
    }

    public List<Preparable> getContents() {
        return new ArrayList<>(contents);
    }

    public boolean isEmpty() {
        return contents.isEmpty();
    }

    public void clearContents() {
        contents.clear();
    }
}
