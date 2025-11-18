package fr.istic.aoc.clock.classes;

import java.util.List;
import fr.istic.aoc.clock.interfaces.AlgoDiffusion;
import fr.istic.aoc.clock.interfaces.Capteur;
import fr.istic.aoc.clock.interfaces.ObserverDeCapteurAsync;
public class DiffusionAtomique implements AlgoDiffusion {

    private Capteur capteur;

    public DiffusionAtomique() {
        //
    }
    
    @Override
    public void configure(Capteur capteur) {
        this.capteur = capteur;
    }

    @Override
    public void execute() {
        List<ObserverDeCapteurAsync> afficheurs = this.capteur.getObserverDeCapteurs();
        this.capteur.lock();
        
        for (ObserverDeCapteurAsync afficheur: afficheurs) {
            afficheur.update(afficheur.getObserverDeCapteur().getCapteurAsync());
            this.valueRead(afficheur);
            // à modifier après car update retournera un future vue que la liste des observers sont les cannaux
        }

        this.capteur.unlock();
    }

    @Override
    public void valueRead(ObserverDeCapteurAsync afficheur) {
        afficheur.getObserverDeCapteur().setRead(true);
    }
}
