package fr.istic.aoc.clock.classes;

import java.util.HashSet;
import java.util.Set;

import fr.istic.aoc.clock.interfaces.AlgoDiffusion;
import fr.istic.aoc.clock.interfaces.Capteur;
import fr.istic.aoc.clock.interfaces.ObserverDeCapteurAsync;

public class DiffusionSequentielle implements AlgoDiffusion {
    private Capteur capteur;
    private Set<ObserverDeCapteurAsync> afficheurs;
    private Integer valueCopy;

    public DiffusionSequentielle() {
        //
    }
    
    @Override
    public synchronized void configure(Capteur capteur) {
        this.capteur = capteur;
        this.valueCopy = capteur.getValue();
    }

    @Override
    public synchronized void execute() {
        if (this.afficheurs == null || this.afficheurs.isEmpty()) {
            this.valueCopy = this.capteur.getValue();
            this.afficheurs = new HashSet<>(this.capteur.getObserverDeCapteurs());
            
            for (ObserverDeCapteurAsync afficheur: afficheurs) {
                afficheur.update(afficheur.getObserverDeCapteur().getCapteurAsync());
            }
        }
    }

    @Override
    public synchronized void valueRead(ObserverDeCapteurAsync afficheur) {
        if (this.afficheurs != null) {
            this.afficheurs.remove(afficheur);
        }
    }

    @Override
    public synchronized Integer getValue() {
        return this.valueCopy;
    }
}