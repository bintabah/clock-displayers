package fr.istic.aoc.clock.classes;

import java.util.concurrent.Callable;
import fr.istic.aoc.clock.interfaces.Capteur;
import fr.istic.aoc.clock.interfaces.ObserverDeCapteurAsync;

/**
 * Tâche asynchrone pour récupérer la valeur d'un capteur.
 */
public class GetValue implements Callable<Integer> {

    private Capteur capteur;
    private ObserverDeCapteurAsync afficheur;

    /**
     * @param capteur le capteur source
     * @param afficheur l'observateur demandant la valeur
     */
    public GetValue(Capteur capteur, ObserverDeCapteurAsync afficheur) {
        this.capteur = capteur;
        this.afficheur = afficheur;
    }

    /**
     * @return la valeur du capteur
     * @throws Exception si une erreur survient lors de la lecture
     */
    @Override
    public Integer call() throws Exception {
        return this.capteur.getValue(this.afficheur);
    }
}