package com.ark.nimonscooked.Item.Items.Utensil;

import com.ark.nimonscooked.Item.Item;
import com.ark.nimonscooked.Item.Items.Ingredient;

import java.util.ArrayList;
import java.util.List;

public abstract class CookingDevice extends KitchenUtensil {
    private final boolean portable;
    public CookingDevice(boolean portable){
        super(1);
        this.portable = portable;
    }
    public Ingredient getIngredient(){
        Dish dish = getCurrentDish();
        List<Ingredient> ingredients = new ArrayList<>(dish.getContents());
        if(ingredients.isEmpty()) return null;
        return new ArrayList<Ingredient>(getCurrentDish().getContents()).getFirst();
    }
    public Ingredient takeIngredient(){
        Ingredient ingredient = getIngredient();
        System.out.println(ingredient+" ingredient take");
        getCurrentDish().clear();
        return ingredient;
    }
    public abstract boolean canInputItem(Item ingredient);
    public boolean isPortable(){return portable;};
    @Override
    protected boolean addItem(Ingredient ingredient) {
        if(!canInputItem(ingredient))return false;
        return super.addItem(ingredient);
    }

    @Override
    public String toString() {
        return getName()+"{" +
                "portable=" + portable +
                ", dish="+ getCurrentDish()+
                '}';
    }

    public CookingDevice getPlacedDevice() {
        return placedDevice;
    }

}
