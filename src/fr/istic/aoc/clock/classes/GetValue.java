package fr.istic.aoc.clock.classes;

import java.util.concurrent.Callable;
import fr.istic.aoc.clock.interfaces.Capteur;

public class GetValue implements Callable<Integer> {

    private Capteur capteur;

    public GetValue(Capteur capteur) {
        this.capteur = capteur;
    }

    @Override
    public Integer call() throws Exception {
        return this.capteur.getValue();
    }
}
