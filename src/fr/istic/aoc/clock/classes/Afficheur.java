package fr.istic.aoc.clock.classes;

import fr.istic.aoc.clock.interfaces.Capteur;
import fr.istic.aoc.clock.interfaces.CapteurAsync;
import fr.istic.aoc.clock.interfaces.ObserverDeCapteur;

public class Afficheur implements ObserverDeCapteur {
    

    public Afficheur(){}

    /**
     * Méthode appelée lorsque le capteur notifie une mise à jour.
     * 
     * @param capteur le capteur qui notifie la mise à jour
     */
    @Override
    public void update(CapteurAsync capteur){ // A NE PLUS TOUCHER (CAPTEUR)
        System.out.println("la valeur de l'afficheur est: " + capteur.getValue());
    }
}
