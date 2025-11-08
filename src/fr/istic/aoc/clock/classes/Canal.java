package fr.istic.aoc.clock.classes;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.TimeUnit;

import fr.istic.aoc.clock.interfaces.Capteur;
import fr.istic.aoc.clock.interfaces.ObserverDeCapteur;

public class Canal implements ObserverDeCapteur, Capteur {

    private ObserverDeCapteur observerDeCapteur;
    private Capteur capteur;
    private static final ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(10);

    public Canal (ObserverDeCapteur observerDeCapteur, Capteur capteur) {
        this.observerDeCapteur = observerDeCapteur;
        this.capteur = capteur;
    }

    @Override
    public void update(Capteur capteur) {
        int latence = ThreadLocalRandom.current().nextInt(1000, 5000);
        
        scheduler.schedule(() -> {
            observerDeCapteur.update(capteur);
        }, latence, TimeUnit.MILLISECONDS);
    }

    @Override
    public void attach(ObserverDeCapteur observerDeCapteur) {
      //
    }

    public void detach(ObserverDeCapteur observerDeCapteur) {
        //
    }

    @Override
    public Integer getValue() {
        int latence = ThreadLocalRandom.current().nextInt(1000, 5000);
        
        Future<Integer> future = scheduler.schedule(() -> {
            return capteur.getValue();
        }, latence, TimeUnit.MILLISECONDS);
        
        try {
            return future.get();
        } catch (InterruptedException | ExecutionException e) {
            throw new RuntimeException(e);
        }
    }
    
    /**
     * Effectue un tick du capteur.
     */
    public void tick() {
        //
    }
}
