package fr.istic.aoc.clock.classes;

import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
import java.util.logging.Logger;

import fr.istic.aoc.clock.interfaces.AlgoDiffusion;
import fr.istic.aoc.clock.interfaces.Capteur;
import fr.istic.aoc.clock.interfaces.ObserverDeCapteurAsync;

public class CapteurImpl implements Capteur {
    private Integer v;
    private AlgoDiffusion algo;
    private Set<ObserverDeCapteurAsync> observersDeCapteurs;
    private final ReentrantLock lock;
    private Set<Integer> records;

    /**
     * Constructeur d'un capteur
     * 
     * @param algo
     */
    public CapteurImpl(AlgoDiffusion algo) {
        this.algo = algo;
        this.lock = new ReentrantLock();
        this.observersDeCapteurs = new HashSet<>();
        this.v = 0 ;

        this.records = new HashSet<>();
    }

    public Set<ObserverDeCapteurAsync> getObserverDeCapteurs(){
        return new HashSet<>(this.observersDeCapteurs);
    }

    /**
     * Récupère la valeur actuelle du capteur sans side-effect.
     * 
     * @return la valeur actuelle
     */
    @Override
    public Integer getValue() {
        return this.v;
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
     * Délègue à la stratégie le choix de la valeur à retourner.
     * 
     * @param afficheur l'observateur qui lit la valeur
     * @return la valeur déterminée par la stratégie
     */
    public Integer getValue(ObserverDeCapteurAsync afficheur) {
        this.algo.valueRead(afficheur);
        return this.algo.getValue();
    }
    
    /**
     * Effectue un tick du capteur.
     */
    public void tick() {
        if (this.lock.isLocked() && !this.algo.isReading()) {
            this.unlock();
            }
        if (!this.lock.isLocked()) {
            v++;
            Logger.getGlobal().info("C: " + v);
            this.records.add(v);
            this.algo.execute(); 
        }

    }

    @Override
    public Set<Integer> getValueSpread() {
        return new HashSet<>(records);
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