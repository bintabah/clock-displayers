package fr.istic.aoc.clock.classes;

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;

import fr.istic.aoc.clock.interfaces.Capteur;
import fr.istic.aoc.clock.interfaces.CapteurAsync;
import fr.istic.aoc.clock.interfaces.ObserverDeCapteur;
import fr.istic.aoc.clock.interfaces.ObserverDeCapteurAsync;

public class Canal implements ObserverDeCapteurAsync, CapteurAsync {
    
    private ObserverDeCapteur observerDeCapteur;
    private Capteur capteur;
    private final ScheduledExecutorService scheduler;

    public Canal (ObserverDeCapteur observerDeCapteur, Capteur capteur){
        // this.observerDeCapteur = observerDeCapteur;
        this.observerDeCapteur = observerDeCapteur;
        this.observerDeCapteur.setCanal(this);
        this.capteur = capteur;
        this.scheduler = Executors.newScheduledThreadPool(10);
    }
    
    @Override
    public Future<Void> update(CapteurAsync capteur){
        Callable<Void> update = new Update(observerDeCapteur, capteur);
        int latence = ThreadLocalRandom.current().nextInt(1000, 5000);
        Logger.getGlobal().info("Latence U: "+ latence);
        return scheduler.schedule(update, latence, TimeUnit.MILLISECONDS);
    }

    @Override
    public Future<Integer> getValue() {
        Callable<Integer> getValue = new GetValue(this.capteur, this);
        int latence = ThreadLocalRandom.current().nextInt(1000, 5000);
        Logger.getGlobal().info("Latence GV: "+ latence);
        Future<Integer> future = scheduler.schedule(getValue, latence, TimeUnit.MILLISECONDS);
        return future;
    }

    public ObserverDeCapteur getObserverDeCapteur(){
        return this.observerDeCapteur;
    }

    public void shutdown() {
        scheduler.shutdown();
        try {
            if (!scheduler.awaitTermination(10, TimeUnit.SECONDS)) {
                scheduler.shutdownNow();
            }
        } catch (InterruptedException e) {
            scheduler.shutdownNow();
            Thread.currentThread().interrupt();
        }
    }
}