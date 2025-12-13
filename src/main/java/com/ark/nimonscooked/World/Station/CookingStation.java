package com.ark.nimonscooked.World.Station;

import com.ark.Player.Player;
import com.ark.nimonscooked.Item.Item;
import com.ark.nimonscooked.Item.Items.Ingredient;
import com.ark.nimonscooked.Item.Items.IngredientState;
import com.ark.nimonscooked.Item.Items.Utensil.BoilingPot;
import com.ark.nimonscooked.Item.Items.Utensil.CookingDevice;
import com.ark.nimonscooked.Item.Items.Utensil.FryingPan;
import com.ark.nimonscooked.Item.Items.Utensil.Plate;
import com.ark.nimonscooked.NimonsCooked;
import com.ark.nimonscooked.Timer.Timer;
import com.ark.nimonscooked.UI.Progressable;
import com.ark.nimonscooked.Updatable;
import com.ark.nimonscooked.World.Position;

public class CookingStation extends StationEntity implements Station, Updatable, Progressable {
    CookingDevice placedDevice;

    final static int BURNED_TIME = 24;
    final static int COOKED_TIME = 12;

    Timer cookTimer;
    Timer burnTimer;

    public CookingStation(Position position) {
        super("Cooking Station", WorkstationType.COOKING, position);
        NimonsCooked.registerUpdate(this);
    }
    public CookingStation(Position position, CookingDevice device){
        super("Cooking Station", WorkstationType.PLATE_STORAGE, position);
        NimonsCooked.registerUpdate(this);
        placedDevice = device;
    }

    @Override
    public boolean canDrop(Item item) {
        return (item instanceof Ingredient ingredient && placedDevice != null && placedDevice.getIngredient() == null) || (item instanceof Plate);
    }

    @Override
    public void dropPickup(Player player) {
        Item item = player.getInventory().getSlot().peek();
        if(item == null){
            Ingredient ingredient = placedDevice.takeIngredient();
            player.getInventory().getSlot().place(ingredient);
            if(burnTimer != null){
                burnTimer.pause();
                cookTimer.pause();
            }
        }else if(item instanceof Plate plate){
            plate.addItem(placedDevice.takeIngredient());
            if(burnTimer !=null){
                burnTimer.pause();
                cookTimer.pause();
            }
        }else{
            if(!canDrop(item)) return;

            Ingredient ingredient = (Ingredient) item;
            if(placedDevice != null && placedDevice.addItem(ingredient)){
                player.getInventory().getSlot().takeItem();
                startCooking();
            }
        }
    }

    @Override
    public boolean canWork(Item item) {
        return item instanceof BoilingPot || item instanceof FryingPan;
    }

    @Override
    public void stopWork() {
        // Do nothing
    }

    @Override
    public boolean work(Item item) {
        if(!canWork(item)){
            System.out.println("Cant work with "+item);
            return false;
        }

        placedDevice = (CookingDevice) item;
        startCooking();
        return true;
    }


    private void startCooking(){
        cookTimer = new Timer(COOKED_TIME*1000, "Cook");
        burnTimer = new Timer(BURNED_TIME*1000, "Burn");
        cookTimer.start();
        burnTimer.start();
    }

    @Override
    public Item take() {
        Item device = placedDevice;
        placedDevice = null;
        return device;
    }

    @Override
    public String toString() {
        return "CookingStation{" +
                "placedDevice=" + placedDevice +
                ", cookTimer=" + cookTimer +
                ", burnTimer=" + burnTimer +
                '}';
    }

    @Override
    public void update(double dt) {
        if(placedDevice == null || placedDevice.getIngredient() == null || burnTimer == null)return;

        Ingredient ingredient = placedDevice.getIngredient();
        IngredientState ingredientState = ingredient.getState();
        if(ingredientState == IngredientState.BURNED) return;
        if(burnTimer.isTimeUp() ){
            ingredient.setState(IngredientState.BURNED);
        }else if(cookTimer.isTimeUp() && ingredientState != IngredientState.COOKED ){
            ingredient.setState(IngredientState.COOKED);
        }

        placedDevice.getIngredient().setCookPercentage(getProgress());
    }

    @Override
    public float getProgress() {
        if(burnTimer==null) return 0.0f;
        if(placedDevice== null || placedDevice.getCurrentDish().isEmpty()) return 0.0f;
        return (float) burnTimer.getElapsedTime()/(COOKED_TIME*1000);
    }

    public CookingDevice getPlacedDevice() {
        return placedDevice;
    }

}
