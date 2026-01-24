package fr.istic.aoc.clock.interfaces;

import java.util.Set;

/**
 * Interface représentant un capteur dans le pattern Observer.
 */
public interface Capteur {

    /**
     * Récupère la valeur actuelle du capteur sans side-effect.
     * 
     * @return la valeur actuelle
     */
    public Integer getValue();

    /**
     * Attache un observateur au capteur. 
     * 
     * @param ObserverDeCapteurAsync l'observateur à attacher
     */
    public void attach(ObserverDeCapteurAsync ObserverDeCapteurAsync);
    
    /**
     * Détache un observateur du capteur.   
     * 
     * @param ObserverDeCapteurAsync l'observateur à détacher
     */
    public void detach(ObserverDeCapteurAsync ObserverDeCapteurAsync);
    
    /**
     * Récupère la valeur actuelle lue par le capteur.
     * 
     * @return la valeur actuelle lue par le capteur
     */
    public Integer getValue(ObserverDeCapteurAsync afficheur);
    
    /**
     * Effectue un tick du capteur.
     */
    public void tick();

    public Set<ObserverDeCapteurAsync> getObserverDeCapteurs();
    public void lock();
    public void unlock();
    public Set<Integer> getValueSpread();
}