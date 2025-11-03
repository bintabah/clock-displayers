package fr.istic.aoc.clock.classes;

import java.util.List;

import fr.istic.aoc.clock.interfaces.AlgoDiffusion;
import fr.istic.aoc.clock.interfaces.Capteur;
import fr.istic.aoc.clock.interfaces.ObserverDeCapteur;

public class DiffusionAtomique implements AlgoDiffusion {

    Capteur capteur;

    public DiffusionAtomique(){}
    
    public void configure(Capteur capteur) {
        this.capteur = capteur;
    }

    public void execute() {
        List<ObserverDeCapteur> observateurs = this.capteur.getObserverDeCapteurs();
        this.capteur.lock();

        for (ObserverDeCapteur observateur : observateurs){
            // à modifier après car update retournera un future vue que la liste des observers sont les cannaux.
            observateur.update(capteur);
        }

        this.capteur.unlock();
    }
}
