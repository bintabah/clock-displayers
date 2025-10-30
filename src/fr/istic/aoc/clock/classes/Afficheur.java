package fr.istic.aoc.clock.classes;

import fr.istic.aoc.clock.interfaces.Capteur;
import fr.istic.aoc.clock.interfaces.ObserverDeCapteur;

public class Afficheur implements ObserverDeCapteur {
    

    public Afficheur(){}

    /**
     * Méthode appelée lorsque le capteur notifie une mise à jour.
     * 
     * @param capteur le capteur qui notifie la mise à jour
     */
    @Override
    public void update(Capteur capteur){
        // le getvalue qui sera executé ici sera celui du proxy: ici est la phase 1 de getvalue()
        System.out.println("la valeur de l'afficheur est: "+capteur.getValue());
        //Ici sera fait le get sur l'objet Future.
    }
}
