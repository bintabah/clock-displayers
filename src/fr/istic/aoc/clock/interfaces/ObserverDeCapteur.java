package fr.istic.aoc.clock.interfaces;

import java.util.Set;

/**
 * Interface pour un observateur de capteur.
 */
public interface ObserverDeCapteur {
    
    /**
     * Méthode appelée lorsque le capteur notifie une mise à jour.
     * 
     * @param capteur le capteur qui notifie la mise à jour
     */
    public void update(CapteurAsync capteur);

    /**
     * @return le capteur asynchrone observé
     */
    public CapteurAsync getCapteurAsync();
    
    /**
     * Définit le canal de communication avec le capteur.
     * 
     * @param canal le canal à utiliser
     */
    public void setCanal(CapteurAsync canal);

    /**
     * @return l'ensemble des valeurs lues par l'observateur
     */
    public Set<Integer> getValuesRead();
}