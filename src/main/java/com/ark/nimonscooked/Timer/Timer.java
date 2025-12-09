package com.ark.nimonscooked.Timer;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

public class Timer {
    // Core Timer components
    private final ScheduledExecutorService scheduler = Executors.newSingleThreadScheduledExecutor();
    private ScheduledFuture<?> timerFuture; // Reference to the currently scheduled task

    // State tracking variables
    private long startTime;
    private long remainingDelay;
    private volatile boolean isPaused = false;

    private String reason;
    private boolean isTimeUp = false;

    public Timer(long durationSeconds) {
        this.remainingDelay = durationSeconds;
    }
    public Timer(long durationSeconds, String reason) {
        this.remainingDelay = durationSeconds;
        this.reason = reason;
    }

    public void start() {
        if (!isPaused && timerFuture != null) {
            return;
        }

        System.out.println("Starting timer ("+ reason+") for " + remainingDelay + " seconds.");
        startTime = System.currentTimeMillis();
        isPaused = false;

        Runnable finalTask = () -> {
            System.out.println("Timer ("+reason+") finished.");
            isTimeUp = true;
            scheduler.shutdown();
        };

        timerFuture = scheduler.schedule(
                finalTask,
                remainingDelay,
                TimeUnit.SECONDS
        );
    }

    public void pause() {
        if (isPaused || timerFuture == null) {
            return;
        }

        boolean wasCancelled = timerFuture.cancel(false);

        if (wasCancelled) {
            long elapsed = (System.currentTimeMillis() - startTime) / 1000;
            remainingDelay = remainingDelay - elapsed;
            isPaused = true;

            System.out.println("Timer Paused. Remaining time: " + remainingDelay + " seconds.");
        } else {
            System.out.println("Cannot pause: Task may have already completed or is running.");
        }
    }

    public boolean isTimeUp(){
        return isTimeUp;
    }
}
