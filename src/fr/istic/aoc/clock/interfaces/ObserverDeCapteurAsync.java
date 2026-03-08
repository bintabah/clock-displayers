package fr.istic.aoc.clock.interfaces;

import java.util.concurrent.Future;

/**
 * Interface pour un observateur asynchrone de capteur.
 */
public interface ObserverDeCapteurAsync {
    
    /**
     * Met à jour l'observateur de manière asynchrone.
     * 
     * @param capteur le capteur déclenchant la mise à jour
     * @return un Future contenant l'Update résultant
     */
    public Future<Void> update(CapteurAsync capteur);

    /**
     * @return l'observateur de capteur associé
     */
    public ObserverDeCapteur getObserverDeCapteur();

    /**
     * Arrête proprement les ressources de l'observateur.
     */
    public void shutdown();
}