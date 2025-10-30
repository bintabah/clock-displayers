package fr.istic.aoc.clock.classes;

import java.util.concurrent.Callable;

import fr.istic.aoc.clock.interfaces.Capteur;
import fr.istic.aoc.clock.interfaces.ObserverDeCapteur;

public class Update implements Callable<Integer>{

    private ObserverDeCapteur afficheur;
    private Capteur capteur;

    public Update(ObserverDeCapteur afficheur, Capteur capteur){

        this.afficheur = afficheur;
        this.capteur = capteur;
    }

    @Override
    public Integer call() throws Exception{
        // c'est ce call là qui va appeler le update qui est dans afficheur qui représentera la première phase de GetValue().
        afficheur.update(capteur);
        // Je suppose qu'on doit un Integer. Mais je crois que dans ce cas c'est negligeable.
        return 0;
    }
    
}
