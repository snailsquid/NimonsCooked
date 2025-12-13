package com.ark.nimonscooked.World.Station;

import com.ark.Player.Player;
import com.ark.nimonscooked.Item.Item;
import com.ark.nimonscooked.Item.Items.Ingredient;
import com.ark.nimonscooked.Item.Items.Utensil.Plate;
import com.ark.nimonscooked.World.Position;

public class IngredientStorage extends StationEntity implements Storage<Ingredient> {

    protected Ingredient ingredient;
    public IngredientStorage(String ingredientName, Position position) {
        super("IngredientStorage", WorkstationType.INGREDIENT_STORAGE, position);
        ingredient = new Ingredient(ingredientName);
    }

    @Override
    public void store(Ingredient item) {

    }

    @Override
    public Ingredient take() {
        return new Ingredient(ingredient);
    }

    @Override
    public boolean canDrop(Item item) {
        return(item instanceof Plate || item == null);
    }

    @Override
    public void dropPickup(Player player) {
        Ingredient i = take();
        Item item = player.getInventory().getSlot().peek();
        if(item == null){
            player.getInventory().setSlot(i);
        }else if(item instanceof Plate plate){
            plate.addItem(i);
        }
    }

    public String getIngredientName() {
        return ingredient.getName();
    }
}
