package fr.istic.aoc.clock.classes;

import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.logging.Logger;
import fr.istic.aoc.clock.interfaces.CapteurAsync;
import fr.istic.aoc.clock.interfaces.ObserverDeCapteur;

public class Afficheur implements ObserverDeCapteur {

    private CapteurAsync capteur;
    private Set<Integer> valuesRead;
    private final int id;

    public Afficheur(int id) {
        this.id = id;
        this.valuesRead = new HashSet<>();
    }

    /**
     * Méthode appelée lorsque le capteur notifie une mise à jour.
     * 
     * @param capteur le capteur qui notifie la mise à jour
     */
    @Override
    public void update(CapteurAsync capteur) { 
        try {
            Integer value = capteur.getValue().get();
            // Filtrage des valeurs anciennes (estampillage)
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

    public CapteurAsync getCapteurAsync() {
        return this.capteur;
    }

    @Override
    public Set<Integer> getValuesRead() {
        return new HashSet<>(valuesRead);
    }

    // Zone de rupture
    @Override
    public void setCanal(CapteurAsync canal) {
        this.capteur = canal;
    }
}