package fr.istic.aoc.clock.classes;

import java.util.HashSet;
import java.util.Set;
import fr.istic.aoc.clock.interfaces.AlgoDiffusion;
import fr.istic.aoc.clock.interfaces.Capteur;
import fr.istic.aoc.clock.interfaces.ObserverDeCapteurAsync;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class DiffusionAtomique implements AlgoDiffusion {
    private Capteur capteur;
    private Set<ObserverDeCapteurAsync> afficheurs;
    private final Lock lock;

    private boolean isreading;

    public DiffusionAtomique() {
        this.lock = new ReentrantLock();
        this.isreading = false;
    }
    
    @Override
    public void configure(Capteur capteur) {
        this.capteur = capteur;
    }

    @Override
    public void execute() {
        if (this.capteur == null) {
            throw new IllegalStateException("DiffusionAtomique not configured");
        }
        this.capteur.lock();
        this.afficheurs = new HashSet<>(this.capteur.getObserverDeCapteurs());
        this.isreading = true;
        for (ObserverDeCapteurAsync afficheur: afficheurs) {
            afficheur.update(afficheur.getObserverDeCapteur().getCapteurAsync());
        }
    }

    @Override
    public void valueRead(ObserverDeCapteurAsync afficheur) {
        if (this.capteur == null) {
            throw new IllegalStateException("DiffusionAtomique not configured");
        }
        lock.lock();
        try {
            if (this.afficheurs != null) {
                this.afficheurs.remove(afficheur);
                if(this.afficheurs.isEmpty()){
                    this.isreading = false;
                }
            }
        } finally {
            lock.unlock();
        }
    }

    @Override
    public Integer getValue() {
        if (this.capteur == null) {
            throw new IllegalStateException("DiffusionAtomique not configured");
        }
        lock.lock();
        try {
            return this.capteur.getValue();
        } finally {
            lock.unlock();
        }
    }

    @Override
    public boolean isReading() {
        lock.lock();
        try {
            return this.isreading;
        } finally {
            lock.unlock();
        }
    }
}