package fr.istic.aoc.clock.classes;

import java.util.concurrent.Callable;

import fr.istic.aoc.clock.interfaces.CapteurAsync;
import fr.istic.aoc.clock.interfaces.ObserverDeCapteur;

public class Update implements Callable<Integer> {

    private ObserverDeCapteur afficheur;
    private CapteurAsync capteur;

    public Update(ObserverDeCapteur afficheur, CapteurAsync capteur){
        this.afficheur = afficheur;
        this.capteur = capteur;
    }

    @Override
    public Integer call() throws Exception{
        this.afficheur.update(this.capteur);
        return 0;
    }

    public ObserverDeCapteur getObserverDeCapteur(){
        return this.getObserverDeCapteur();
    }
}