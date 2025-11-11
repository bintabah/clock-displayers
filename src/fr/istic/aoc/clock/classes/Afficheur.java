package fr.istic.aoc.clock.classes;

import fr.istic.aoc.clock.interfaces.CapteurAsync;
import fr.istic.aoc.clock.interfaces.ObserverDeCapteur;

public class Afficheur implements ObserverDeCapteur {

    private CapteurAsync capteur;

    public Afficheur(CapteurAsync capteur){
        this.capteur = capteur;
    }

    /**
     * Méthode appelée lorsque le capteur notifie une mise à jour.
     * 
     * @param capteur le capteur qui notifie la mise à jour
     */
    @Override
    public void update(CapteurAsync capteur) { // 
        System.out.println("la valeur de l'afficheur est: " + this.capteur.getValue());
    }
}
