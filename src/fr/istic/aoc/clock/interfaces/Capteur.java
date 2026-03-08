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
     * @param afficheur l'observateur demandant la valeur
     * @return la valeur actuelle lue par le capteur
     */
    public Integer getValue(ObserverDeCapteurAsync afficheur);
    
    /**
     * Effectue un tick du capteur.
     */
    public void tick();

    /**
     * @return l'ensemble des observateurs attachés au capteur
     */
    public Set<ObserverDeCapteurAsync> getObserverDeCapteurs();
    
    /**
     * Verrouille le capteur.
     */
    public void lock();
    
    /**
     * Déverrouille le capteur.
     */
    public void unlock();
    
    /**
     * @return l'ensemble des valeurs diffusées par le capteur
     */
    public Set<Integer> getValueSpread();
}