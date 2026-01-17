package fr.istic.aoc.clock.classes;

import fr.istic.aoc.clock.interfaces.Capteur;
import fr.istic.aoc.clock.interfaces.ObserverDeCapteurAsync;

public class Clock {

    private Capteur capteur;

    public Clock(Capteur capteur){

        this.capteur = capteur;
    }

    public void start(){
        this.capteur.tick();
    }

    public void stop() {
        for (ObserverDeCapteurAsync observer : capteur.getObserverDeCapteurs()) {
            observer.shutdown();
        }
    }
}