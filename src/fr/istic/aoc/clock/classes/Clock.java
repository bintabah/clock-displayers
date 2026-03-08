package fr.istic.aoc.clock.classes;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

import fr.istic.aoc.clock.interfaces.Capteur;

/**
 * Horloge générant des ticks périodiques pour un capteur.
 */
public class Clock {

    private Capteur capteur;
    private ScheduledExecutorService scheduler;
    private ScheduledFuture<?> tickTask;

    /**
     * @param capteur le capteur à déclencher périodiquement
     */
    public Clock(Capteur capteur){
        this.capteur = capteur;
    }

    /**
     * Démarre l'horloge avec une période de 1700 ms.
     */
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
    
    /**
     * Arrête l'horloge et libère les ressources.
     */
    public void stop() {
        if (tickTask != null) {
            tickTask.cancel(false);  
        }
        
        if (scheduler != null) {
            scheduler.shutdown(); 
            
            try {
                if (!scheduler.awaitTermination(5, TimeUnit.SECONDS)) {
                    scheduler.shutdownNow();  
                }
            } catch (InterruptedException e) {
                scheduler.shutdownNow();
                Thread.currentThread().interrupt();
            }
        }
    }
}
