package fr.istic.aoc.clock.tests;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.HashSet;
import java.util.Set;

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

        // Configuration de l'algorithme
        algo.configure(capteur);
    }

    @Test
    @DisplayName("Initialisation")
    void testInitialisation() {
        assertEquals(4, observers.size(), "Le nombre d'observateurs doit être 4");
        assertEquals(4, canaux.size(), "Le nombre de canaux doit être 4");
        
        // Vérification que le capteur a bien les 4 observateurs attachés
        Set<ObserverDeCapteurAsync> observateursDuCapteur = capteur.getObserverDeCapteurs();
        assertEquals(4, observateursDuCapteur.size(), "Le capteur doit avoir 4 observateurs attachés");
        assertTrue(observateursDuCapteur.containsAll(canaux), "Tous les canaux doivent être attachés au capteur"); //
        
        // Vérification que chaque Afficheur a un canal configuré
        for (ObserverDeCapteur observer : observers) {
            Afficheur afficheur = (Afficheur) observer;
            assertNotNull(afficheur.getCapteurAsync(), "Chaque afficheur doit avoir un canal configuré");
        }
        
        // Vérification que chaque Canal a un observateur configuré
        for (ObserverDeCapteurAsync canal : canaux) {
            Canal c = (Canal) canal;
            assertNotNull(c.getObserverDeCapteur(), "Chaque canal doit avoir un observateur configuré");
            assertTrue(observers.contains(c.getObserverDeCapteur()), "L'observateur du canal doit être dans la liste des observateurs");
        }
        
        // Vérification que les valeurs initiales des Afficheurs sont vides
        for (ObserverDeCapteur observer : observers) {
            Afficheur afficheur = (Afficheur) observer;
            Set<Integer> valuesRead = afficheur.getValuesRead();
            assertNotNull(valuesRead, "L'ensemble des valeurs lues ne doit pas être null");
            assertTrue(valuesRead.isEmpty(), "L'ensemble des valeurs lues doit être vide à l'initialisation");
        }
        
        // Vérification que l'algorithme est bien configuré
        assertNotNull(algo, "L'algorithme de diffusion doit être initialisé");
        assertDoesNotThrow(() -> algo.getValue(), "L'algorithme doit être configuré et ne pas lever d'exception");
        
        // Vérification que le capteur et la clock sont bien initialisés
        assertNotNull(capteur, "Le capteur doit être initialisé");
        assertNotNull(clock, "La clock doit être initialisée");
        assertNotNull(capteur, "Le capteur implémentation doit être initialisé");
        
        // Vérification que tous les objets sont des instances correctes
        assertTrue(algo instanceof DiffusionAtomique, "L'algorithme doit être une instance de DiffusionAtomique");
        assertTrue(capteur instanceof CapteurImpl, "Le capteur doit être une instance de CapteurImpl");
        
        for (ObserverDeCapteur observer : observers) {
            assertTrue(observer instanceof Afficheur, "Chaque observateur doit être une instance d'Afficheur");
        }
        
        for (ObserverDeCapteurAsync canal : canaux) {
            assertTrue(canal instanceof Canal, "Chaque canal doit être une instance de Canal");
        }
        
        // Vérification de l'unicité des observateurs et canaux
        Set<Object> canauxDesObservateurs = new HashSet<>();
        for (ObserverDeCapteur observer : observers) {
            Afficheur afficheur = (Afficheur) observer;
            canauxDesObservateurs.add(afficheur.getCapteurAsync());
        }
        assertEquals(4, canauxDesObservateurs.size(), "Chaque observateur doit avoir un canal unique");
        
        // Vérification de la valeur initiale du capteur
        assertEquals(0, capteur.getValue(), "La valeur initiale du capteur doit être 0");
        
        // Vérification que les sets de valeurs du capteur sont initialisés
        assertNotNull(capteur.getObserverDeCapteurs(), "Le set d'observateurs du capteur ne doit pas être null");
        assertNotNull(capteur.getValueSpread(), "Le set de valeurs diffusées du capteur ne doit pas être null");
        assertTrue(capteur.getValueSpread().isEmpty(), "Le set de valeurs diffusées doit être vide à l'initialisation");
    }
}