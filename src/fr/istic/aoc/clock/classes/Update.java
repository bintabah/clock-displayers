package fr.istic.aoc.clock.classes;

import java.util.concurrent.Callable;

import fr.istic.aoc.clock.interfaces.CapteurAsync;
import fr.istic.aoc.clock.interfaces.ObserverDeCapteur;

/**
 * Tâche asynchrone pour notifier un observateur.
 */
public class Update implements Callable<Void> {

    private ObserverDeCapteur afficheur;
    private CapteurAsync capteur;

    /**
     * @param afficheur l'observateur à notifier
     * @param capteur le capteur source de la mise à jour
     */
    public Update(ObserverDeCapteur afficheur, CapteurAsync capteur){
        this.afficheur = afficheur;
        this.capteur = capteur;
    }

    /**
     * @return null
     * @throws Exception si une erreur survient lors de la mise à jour
     */
    @Override
    public Void call() throws Exception {
        this.afficheur.update(this.capteur);
        return null;
    }
}