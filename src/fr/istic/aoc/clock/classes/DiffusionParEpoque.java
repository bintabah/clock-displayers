package fr.istic.aoc.clock.classes;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import java.util.logging.Logger;
import fr.istic.aoc.clock.interfaces.AlgoDiffusion;
import fr.istic.aoc.clock.interfaces.Capteur;
import fr.istic.aoc.clock.interfaces.ObserverDeCapteurAsync;

public class DiffusionParEpoque implements AlgoDiffusion {
    private Capteur capteur;
    private final Map<ObserverDeCapteurAsync, Integer> lastValueRead;
    private final ThreadLocal<ObserverDeCapteurAsync> currentReader; // to edit
    private final Lock lock;

    public DiffusionParEpoque() {
        this.lock = new ReentrantLock();
        this.lastValueRead = new ConcurrentHashMap<>();
        this.currentReader = new ThreadLocal<>();
    }

    @Override
    public void configure(Capteur capteur) {
        this.capteur = capteur;
    }

    @Override
    public void execute() {
        if (this.capteur == null) {
            throw new IllegalStateException("DiffusionParEpoque not configured");
        }
        // Notifie tous les observateurs sans blocage
        for (ObserverDeCapteurAsync afficheur : this.capteur.getObserverDeCapteurs()) {
            afficheur.update(afficheur.getObserverDeCapteur().getCapteurAsync());
        }
    }

    @Override
    public void valueRead(ObserverDeCapteurAsync afficheur) {
        if (this.capteur == null) {
            throw new IllegalStateException("DiffusionParEpoque not configured");
        }
        currentReader.set(afficheur);
    }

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

    @Override
    public boolean isReading() {
        return false;
    }
}
