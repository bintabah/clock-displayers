package fr.istic.aoc.clock.classes;

import java.util.List;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

import fr.istic.aoc.clock.interfaces.AlgoDiffusion;
import fr.istic.aoc.clock.interfaces.Capteur;
import fr.istic.aoc.clock.interfaces.ObserverDeCapteurAsync;

public class CapteurImpl implements Capteur {

    private Integer v;
    // private AlgoDiffusion algo; // after
    private List<ObserverDeCapteurAsync> observersDeCapteurs;
    private final Lock lock;

    /**
     * Constructeur d'un capteur
     * 
     * @param algo
     */
    public CapteurImpl(AlgoDiffusion algo, List<ObserverDeCapteurAsync> observersDeCapteurs) {
        // this.algo = algo;
        this.lock = new ReentrantLock();
        this.observersDeCapteurs = observersDeCapteurs;
        this.v = 0 ;
    }

    public List<ObserverDeCapteurAsync> getObserverDeCapteurs(){
        return this.observersDeCapteurs;
    }

    /**
     * Attache un observateur au capteur. 
     * 
     * @param observerDeCapteur l'observateur à attacher
     */
    @Override
    public void attach(ObserverDeCapteurAsync observerDeCapteur) {
        this.observersDeCapteurs.add(observerDeCapteur);
    }
    
    /**
     * Détache un observateur du capteur.   
     * 
     * @param observerDeCapteur l'observateur à détacher
     */
    @Override
    public void detach(ObserverDeCapteurAsync observerDeCapteur) {
        this.observersDeCapteurs.remove(observerDeCapteur);
    }
    
    /**
     * Récupère la valeur actuelle lue par le capteur.
     * 
     * @return la valeur actuelle lue par le capteur-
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
        for (ObserverDeCapteurAsync observerDeCapteur: observersDeCapteurs) {
            observerDeCapteur.update(observerDeCapteur.getObserverDeCapteur().getCapteurAsync());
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

    @Override
    public void lock(){
        this.lock.lock();
    }

    @Override
    public void unlock(){
        for (ObserverDeCapteurAsync observerDeCapteur: this.observersDeCapteurs) {
            int counter = 0;
            if (observerDeCapteur.getObserverDeCapteur().hasRead()) {
                counter++;
            }
            if (counter == observersDeCapteurs.size()) {
                this.lock.unlock();
            }
        }
    }
}
