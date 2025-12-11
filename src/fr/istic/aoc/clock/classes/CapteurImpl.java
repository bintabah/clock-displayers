package fr.istic.aoc.clock.classes;

import java.util.Set;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

import fr.istic.aoc.clock.interfaces.AlgoDiffusion;
import fr.istic.aoc.clock.interfaces.Capteur;
import fr.istic.aoc.clock.interfaces.ObserverDeCapteurAsync;

public class CapteurImpl implements Capteur {
    private Integer v;
    private AlgoDiffusion algo;
    private Set<ObserverDeCapteurAsync> observersDeCapteurs;
    private final Lock lock;

    /**
     * Constructeur d'un capteur
     * 
     * @param algo
     */
    public CapteurImpl(AlgoDiffusion algo, Set<ObserverDeCapteurAsync> observersDeCapteurs) {
        this.algo = algo;
        this.lock = new ReentrantLock();
        this.observersDeCapteurs = observersDeCapteurs;
        this.v = 0 ;
    }

    public Set<ObserverDeCapteurAsync> getObserverDeCapteurs(){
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
    public Integer getValue(ObserverDeCapteurAsync afficheur) {
        this.algo.valueRead(afficheur);
        return this.v;
    }
    
    /**
     * Effectue un tick du capteur.
     */
    public void tick() {
        v++;
        this.algo.execute();
    }

    @Override
    public void lock(){
        this.lock.lock();
    }

    @Override
    public void unlock(){
        this.lock.unlock();
    }
}