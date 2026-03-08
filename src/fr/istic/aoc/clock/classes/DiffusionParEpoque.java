package fr.istic.aoc.clock.classes;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import java.util.logging.Logger;
import fr.istic.aoc.clock.interfaces.AlgoDiffusion;
import fr.istic.aoc.clock.interfaces.Capteur;
import fr.istic.aoc.clock.interfaces.ObserverDeCapteurAsync;

/**
 * Stratégie de diffusion par époque avec filtrage des valeurs anciennes.
 * Rejette les valeurs déjà lues et les retours en arrière.
 */
public class DiffusionParEpoque implements AlgoDiffusion {
    private Capteur capteur;
    private final Map<ObserverDeCapteurAsync, Integer> lastValueRead;
    private final ThreadLocal<ObserverDeCapteurAsync> currentReader; // to edit
    private final Lock lock;

    /**
     * Constructeur par défaut.
     */
    public DiffusionParEpoque() {
        this.lock = new ReentrantLock();
        this.lastValueRead = new ConcurrentHashMap<>();
        this.currentReader = new ThreadLocal<>();
    }

    /**
     * @param capteur le capteur à utiliser
     */
    @Override
    public void configure(Capteur capteur) {
        this.capteur = capteur;
    }

    /**
     * Notifie tous les observateurs sans blocage du capteur.
     */
    @Override
    public void execute() {
        if (this.capteur == null) {
            throw new IllegalStateException("DiffusionParEpoque not configured");
        }
        
        for (ObserverDeCapteurAsync afficheur : this.capteur.getObserverDeCapteurs()) {
            afficheur.update(afficheur.getObserverDeCapteur().getCapteurAsync());
        }
    }

    /**
     * Enregistre le lecteur courant.
     * 
     * @param afficheur l'observateur lisant la valeur
     */
    @Override
    public void valueRead(ObserverDeCapteurAsync afficheur) {
        if (this.capteur == null) {
            throw new IllegalStateException("DiffusionParEpoque not configured");
        }
        currentReader.set(afficheur);
    }

    /**
     * Retourne la valeur en filtrant les doublons et les retours en arrière.
     * 
     * @return la valeur actuelle ou null si rejetée
     */
    @Override
    public Integer getValue() {
        if (this.capteur == null) {
            throw new IllegalStateException("DiffusionParEpoque not configured");
        }
        lock.lock();
        try {
            ObserverDeCapteurAsync reader = currentReader.get();
            Integer currentValue = this.capteur.getValue();

            if (reader != null) {
                Integer lastValue = lastValueRead.get(reader);

                if (lastValue == null || currentValue > lastValue) {
                    // Nouvelle valeur : on accepte
                    lastValueRead.put(reader, currentValue);
                    return currentValue;
                } else if (currentValue.equals(lastValue)) {
                    // Doublon : notification tardive pour une valeur déjà lue (silencieux)
                    Logger.getGlobal().info("⚠️ Doublon silencieux: " + currentValue + 
                        " (dernière lue: " + lastValue + ") - Ignoré sans rejet");
                    return null;
                } else {
                    // Valeur ancienne (retour en arrière) : VRAI REJET
                    Logger.getGlobal().info("❌ REJET: tentative de lire " + currentValue + 
                        " (dernière lue: " + lastValue + ") - Retour en arrière détecté!");
                    return null;
                }
            }

            return currentValue;
        } finally {
            lock.unlock();
            currentReader.remove();
        }
    }

    /**
     * @return toujours faux pour cette stratégie
     */
    @Override
    public boolean isReading() {
        return false;
    }
}
