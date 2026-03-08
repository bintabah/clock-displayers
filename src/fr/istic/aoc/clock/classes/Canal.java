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

/**
 * Canal de communication asynchrone entre un capteur et un observateur.
 * Simule une latence réseau pour les opérations de mise à jour et de lecture.
 */
public class Canal implements ObserverDeCapteurAsync, CapteurAsync {
    
    private ObserverDeCapteur observerDeCapteur;
    private Capteur capteur;
    private final ScheduledExecutorService scheduler;

    /**
     * @param observerDeCapteur l'observateur à connecter
     * @param capteur le capteur source des données
     */
    public Canal (ObserverDeCapteur observerDeCapteur, Capteur capteur){
        // this.observerDeCapteur = observerDeCapteur;
        this.observerDeCapteur = observerDeCapteur;
        this.observerDeCapteur.setCanal(this);
        this.capteur = capteur;
        this.scheduler = Executors.newScheduledThreadPool(10);
    }
    
    /**
     * Notifie l'observateur avec une latence simulée aléatoire.
     * 
     * @param capteur le capteur déclenchant la mise à jour
     * @return un Future pour suivre l'exécution de la mise à jour
     */
    @Override
    public Future<Void> update(CapteurAsync capteur){
        Callable<Void> update = new Update(observerDeCapteur, capteur);
        int latence = ThreadLocalRandom.current().nextInt(1000, 5000);
        Logger.getGlobal().info("Latence U: "+ latence);
        return scheduler.schedule(update, latence, TimeUnit.MILLISECONDS);
    }

    /**
     * Récupère la valeur du capteur avec une latence simulée aléatoire.
     * 
     * @return un Future contenant la valeur lue
     */
    @Override
    public Future<Integer> getValue() {
        Callable<Integer> getValue = new GetValue(this.capteur, this);
        int latence = ThreadLocalRandom.current().nextInt(1000, 5000);
        Future<Integer> future = scheduler.schedule(getValue, latence, TimeUnit.MILLISECONDS);
        return future;
    }

    /**
     * @return l'observateur connecté à ce canal
     */
    public ObserverDeCapteur getObserverDeCapteur(){
        return this.observerDeCapteur;
    }

    /**
     * Attend que toutes les tâches en cours se terminent.
     * 
     * @param timeout durée maximale d'attente
     * @param unit unité de temps
     * @return true si terminé avant le timeout, false sinon
     * @throws InterruptedException si l'attente est interrompue
     */
    public boolean awaitTermination(long timeout, TimeUnit unit) throws InterruptedException {
        return scheduler.awaitTermination(timeout, unit);
    }

    /**
     * Arrête proprement le scheduler et libère les ressources.
     */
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