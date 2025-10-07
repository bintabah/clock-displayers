package fr.istic.aoc.clock.classes;

import fr.istic.aoc.clock.interfaces.AlgoDiffusion;
import fr.istic.aoc.clock.interfaces.Capteur;
import fr.istic.aoc.clock.interfaces.ObserverDeCapteur;

public class CapteurImpl implements Capteur {

    private AlgoDiffusion algo;

    /**
     * Constructeur d'un capteur
     * 
     * @param algo
     */
    public CapteurImpl(AlgoDiffusion algo) {
        this.algo = algo;
    }

    /**
     * Attache un observateur au capteur. 
     * 
     * @param observerDeCapteur l'observateur à attacher
     */
    public void attach(ObserverDeCapteur observerDeCapteur) {

    }
    
    /**
     * Détache un observateur du capteur.   
     * 
     * @param observerDeCapteur l'observateur à détacher
     */
    public void detach(ObserverDeCapteur observerDeCapteur) {

    }
    
    /**
     * Récupère la valeur actuelle lue par le capteur.
     * 
     * @return la valeur actuelle lue par le capteur
     */
    public Integer getValue() {
        
        return 0;
    }
    
    /**
     * Effectue un tick du capteur.
     */
    public void tick() {

    }
}
