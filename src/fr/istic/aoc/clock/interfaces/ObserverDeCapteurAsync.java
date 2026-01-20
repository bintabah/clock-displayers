package fr.istic.aoc.clock.interfaces;

import java.util.concurrent.Future;

/**
 * Interface pour un observateur asynchrone de capteur.
 */
public interface ObserverDeCapteurAsync {
    
    /**
     * Met à jour l'observateur de manière asynchrone.
     * 
     * @return un Future contenant l'Update résultant
     */
    public Future<Void> update(CapteurAsync capteur);

    /**
     * 
     * @return ObserverDeCapteur
     */
    public ObserverDeCapteur getObserverDeCapteur();

    public void shutdown();
}