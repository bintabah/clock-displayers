package fr.istic.aoc.clock.classes;

import fr.istic.aoc.clock.interfaces.Capteur;
import fr.istic.aoc.clock.interfaces.ObserverDeCapteurAsync;

public class Clock {

    private Capteur capteur;
    private boolean active;

    public Clock(Capteur capteur){
        this.capteur = capteur;
        this.active = false;
    }

    public void start(){
        this.active = true;
    }

    public void stop() {
        this.active = false;
        for (ObserverDeCapteurAsync observer : capteur.getObserverDeCapteurs()) {
            observer.shutdown();
        }
    }

    public boolean isActive () {
        return this.active;
    }
}