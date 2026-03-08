package fr.istic.aoc.clock.classes;

import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
import java.util.logging.Logger;

import fr.istic.aoc.clock.interfaces.AlgoDiffusion;
import fr.istic.aoc.clock.interfaces.Capteur;
import fr.istic.aoc.clock.interfaces.ObserverDeCapteurAsync;

/**
 * Implémentation d'un capteur avec stratégie de diffusion configurable.
 * Gère les observateurs et diffuse les valeurs selon l'algorithme choisi.
 */
public class CapteurImpl implements Capteur {
    private Integer v;
    private AlgoDiffusion strategie;
    private Set<ObserverDeCapteurAsync> observersDeCapteurs;
    private final ReentrantLock lock;
    private Set<Integer> records;

    /**
     * Constructeur d'un capteur
     * 
     * @param strategie la stratégie de diffusion à utiliser
     */
    public CapteurImpl(AlgoDiffusion strategie) {
        this.strategie = strategie;
        this.lock = new ReentrantLock();
        this.observersDeCapteurs = new HashSet<>();
        this.v = 0;

        this.records = new HashSet<>();
    }

    /**
     * Retourne la liste des observateurs.
     * @return l'ensemble des observateurs attachés au capteur
     */
    public Set<ObserverDeCapteurAsync> getObserverDeCapteurs() {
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
        this.strategie.valueRead(afficheur);
        return this.strategie.getValue();
    }

    /**
     * Incrémente la valeur du capteur et notifie la stratégie.
     */
    public void tick() {
        if (this.lock.isLocked() && !this.strategie.isReading()) {
            this.unlock();
        }
        if (!this.lock.isLocked()) {
            v++;
            Logger.getGlobal().info("C: " + v);
            this.records.add(v);
            this.strategie.execute();
        }
    }

    @Override
    /**
     * Retourne l'ensemble des valeurs diffusées par le capteur.
     */
    public Set<Integer> getValueSpread() {
        return new HashSet<>(records);
    }

    @Override
    /**
     * Verrouille le capteur.
     */
    public void lock() {
        this.lock.lock();
    }

    @Override
    /**
     * Déverrouille le capteur.
     */
    public void unlock() {
        this.lock.unlock();
    }
}