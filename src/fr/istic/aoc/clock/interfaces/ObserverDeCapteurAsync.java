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
    public Future<Integer> update(CapteurAsync capteur);

    /**
     * 
     * @return ObserverDeCapteur
     */
    ObserverDeCapteur getObserverDeCapteur();
}
