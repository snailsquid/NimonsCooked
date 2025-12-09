package com.ark.nimonscooked.Interactable.Storage;

import com.ark.Player.Player;
import com.ark.nimonscooked.Item.Item;
import com.ark.nimonscooked.Item.Items.Ingredient;
import com.ark.nimonscooked.World.Position;

public class IngredientStorage extends Storage<Ingredient> {
    protected Ingredient ingredient;
    public IngredientStorage(String ingredientName, Position position) {
        super("IngredientStorage", position);
        ingredient = new Ingredient(ingredientName);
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
