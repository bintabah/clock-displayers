package fr.istic.aoc.clock.interfaces;

import java.util.concurrent.Future;
import fr.istic.aoc.clock.classes.GetValue;

/**
 * Interface pour un capteur asynchrone.
 */
public interface CapteurAsync {
    
    /**
     * Récupère la valeur du capteur de manière asynchrone.
     * 
     * @return un Future contenant la valeur lue par le capteur
     */
    public Future<GetValue> getValue();
}
