package com.ark.nimonscooked.Interactable.Station;

import com.ark.Player.Player;
import com.ark.nimonscooked.Item.Inventory;
import com.ark.nimonscooked.Item.Item;
import com.ark.nimonscooked.World.Position;

public abstract class AssembleStation extends Station implements CanAssemble{
    private final Inventory<Item> assembly;
    public AssembleStation(String name, Position position) {
        super(name, position);
        assembly = new Inventory<>(1);
    }

    @Override
    public void assemble(Player player) {

    }
    private Inventory<Item> getAssembly(){return assembly;}

}
