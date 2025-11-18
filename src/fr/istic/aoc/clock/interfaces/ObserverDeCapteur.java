package fr.istic.aoc.clock.interfaces;

public interface ObserverDeCapteur {
    
    /**
     * Méthode appelée lorsque le capteur notifie une mise à jour.
     * 
     * @param capteur le capteur qui notifie la mise à jour
     */
    void update(CapteurAsync capteur);

    CapteurAsync getCapteurAsync();

    public boolean hasRead();

    public void setRead(boolean value);
}

