package fr.istic.aoc.clock.classes;

import java.util.List;

import fr.istic.aoc.clock.interfaces.AlgoDiffusion;
import fr.istic.aoc.clock.interfaces.Capteur;
import fr.istic.aoc.clock.interfaces.ObserverDeCapteur;

public class CapteurImpl implements Capteur {

    private Integer v;
    private AlgoDiffusion algo;
    private List<ObserverDeCapteur> observersDeCapteurs;

    /**
     * Constructeur d'un capteur
     * 
     * @param algo
     */
    public CapteurImpl(AlgoDiffusion algo, List<ObserverDeCapteur> observersDeCapteurs) {
        this.algo = algo;
        this.observersDeCapteurs = observersDeCapteurs;
        this.v = 0 ;
    }

    /**
     * Attache un observateur au capteur. 
     * 
     * @param observerDeCapteur l'observateur à attacher
     */
    public void attach(ObserverDeCapteur observerDeCapteur) {

        this.observersDeCapteurs.add(observerDeCapteur);
    }
    
    /**
     * Détache un observateur du capteur.   
     * 
     * @param observerDeCapteur l'observateur à détacher
     */
    public void detach(ObserverDeCapteur observerDeCapteur) {

        this.observersDeCapteurs.remove(observerDeCapteur);

    }
    
    /**
     * Récupère la valeur actuelle lue par le capteur.
     * 
     * @return la valeur actuelle lue par le capteur
     */
    public Integer getValue() {
        
        return this.v;
    }

    /**
     * Notifie tous les observateurs d'une mise à jour.
     * 
     *  @return void
     */
    private void notifyObservers(){
        for (ObserverDeCapteur observerDeCapteur:observersDeCapteurs){
            observerDeCapteur.update(this);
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
