package com.ark.nimonscooked.Timer;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class Timer {
    private volatile boolean isTimeUp = false;
    private String reason;

    private final ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);

    public void startCountdown(int seconds){
        Runnable task = () -> {
            isTimeUp = true;
            System.out.println("Timer ("+this.reason+") finished!");

            scheduler.shutdown();
        };

        scheduler.schedule(task, seconds, TimeUnit.SECONDS);
    }
    public void startCountdown(int seconds, String reason){
        this.reason = reason;
        System.out.println("Timer ("+this.reason+") started for "+seconds+" seconds.");
        startCountdown(seconds);
    }
    public boolean isTimeUp(){
        return isTimeUp;
    }
}
