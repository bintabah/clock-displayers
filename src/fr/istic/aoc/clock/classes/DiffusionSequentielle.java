package fr.istic.aoc.clock.classes;

import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

import fr.istic.aoc.clock.interfaces.AlgoDiffusion;
import fr.istic.aoc.clock.interfaces.Capteur;
import fr.istic.aoc.clock.interfaces.ObserverDeCapteurAsync;

public class DiffusionSequentielle implements AlgoDiffusion {
    private Capteur capteur;
    private Set<ObserverDeCapteurAsync> afficheurs;
    private Integer valueCopy;
    private final Lock lock;

    public DiffusionSequentielle() {
        this.lock = new ReentrantLock();
    }
    
    @Override
    public void configure(Capteur capteur) {
        this.capteur = capteur;
    }

    @Override
    public void execute() {
        if (this.capteur == null) {
            throw new IllegalStateException("DiffusionSequentielle not configured");
        }
        lock.lock();
        try {
            if (this.afficheurs == null || this.afficheurs.isEmpty()) {
                this.valueCopy = this.capteur.getValue();
                this.afficheurs = new HashSet<>(this.capteur.getObserverDeCapteurs());

                for (ObserverDeCapteurAsync afficheur: afficheurs) {
                    afficheur.update(afficheur.getObserverDeCapteur().getCapteurAsync());
                }
            }
        } finally {
            lock.unlock();
        }
    }

    @Override
    public void valueRead(ObserverDeCapteurAsync afficheur) {
        lock.lock();
        try {
            if (this.afficheurs != null) {
                this.afficheurs.remove(afficheur);
            }
        } finally {
            lock.unlock();
        }
    }

    @Override
    public Integer getValue() {
        lock.lock();
        try {
            return this.valueCopy;
        } finally {
            lock.unlock();
        }
    }
    @Override
    public boolean isReading() {
        return false; 
    }
}