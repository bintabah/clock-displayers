package fr.istic.aoc.clock.classes;

import java.util.logging.Logger;

import fr.istic.aoc.clock.interfaces.Capteur;
import fr.istic.aoc.clock.interfaces.ObserverDeCapteur;

public class Afficheur implements ObserverDeCapteur {


    public Afficheur(){
       //
    }

    /**
     * Méthode appelée lorsque le capteur notifie une mise à jour.
     * 
     * @param capteur le capteur qui notifie la mise à jour
     */
    @Override
    public void update(Capteur capteur){
        Logger.getGlobal().info("Afficheur: La nouvelle valeur du capteur est " + capteur.getValue());
    }
}
