package fr.istic.aoc.clock.tests;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.TimeUnit;

import fr.istic.aoc.clock.classes.Afficheur;
import fr.istic.aoc.clock.classes.Canal;
import fr.istic.aoc.clock.classes.CapteurImpl;
import fr.istic.aoc.clock.classes.Clock;
import fr.istic.aoc.clock.classes.DiffusionAtomique;
import fr.istic.aoc.clock.classes.DiffusionParEpoque;
import fr.istic.aoc.clock.classes.DiffusionSequentielle;
import fr.istic.aoc.clock.interfaces.AlgoDiffusion;
import fr.istic.aoc.clock.interfaces.Capteur;
import fr.istic.aoc.clock.interfaces.ObserverDeCapteur;
import fr.istic.aoc.clock.interfaces.ObserverDeCapteurAsync;

/**
 * Tests simplifiés pour les stratégies de diffusion.
 * 
 * Ces tests vérifient les propriétés essentielles de chaque stratégie:
 * - DiffusionAtomique: Tous les afficheurs lisent TOUTES les valeurs
 * - DiffusionSequentielle: Tous les afficheurs lisent LES MÊMES valeurs (mais pas forcément toutes)
 * - DiffusionParEpoque: Chaque afficheur lit une SOUS-SUITE des valeurs diffusées
 */
@DisplayName("Tests des stratégies de diffusion")
public class ClockTestSimple {

    private static final int NOMBRE_AFFICHEURS = 4;
    private static final int DUREE_TEST_SECONDS = 20;

    private Set<ObserverDeCapteur> observers;
    private Set<ObserverDeCapteurAsync> canaux;
    private Capteur capteur;
    private AlgoDiffusion algo;
    private Clock clock;

    @BeforeEach
    void setUp() {
        observers = new HashSet<>();
        canaux = new HashSet<>();
    }

    @AfterEach
    void tearDown() {
        for (ObserverDeCapteurAsync canal : canaux) {
            if (canal instanceof Canal) {
                ((Canal) canal).shutdown();
            }
        }
    }

    /**
     * Configure l'infrastructure avec l'algorithme spécifié.
     */
    private void configureAvec(AlgoDiffusion algorithme) {
        this.algo = algorithme;
        this.capteur = new CapteurImpl(algo);

        for (int i = 0; i < NOMBRE_AFFICHEURS; i++) {
            ObserverDeCapteur afficheur = new Afficheur(i + 1);
            ObserverDeCapteurAsync canal = new Canal(afficheur, capteur);
            canaux.add(canal);
            capteur.attach(canal);
            observers.add(afficheur);
        }

        algo.configure(capteur);
        this.clock = new Clock(capteur);
    }

    /**
     * Exécute le test : démarre l'horloge, attend, puis arrête et attend la fin des lectures.
     */
    private void executerTest(int dureeSeconds) throws InterruptedException {
        clock.start();
        TimeUnit.SECONDS.sleep(dureeSeconds);
        clock.stop();
        
        // Attendre que tous les canaux terminent leurs lectures en cours
        for (ObserverDeCapteurAsync canal : canaux) {
            if (canal instanceof Canal) {
                ((Canal) canal).awaitTermination(10, TimeUnit.SECONDS);
            }
        }
    }

    // =====================================================================
    // Tests pour DiffusionAtomique
    // =====================================================================

    @Test
    @DisplayName("Atomique: Tous les afficheurs lisent TOUTES les valeurs")
    void testAtomiqueTousLissentTout() throws InterruptedException {
        configureAvec(new DiffusionAtomique());
        executerTest(DUREE_TEST_SECONDS);

        Set<Integer> valeursDiffusees = capteur.getValueSpread();
        assertFalse(valeursDiffusees.isEmpty(), "Le capteur doit avoir diffusé des valeurs");

        for (ObserverDeCapteur observer : observers) {
            Afficheur afficheur = (Afficheur) observer;
            Set<Integer> valeursLues = afficheur.getValuesRead();

            assertFalse(valeursLues.isEmpty(), "L'afficheur doit avoir lu des valeurs");
            assertEquals(valeursDiffusees, valeursLues,
                "Avec DiffusionAtomique: L(i) = V (chaque afficheur lit TOUTES les valeurs)");
        }
    }

    // =====================================================================
    // Tests pour DiffusionSequentielle
    // =====================================================================

    @Test
    @DisplayName("Séquentielle: Tous les afficheurs lisent LES MÊMES valeurs")
    void testSequentielleTousLisentPareil() throws InterruptedException {
        configureAvec(new DiffusionSequentielle());
        executerTest(DUREE_TEST_SECONDS);

        Set<Integer> valeursDiffusees = capteur.getValueSpread();
        assertFalse(valeursDiffusees.isEmpty(), "Le capteur doit avoir diffusé des valeurs");

        Set<Integer> valeursReference = null;
        for (ObserverDeCapteur observer : observers) {
            Afficheur afficheur = (Afficheur) observer;
            Set<Integer> valeursLues = afficheur.getValuesRead();

            if (valeursReference == null) {
                valeursReference = new HashSet<>(valeursLues);
            } else {
                assertEquals(valeursReference, valeursLues,
                    "Avec DiffusionSequentielle: ∀i,j: L(i) = L(j) (tous lisent la même chose)");
            }
        }
    }

    @Test
    @DisplayName("Séquentielle: Des valeurs peuvent être perdues")
    void testSequentielleValeursPertes() throws InterruptedException {
        configureAvec(new DiffusionSequentielle());
        executerTest(DUREE_TEST_SECONDS);

        Set<Integer> valeursDiffusees = capteur.getValueSpread();
        Set<Integer> valeursLues = ((Afficheur) observers.iterator().next()).getValuesRead();

        assertTrue(valeursLues.size() <= valeursDiffusees.size(),
            "Avec DiffusionSequentielle: L ⊆ V (certaines valeurs peuvent être perdues)");
        assertTrue(valeursDiffusees.containsAll(valeursLues),
            "Toutes les valeurs lues doivent exister dans les valeurs diffusées");
    }

    // =====================================================================
    // Tests pour DiffusionParEpoque
    // =====================================================================

    @Test
    @DisplayName("Époque: Chaque afficheur lit une SOUS-SUITE des valeurs")
    void testEpoqueSousSuite() throws InterruptedException {
        configureAvec(new DiffusionParEpoque());
        executerTest(DUREE_TEST_SECONDS);

        Set<Integer> valeursDiffusees = capteur.getValueSpread();
        assertFalse(valeursDiffusees.isEmpty(), "Le capteur doit avoir diffusé des valeurs");

        for (ObserverDeCapteur observer : observers) {
            Afficheur afficheur = (Afficheur) observer;
            Set<Integer> valeursLues = afficheur.getValuesRead();

            assertTrue(valeursDiffusees.containsAll(valeursLues),
                "Avec DiffusionParEpoque: L(i) ⊆ V (chaque afficheur lit une sous-suite)");
        }
    }
}
