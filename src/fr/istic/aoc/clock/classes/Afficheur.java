package fr.istic.aoc.clock.classes;

import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.logging.Logger;
import fr.istic.aoc.clock.interfaces.CapteurAsync;
import fr.istic.aoc.clock.interfaces.ObserverDeCapteur;

/**
 * Afficheur observant les changements d'un capteur asynchrone.
 */
public class Afficheur implements ObserverDeCapteur {

    private CapteurAsync capteur;
    private Set<Integer> valuesRead;// blockingQueue ?????????????
    private final int id;

    /**
     * @param id identifiant de l'afficheur
     */
    public Afficheur(int id) {
        this.id = id;
        this.valuesRead = new HashSet<>();
    }

    /**
     * Récupère et affiche la valeur du capteur.
     * 
     * @param capteur le capteur notifiant la mise à jour
     */
    @Override
    public void update(CapteurAsync capteur) { 
        try {
            Integer value = capteur.getValue().get();
            if (value != null) {
                Logger.getGlobal().info("Afficheur " + id + " affiche " + value);
                this.valuesRead.add(value);
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        } catch (ExecutionException e) {
            e.printStackTrace();
        }
    }

    /**
     * @return le capteur observé
     */
    public CapteurAsync getCapteurAsync() {
        return this.capteur;
    }

    /**
     * @return les valeurs lues par l'afficheur
     */
    @Override
    public Set<Integer> getValuesRead() {
        return new HashSet<>(valuesRead);
    }

    /**
     * @param canal le capteur à observer
     */
    @Override
    public void setCanal(CapteurAsync canal) {
        this.capteur = canal;
    }
}