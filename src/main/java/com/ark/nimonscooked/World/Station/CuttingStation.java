package com.ark.nimonscooked.World.Station;

import com.ark.Player.Player;
import com.ark.nimonscooked.Item.Items.Ingredient;
import com.ark.nimonscooked.Item.Item;
import com.ark.nimonscooked.Item.Items.IngredientState;
import com.ark.nimonscooked.Item.Items.Utensil.Plate;
import com.ark.nimonscooked.UI.Progressable;
import com.ark.nimonscooked.World.Position;

import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

public class CuttingStation extends StationEntity implements Station, Progressable {
    private static final double WORK_DURATION = 3.0;
    private static final long TICK_INTERVAL_MS = 100;

    private boolean working = false;
    private double progress = 0.0;
    private ScheduledExecutorService executor;
    private ScheduledFuture<?> workTask;

    public CuttingStation(Position position) {
        super("Cutting Station", WorkstationType.CUTTING, position);
    }

    public boolean place(Item item) {
        if(!inventory.getSlot(0).isEmpty() && progress != 0.0){
            return true;
        }
        if (inventory.getSlot(0).isEmpty() == false) {
            return false;
        }
        if (!(item instanceof Ingredient) ) {
            return false;
        }
        Ingredient ingredient = (Ingredient) item;
        if (ingredient.canBeChopped() == false) {
            return false;
        }
        inventory.setSlot(0, item);
        return true;
    }

    public boolean canStartWork() {
        Item item = inventory.getSlot(0).peek();
        if (item == null) {
            return false;
        }
        if ((item instanceof Ingredient) == false) {
            return false;
        }
        Ingredient ingredient = (Ingredient) item;
        return ingredient.canBeChopped();
    }

    public void startWork() {
        if (canStartWork() == false) {
            return;
        }
        if (working) {
            return;
        }
        working = true;
        if (executor == null || executor.isShutdown()) {
            executor = Executors.newSingleThreadScheduledExecutor();
        }
        workTask = executor.scheduleAtFixedRate(() -> {
            if (working == false) {
                cancelTask();
                return;
            }
            progress = progress + (TICK_INTERVAL_MS / 1000.0) / WORK_DURATION;
            if (progress >= 1.0) {
                completeWork();
            }
        }, 0, TICK_INTERVAL_MS, TimeUnit.MILLISECONDS);
    }

    private void completeWork() {
        cancelTask();
        working = false;
        Item item = inventory.getSlot(0).peek();
        if (item instanceof Ingredient) {
            Ingredient ingredient = (Ingredient) item;
            ingredient.chop();
        }
        progress = 0.0;
    }

    private void cancelTask() {
        if (workTask != null && workTask.isCancelled() == false) {
            workTask.cancel(false);
            workTask = null;
        }
    }

    public void stopWork() {
        if (working == false) {
            return;
        }
        working = false;
        cancelTask();
    }

    public boolean isWorking() {
        return working;
    }

    public float getProgress() {
        float progresss = (float)Math.min(progress, 1.0);
        return progresss;
    }

    public double getWorkDuration() {
        return WORK_DURATION;
    }

    @Override
    public boolean work(Item item) {
        if(place(item)){
            startWork();
            return true;
        }
        return false;
    }

    @Override
    public boolean canDrop(Item item) {
        return(item instanceof Plate);
    }

    @Override
    public void dropPickup(Player player) {
        Item item = player.getInventory().getSlot().peek();
        if(item instanceof Plate plate){
            stopWork();
            plate.addItem(take());
        }
    }

    @Override
    public Item take() {
        stopWork();
        Item item = inventory.getSlot(0).takeItem();
        if (item != null) {
            progress = 0.0;
        }
        return item;
    }

    public Item peek() {
        return inventory.getSlot(0).peek();
    }

    public boolean hasItem() {
        return inventory.getSlot(0).isEmpty() == false;
    }

    public void shutdown() {
        stopWork();
        if (executor != null && executor.isShutdown() == false) {
            executor.shutdown();
        }
    }

    @Override
    public boolean canWork(Item item) {
        if(item instanceof Ingredient ingredient && ingredient.getState() == IngredientState.RAW) {
            return true;
        }

        return false;
    }
}
