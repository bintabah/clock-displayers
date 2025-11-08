package fr.istic.aoc.clock.classes;

import java.util.concurrent.Callable;

import fr.istic.aoc.clock.interfaces.ObserverDeCapteur;

public class Update implements Callable<Integer>{

    private Canal canal;
    private ObserverDeCapteur afficheur;

    public Update(Canal canal, ObserverDeCapteur afficheur){
        this.canal = canal;
        this.afficheur = afficheur;
    }

    @Override
    public Integer call() throws Exception{
        this.canal.getValue(afficheur);
        return 0;
    }
    
}
