package fr.istic.aoc.clock.classes;

import java.util.List;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

import fr.istic.aoc.clock.interfaces.AlgoDiffusion;
import fr.istic.aoc.clock.interfaces.Capteur;
import fr.istic.aoc.clock.interfaces.ObserverDeCapteur;

public class CapteurImpl implements Capteur {

    private Integer v;
    private AlgoDiffusion algo;
    private List<ObserverDeCapteur> observersDeCapteurs;
    private final Lock lock = new ReentrantLock();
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

    public List<ObserverDeCapteur> getObserverDeCapteurs(){
        return this.observersDeCapteurs;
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

    public void lock(){
        this.lock.lock();
    }

    public void unlock(){
        this.lock.unlock();
    }
}
