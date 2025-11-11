package fr.istic.aoc.clock.classes;

import java.util.List;

import fr.istic.aoc.clock.interfaces.AlgoDiffusion;
import fr.istic.aoc.clock.interfaces.Capteur;
import fr.istic.aoc.clock.interfaces.CapteurAsync;
import fr.istic.aoc.clock.interfaces.ObserverDeCapteurAsync;

public class CapteurImpl implements Capteur {

    private Integer v;
    // private AlgoDiffusion algo; // after
    private List<ObserverDeCapteurAsync> observersDeCapteur;

    /**
     * Constructeur d'un capteur
     * 
     * @param algo
     */
    public CapteurImpl(AlgoDiffusion algo, List<ObserverDeCapteurAsync> observersDeCapteur) {
        // this.algo = algo;
        this.observersDeCapteur = observersDeCapteur;
        this.v = 0 ;
    }

    /**
     * Attache un observateur au capteur. 
     * 
     * @param observerDeCapteur l'observateur à attacher
     */
    @Override
    public void attach(ObserverDeCapteurAsync observerDeCapteur) {
        this.observersDeCapteur.add(observerDeCapteur);
    }
    
    /**
     * Détache un observateur du capteur.   
     * 
     * @param observerDeCapteur l'observateur à détacher
     */
    @Override
    public void detach(ObserverDeCapteurAsync observerDeCapteur) {
        this.observersDeCapteur.remove(observerDeCapteur);
    }
    
    /**
     * Récupère la valeur actuelle lue par le capteur.
     * 
     * @return la valeur actuelle lue par le capteur
     */
    public Integer getValue() {
        return this.v;
    }

    private void notifyObservers(){
        for (ObserverDeCapteurAsync observerDeCapteur:this.observersDeCapteur) {
            observerDeCapteur.update();
            // canal.update(canal);
        }
    }
    
    /**
     * Effectue un tick du capteur.
     */
    public void tick() {
        v++;
        //this.algo.execute();
        this.notifyObservers();
    }
}
