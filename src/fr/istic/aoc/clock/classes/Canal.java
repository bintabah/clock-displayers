package fr.istic.aoc.clock.classes;

import java.lang.invoke.CallSite;
import java.util.Random;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.TimeUnit;

import fr.istic.aoc.clock.interfaces.Capteur;
import fr.istic.aoc.clock.interfaces.CapteurAsync;
import fr.istic.aoc.clock.interfaces.ObserverDeCapteur;
import fr.istic.aoc.clock.interfaces.ObserverDeCapteurAsync;

public class Canal implements ObserverDeCapteurAsync, CapteurAsync {
    
    private ObserverDeCapteur observerDeCapteur;
    private Capteur capteur;
    //private Random random;
    /// Est ce que on attribue à chaque canal son nombre de Thread? Pour qu'il puisse executer les update dans des thread différents
    private final ScheduledExecutorService scheduler;

    public Canal (ObserverDeCapteur observerDeCapteur, Capteur capteur){
        this.observerDeCapteur = observerDeCapteur;
        this.capteur = capteur;
        this.scheduler = Executors.newScheduledThreadPool(5);
    }
    @Override
    public Future<Integer> update(CapteurAsync capteur){
        Callable<Integer> update = new Update(observerDeCapteur, capteur);
        int latence = ThreadLocalRandom.current().nextInt(1000, 5000);
        Future<Integer> future = scheduler.schedule(update, latence, TimeUnit.MILLISECONDS);
        return future;
    }

    @Override
    public Future<Integer> getValue() {
        Callable<Integer> getValue = new GetValue(this.capteur);
        int latence = ThreadLocalRandom.current().nextInt(1000, 5000);
        Future<Integer> future = scheduler.schedule(getValue, latence, TimeUnit.MILLISECONDS);
        return future;
    }
    
    /**
     * Effectue un tick du capteur.
     */
    public void tick() {
        //
    }
}
