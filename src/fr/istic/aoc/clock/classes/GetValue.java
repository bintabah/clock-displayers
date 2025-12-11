package fr.istic.aoc.clock.classes;

import java.util.concurrent.Callable;
import fr.istic.aoc.clock.interfaces.Capteur;
import fr.istic.aoc.clock.interfaces.ObserverDeCapteurAsync;

public class GetValue implements Callable<Integer> {

    private Capteur capteur;
    private ObserverDeCapteurAsync afficheur;

    public GetValue(Capteur capteur, ObserverDeCapteurAsync afficheur) {
        this.capteur = capteur;
        this.afficheur = afficheur;
    }

    @Override
    public Integer call() throws Exception {
        return this.capteur.getValue(this.afficheur);
    }
}