package fr.istic.aoc.clock.classes;

import fr.istic.aoc.clock.interfaces.Capteur;

public class Clock {

    private Capteur capteur;

    public Clock(Capteur capteur){

        this.capteur = capteur;
    }
    public void start(){
        this.capteur.tick();
    }


    public static void main(String[] args) {
        System.out.println("Clock started (Docker + Maven + Java 23)");
    }
}
