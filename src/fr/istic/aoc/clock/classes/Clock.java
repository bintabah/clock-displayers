package fr.istic.aoc.clock.classes;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

import fr.istic.aoc.clock.interfaces.Capteur;

public class Clock {

    private Capteur capteur;
    private ScheduledExecutorService scheduler;
    private ScheduledFuture<?> tickTask;

    public Clock(Capteur capteur){
        this.capteur = capteur;
    }

    public void start() {
        if (scheduler == null || scheduler.isShutdown()) {
            scheduler = Executors.newScheduledThreadPool(1);
            
            tickTask = scheduler.scheduleAtFixedRate(
                () -> capteur.tick(),
                0,           
                1700,        // période (1 seconde)
                TimeUnit.MILLISECONDS
            );
        }
    }
    
    public void stop() {
        if (tickTask != null) {
            tickTask.cancel(false);  
        }
        
        if (scheduler != null) {
            scheduler.shutdown(); 
            
            try {
                if (!scheduler.awaitTermination(5, TimeUnit.SECONDS)) {
                    scheduler.shutdownNow();  // Arrêt forcé
                }
            } catch (InterruptedException e) {
                scheduler.shutdownNow();
                Thread.currentThread().interrupt();
            }
        }
    }
}
