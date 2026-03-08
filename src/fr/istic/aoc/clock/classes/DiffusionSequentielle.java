package fr.istic.aoc.clock.classes;

import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

import fr.istic.aoc.clock.interfaces.AlgoDiffusion;
import fr.istic.aoc.clock.interfaces.Capteur;
import fr.istic.aoc.clock.interfaces.ObserverDeCapteurAsync;

/**
 * Stratégie de diffusion séquentielle capturant une copie de la valeur
 * pour permettre au capteur de continuer à évoluer pendant la lecture.
 */
public class DiffusionSequentielle implements AlgoDiffusion {
    private Capteur capteur;
    private Set<ObserverDeCapteurAsync> afficheurs;
    private Integer valueCopy;
    private final Lock lock;

    /**
     * Constructeur par défaut.
     */
    public DiffusionSequentielle() {
        this.lock = new ReentrantLock();
    }

    /**
     * Configure la stratégie en passant le capteur associé.
     * @param capteur le capteur à utiliser
     */
    @Override
    public void configure(Capteur capteur) {
        this.capteur = capteur;
    }

    /**
     * Diffuse la valeur à tous les observateurs.
     */
    @Override
    public void execute() {
        if (this.capteur == null) {
            throw new IllegalStateException("DiffusionSequentielle not configured");
        }
        lock.lock();
        try {
            if (this.afficheurs == null || this.afficheurs.isEmpty()) {
                this.valueCopy = this.capteur.getValue();
                this.afficheurs = new HashSet<>(this.capteur.getObserverDeCapteurs());
                for (ObserverDeCapteurAsync afficheur : afficheurs) {
                    afficheur.update(afficheur.getObserverDeCapteur().getCapteurAsync());
                }
            }
        } finally {
            lock.unlock();
        }
    }

    /**
     * Notifie qu'un afficheur a lu la valeur.
     * @param afficheur observateur ayant lu
     */
    @Override
    public void valueRead(ObserverDeCapteurAsync afficheur) {
        lock.lock();
        try {
            if (this.afficheurs != null) {
                this.afficheurs.remove(afficheur);
            }
        } finally {
            lock.unlock();
        }
    }

    /**
     * Retourne une copie de la valeur diffusée par le capteur.
     * @return valeur copiée
     */
    @Override
    public Integer getValue() {
        lock.lock();
        try {
            return this.valueCopy;
        } finally {
            lock.unlock();
        }
    }

    /**
     * Indique si une lecture est en cours.
     * @return toujours faux (pour cette stratégie)
     */
    @Override
    public boolean isReading() {
        return false;
    }
}