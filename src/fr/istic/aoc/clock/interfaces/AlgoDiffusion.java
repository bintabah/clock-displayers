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