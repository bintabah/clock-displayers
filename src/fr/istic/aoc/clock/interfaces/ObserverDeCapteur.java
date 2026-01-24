package fr.istic.aoc.clock.interfaces;

import java.util.Set;

public interface ObserverDeCapteur {
    
    /**
     * Méthode appelée lorsque le capteur notifie une mise à jour.
     * 
     * @param capteur le capteur qui notifie la mise à jour
     */
    public void update(CapteurAsync capteur);

    public CapteurAsync getCapteurAsync();
    
    public void setCanal(CapteurAsync canal);

    public Set<Integer> getValuesRead();
}