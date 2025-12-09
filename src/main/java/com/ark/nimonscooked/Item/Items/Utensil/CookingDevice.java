package com.ark.nimonscooked.Item.Items.Utensil;

public abstract class CookingDevice extends KitchenUtensil{
    private final boolean portable;
    public CookingDevice(boolean portable, int capacity){
        super(capacity);
        this.portable = portable;
    }
    public boolean isPortable(){return portable;};
}
