package fr.istic.aoc.clock.classes;

import java.util.concurrent.ExecutionException;
import java.util.logging.Logger;
import fr.istic.aoc.clock.interfaces.CapteurAsync;
import fr.istic.aoc.clock.interfaces.ObserverDeCapteur;

public class Afficheur implements ObserverDeCapteur {
 
    private CapteurAsync capteur;
    private boolean hasRead;

    public Afficheur(CapteurAsync capteur){
        this.capteur = capteur;
        this.hasRead = false;
    }

    /**
     * Méthode appelée lorsque le capteur notifie une mise à jour.
     * 
     * @param capteur le capteur qui notifie la mise à jour
     */
    @Override
    public void update(CapteurAsync capteur) { 
        try {
            Logger.getGlobal().info("Afficheur: La nouvelle valeur du capteur est " + capteur.getValue().get());
        } catch (InterruptedException e) {
            e.printStackTrace();
        } catch (ExecutionException e) {
            e.printStackTrace();
        }
    }

    public CapteurAsync getCapteurAsync() {
        return this.capteur;
    }

    @Override
    public boolean hasRead() {
        return this.hasRead;
    }

    @Override
    public void setRead(boolean value) {
        this.hasRead = value;
    }
}
