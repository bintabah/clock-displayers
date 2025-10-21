package fr.istic.aoc.clock.classes;

import fr.istic.aoc.clock.interfaces.AlgoDiffusion;
import fr.istic.aoc.clock.interfaces.Capteur;

public class DiffusionAtomique implements AlgoDiffusion {

    Capteur capteur;

    public DiffusionAtomique(Capteur capteur){
        this.capteur = capteur;
    }
    
    public void configure() {

    }

    public void execute() {

    }
}
