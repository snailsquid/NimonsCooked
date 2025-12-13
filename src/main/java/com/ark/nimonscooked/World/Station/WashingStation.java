package com.ark.nimonscooked.World.Station;

import com.ark.nimonscooked.Item.Item;
import com.ark.nimonscooked.Item.Items.Utensil.Plate;
import com.ark.nimonscooked.UI.Progressable;
import com.ark.nimonscooked.World.Position;

import java.util.Stack;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

public class WashingStation extends StationEntity implements Station, Progressable {
    private static final double WORK_DURATION = 3.0;
    private static final long TICK_INTERVAL_MS = 100;

    private final Stack<Plate> dirtyPlates = new Stack<>();
    private final Stack<Plate> cleanPlates = new Stack<>();

    private boolean working = false;
    private double progress = 0.0;
    private ScheduledExecutorService executor;
    private ScheduledFuture<?> workTask;

    public WashingStation(Position position) {
        super("Washing Station", WorkstationType.WASHING, position);
    }

    public boolean addDirtyPlate(Plate plate) {
        if (plate == null) {
            return false;
        }
        if (plate.isClean()) {
            return false;
        }
        dirtyPlates.push(plate);
        return true;
    }

    public boolean addDirtyPlates(Stack<Plate> plates) {
        if (plates == null || plates.isEmpty()) {
            return false;
        }
        while (plates.isEmpty() == false) {
            Plate plate = plates.pop();
            if (!plate.isClean()) {
                dirtyPlates.push(plate);
            }
        }
        return true;
    }

    public boolean canStartWork() {
        return dirtyPlates.isEmpty() == false;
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
                completeOneWash();
            }
        }, 0, TICK_INTERVAL_MS, TimeUnit.MILLISECONDS);
    }

    private void completeOneWash() {
        if (dirtyPlates.isEmpty() == false) {
            Plate plate = dirtyPlates.pop();
            plate.setCleanState(true);
            cleanPlates.push(plate);
        }
        progress = 0.0;
        if (dirtyPlates.isEmpty()) {
            cancelTask();
            working = false;
        }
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
        return (float) Math.min(progress, 1.0);
    }

    public double getWorkDuration() {
        return WORK_DURATION;
    }

    @Override
    public boolean work(Item item) {
        if (item instanceof Plate) {
            Plate plate = (Plate) item;
            if (!plate.isClean()) {
                addDirtyPlate(plate);
                startWork();
                return true;
            }
        }if(!dirtyPlates.isEmpty() && progress != 0.0){
            startWork();
            return true;
        }
        return false;
    }

    @Override
    public Item take() {
        if (cleanPlates.isEmpty()) {
            return null;
        }
        return cleanPlates.pop();
    }

    public Plate takeCleanPlate() {
        if (cleanPlates.isEmpty()) {
            return null;
        }
        return cleanPlates.pop();
    }

    public int getDirtyPlateCount() {
        return dirtyPlates.size();
    }

    public int getCleanPlateCount() {
        return cleanPlates.size();
    }

    public boolean hasDirtyPlates() {
        return dirtyPlates.isEmpty() == false;
    }

    public boolean hasCleanPlates() {
        return cleanPlates.isEmpty() == false;
    }

    public void shutdown() {
        stopWork();
        if (executor != null && executor.isShutdown() == false) {
            executor.shutdown();
        }
    }

    @Override
    public boolean canWork(Item item) {
        return item instanceof Plate;
    }
}
