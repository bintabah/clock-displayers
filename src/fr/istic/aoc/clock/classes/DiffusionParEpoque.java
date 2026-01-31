package fr.istic.aoc.clock.classes;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import fr.istic.aoc.clock.interfaces.AlgoDiffusion;
import fr.istic.aoc.clock.interfaces.Capteur;
import fr.istic.aoc.clock.interfaces.ObserverDeCapteurAsync;

public class DiffusionParEpoque implements AlgoDiffusion {
    private Capteur capteur;
    private int currentEpoch;
    private final Map<Integer, Integer> epochToValue;
    private final Map<ObserverDeCapteurAsync, Integer> lastEpochRead;
    private final ThreadLocal<ObserverDeCapteurAsync> currentReader;
    private final Lock lock;

    public DiffusionParEpoque() {
        this.currentEpoch = 0;
        this.lock = new ReentrantLock();
        this.epochToValue = new ConcurrentHashMap<>();
        this.lastEpochRead = new ConcurrentHashMap<>();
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
        lock.lock();
        try {
            this.currentEpoch++;
            this.epochToValue.put(this.currentEpoch, this.capteur.getValue());
            for (ObserverDeCapteurAsync afficheur : this.capteur.getObserverDeCapteurs()) {
                afficheur.update(afficheur.getObserverDeCapteur().getCapteurAsync());
            }
        } finally {
            lock.unlock();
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

            if (reader != null) {
                Integer lastEpoch = lastEpochRead.get(reader);

                if (lastEpoch == null || currentEpoch > lastEpoch) {
                    lastEpochRead.put(reader, currentEpoch);
                    return epochToValue.get(currentEpoch);
                } else {
                    return epochToValue.get(lastEpoch);
                }
            }

            return epochToValue.get(currentEpoch);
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
