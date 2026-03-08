package fr.istic.aoc.clock.classes;

import java.util.HashSet;
import java.util.Set;
import fr.istic.aoc.clock.interfaces.AlgoDiffusion;
import fr.istic.aoc.clock.interfaces.Capteur;
import fr.istic.aoc.clock.interfaces.ObserverDeCapteurAsync;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/**
 * Stratégie de diffusion atomique garantissant qu'aucun tick ne s'effectue
 * tant que tous les observateurs n'ont pas lu la valeur courante.
 */
public class DiffusionAtomique implements AlgoDiffusion {
    private Capteur capteur;
    private Set<ObserverDeCapteurAsync> afficheurs;
    private final Lock lock;
    private boolean isreading;

    /**
     * Constructeur par défaut.
     */
    public DiffusionAtomique() {
        this.lock = new ReentrantLock();
        this.isreading = false;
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
            throw new IllegalStateException("DiffusionAtomique not configured");
        }
        this.capteur.lock();
        this.afficheurs = new HashSet<>(this.capteur.getObserverDeCapteurs());
        this.isreading = true;
        for (ObserverDeCapteurAsync afficheur : afficheurs) {
            afficheur.update(afficheur.getObserverDeCapteur().getCapteurAsync());
        }
    }

    /**
     * Notifie qu'un afficheur a lu la valeur.
     * @param afficheur observateur ayant lu
     */
    @Override
    public void valueRead(ObserverDeCapteurAsync afficheur) {
        if (this.capteur == null) {
            throw new IllegalStateException("DiffusionAtomique not configured");
        }
        lock.lock();
        try {
            if (this.afficheurs != null) {
                this.afficheurs.remove(afficheur);
                if (this.afficheurs.isEmpty()) {
                    this.isreading = false;
                }
            }
        } finally {
            lock.unlock();
        }
    }

    /**
     * Retourne la valeur courante du capteur.
     * @return valeur courante
     */
    @Override
    public Integer getValue() {
        if (this.capteur == null) {
            throw new IllegalStateException("DiffusionAtomique not configured");
        }
        lock.lock();
        try {
            return this.capteur.getValue();
        } finally {
            lock.unlock();
        }
    }

    /**
     * Indique si une lecture est en cours.
     * @return vrai si lecture en cours, faux sinon
     */
    @Override
    public boolean isReading() {/// Changement de non ??????
        lock.lock();
        try {
            return this.isreading;
        } finally {
            lock.unlock();
        }
    }
}