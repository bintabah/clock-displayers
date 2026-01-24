package fr.istic.aoc.clock.tests;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Set;
import java.util.concurrent.TimeUnit;

import fr.istic.aoc.clock.classes.Afficheur;
import fr.istic.aoc.clock.classes.Canal;
import fr.istic.aoc.clock.classes.CapteurImpl;
import fr.istic.aoc.clock.classes.Clock;
import fr.istic.aoc.clock.classes.DiffusionAtomique;
import fr.istic.aoc.clock.interfaces.AlgoDiffusion;
import fr.istic.aoc.clock.interfaces.Capteur;
import fr.istic.aoc.clock.interfaces.ObserverDeCapteur;
import fr.istic.aoc.clock.interfaces.ObserverDeCapteurAsync;

/**
 * ClockTest class
 */
public class ClockTest {
    private Set<ObserverDeCapteur> observers;
    private Set<ObserverDeCapteurAsync> canaux;
    private Capteur capteur;
    private AlgoDiffusion algo;
    private Clock clock;

    @BeforeEach
    void setUp() {
        algo = new DiffusionAtomique();
        capteur = new CapteurImpl(algo);
        clock = new Clock(capteur);

        for (int i = 0; i < 4; i++) {
            ObserverDeCapteur a = new Afficheur();
            ObserverDeCapteurAsync c = new Canal(a, capteur);
            canaux.add(c);
            capteur.attach(c);
            observers.add(a);
        }

        algo.configure(capteur);
        clock.start();
        
        try {
            TimeUnit.SECONDS.sleep(15);
            clock.stop();
            TimeUnit.SECONDS.sleep(5);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            fail("Test interrompu: " + e.getMessage());
        }  Thread.currentThread().interrupt();
    }

    @Test
    @DisplayName("Initialisation")
    void getSelection() {
        assertEquals(observers.size(), 4, "Observers must contains 4 Afficheur");
        assertEquals(canaux.size(), 4, "Canaux must contains 4 Canal");
    }

    @Test
    @DisplayName("Initialisation")
    void compareListAtomique() {
        assertEquals()
    }
}