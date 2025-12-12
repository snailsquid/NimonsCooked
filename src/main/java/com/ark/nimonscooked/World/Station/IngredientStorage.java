package com.ark.nimonscooked.World.Station;

import com.ark.Player.Player;
import com.ark.nimonscooked.Item.Item;
import com.ark.nimonscooked.Item.Items.Ingredient;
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
    public void dropPickup(Player player) {
        Ingredient i = take();
        player.getInventory().setSlot(i);
    }
}
