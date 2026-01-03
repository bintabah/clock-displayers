package fr.istic.aoc.clock.classes;

import java.util.HashSet;
import java.util.Set;

import fr.istic.aoc.clock.interfaces.AlgoDiffusion;
import fr.istic.aoc.clock.interfaces.Capteur;
import fr.istic.aoc.clock.interfaces.ObserverDeCapteurAsync;

public class DiffusionSequentielle implements AlgoDiffusion {
    private Capteur capteur;
    private Set<ObserverDeCapteurAsync> afficheurs;

    public DiffusionSequentielle() {
        //
    }
    
    @Override
    public void configure(Capteur capteur) {
        this.capteur = capteur;
    }

    @Override
    public void execute() {
        this.capteur.lock();
        this.afficheurs = new HashSet<>(this.capteur.getObserverDeCapteurs());
        
        for (ObserverDeCapteurAsync afficheur: afficheurs) {
            afficheur.update(afficheur.getObserverDeCapteur().getCapteurAsync());
        }
    }

    @Override
    public void valueRead(ObserverDeCapteurAsync afficheur) {
        this.afficheurs.remove(afficheur);
        if (this.afficheurs.isEmpty()) {
            this.capteur.unlock();
        }
    }
}