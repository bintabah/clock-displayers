package fr.istic.aoc.clock.interfaces;

/**
 * Interface définissant les stratégies de diffusion des valeurs d'un capteur.
 * Permet d'implémenter différents algorithmes de synchronisation entre le capteur et ses observateurs.
 */
public interface AlgoDiffusion {

    /**
     * Configure les ressources ou paramètres nécessaires avant l'exécution.
     * 
     * @param Capteur le capteur à associer à cette stratégie
     */
    void configure(Capteur Capteur);

    /**
     * Démarre le processus de diffusion des mises à jour.
     */
    void execute();

    /**
     * Notifie qu'un observateur a lu une valeur.
     * 
     * @param afficheur l'observateur ayant effectué la lecture
     */
    void valueRead(ObserverDeCapteurAsync afficheur);

    /**
     * Retourne la valeur que l'observateur doit lire.
     * Délégation : atomique retourne v, séquentielle retourne valueCopy.
     * 
     * @return la valeur à lire selon la stratégie
     */
    Integer getValue();

    /**
     * Vérifie si une lecture est en cours.
     * 
     * @return true si une lecture est en cours, false sinon
     */
    boolean isReading();
}