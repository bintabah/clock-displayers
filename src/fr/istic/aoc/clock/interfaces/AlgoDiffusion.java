package fr.istic.aoc.clock.interfaces;

public interface AlgoDiffusion {

    /**
     * Configure les ressources ou paramètres nécessaires avant l'exécution.
     */
    void configure(Capteur Capteur);

    /**
     * Démarre le processus de diffusion des mises à jour.
     */
    void execute();

    void valueRead(ObserverDeCapteurAsync afficheur);
}