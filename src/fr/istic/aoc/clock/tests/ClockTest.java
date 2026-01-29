package fr.istic.aoc.clock.tests;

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
import fr.istic.aoc.clock.classes.DiffusionSequentielle;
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
        observers = new HashSet<>();
        canaux = new HashSet<>();
        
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
    }

    @Test
    @DisplayName("Initialisation")
    void testInitialisation() {
        assertEquals(4, observers.size(), "Le nombre d'observateurs doit être 4");
        assertEquals(4, canaux.size(), "Le nombre de canaux doit être 4");
        assertTrue(capteur.getObserverDeCapteurs().containsAll(canaux), "Tous les canaux doivent être attachés au capteur");
        
        for (ObserverDeCapteur observer : observers) {
            Afficheur afficheur = (Afficheur) observer;
            assertNotNull(afficheur.getCapteurAsync(), "Chaque afficheur doit avoir un canal configuré");
            assertTrue(afficheur.getValuesRead().isEmpty(), "Les valeurs lues doivent être vides à l'initialisation");
        }
        
        Set<Object> canauxUniques = new HashSet<>();
        observers.forEach(obs -> canauxUniques.add(((Afficheur) obs).getCapteurAsync()));
        assertEquals(4, canauxUniques.size(), "Chaque observateur doit avoir un canal unique");
        
        assertEquals(0, capteur.getValue(), "La valeur initiale du capteur doit être 0");
        assertTrue(capteur.getValueSpread().isEmpty(), "Aucune valeur ne doit avoir été diffusée à l'initialisation");
        
        assertDoesNotThrow(() -> algo.getValue(), "L'algorithme doit être configuré");
    }

    @Test
    @DisplayName("Test for diffusion atomique")
    void testDiffusionAtomique() throws InterruptedException {
        clock.start();
        TimeUnit.SECONDS.sleep(15);
        clock.stop();
        TimeUnit.SECONDS.sleep(5);

        Set<Integer> valeursDiffusees = capteur.getValueSpread();
        assertFalse(valeursDiffusees.isEmpty(), "Le capteur doit avoir diffusé des valeurs");

        int counter = 1;

        for (ObserverDeCapteur observer : observers) {
            Afficheur afficheur = (Afficheur) observer;
            Set<Integer> valeursLues = afficheur.getValuesRead();
            
            assertFalse(valeursLues.isEmpty(), "L'afficheur " + counter + " doit avoir lu des valeurs");
            assertEquals(valeursDiffusees, valeursLues,
                "Avec la diffusion atomique, l'afficheur " + counter + "doit lire toutes les valeurs diffusées");
            counter++;
        }

        int nombreValeursAttendu = valeursDiffusees.size();
        for (ObserverDeCapteur observer : observers) {
            Afficheur afficheur = (Afficheur) observer;
            assertEquals(nombreValeursAttendu, afficheur.getValuesRead().size(),
                "Tous les afficheurs doivent avoir lu le même nombre de valeurs");
        }
    }

    // @Test
    // @DisplayName("Test pour diffusion séquentielle")
    // void testDiffusionSequentielle() throws InterruptedException {
    //     // Setup avec DiffusionSequentielle
    //     algo = new DiffusionSequentielle();
    //     capteur = new CapteurImpl(algo);
    //     algo.configure(capteur);
    //     clock = new Clock(capteur);
        
    //     // Réattacher les observateurs
    //     for (ObserverDeCapteurAsync canal : canaux) {
    //         capteur.attach(canal);
    //     }
        
    //     clock.start();
    //     TimeUnit.SECONDS.sleep(60);
    //     clock.stop();
    //     TimeUnit.SECONDS.sleep(60);

    //     Set<Integer> valeursDiffusees = capteur.getValueSpread();
    //     assertFalse(valeursDiffusees.isEmpty(), "Le capteur doit avoir diffusé des valeurs");

    //     // 1. Vérifier que tous les afficheurs ont lu la même valeur à chaque époque
    //     Set<Integer> valeursLuesParTous = null;
    //     for (ObserverDeCapteur observer : observers) {
    //         Afficheur afficheur = (Afficheur) observer;
    //         Set<Integer> valeursLues = afficheur.getValuesRead();
            
    //         if (valeursLuesParTous == null) {
    //             valeursLuesParTous = new HashSet<>(valeursLues);
    //         } else {
    //             assertEquals(valeursLuesParTous, valeursLues,
    //                 "Tous les afficheurs doivent lire exactement les mêmes valeurs en séquentiel");
    //         }
    //     }

    //     // 2. Vérifier que des valeurs peuvent être perdues (capteur avance sans attendre)
    //     assertTrue(valeursLuesParTous.size() <= valeursDiffusees.size(),
    //         "En séquentiel, certaines valeurs peuvent être perdues");
        
    //     // 3. Vérifier que toutes les valeurs lues existent dans les valeurs diffusées
    //     assertTrue(valeursDiffusees.containsAll(valeursLuesParTous),
    //         "Toutes les valeurs lues doivent exister dans les valeurs diffusées");
    // }
}