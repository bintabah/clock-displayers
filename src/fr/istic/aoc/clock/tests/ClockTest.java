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
 * ClockTest - Tests pour les différentes stratégies de diffusion
 */
public class ClockTest {

    private static final int NOMBRE_AFFICHEURS = 4;
    private static final int DUREE_TEST_SECONDS = 100;
    private static final int DELAI_ARRET_SECONDS = 100;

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

    // // =====================================================================
    // // Tests pour DiffusionAtomique
    // // =====================================================================

    // @Test
    // @DisplayName("Atomique: Initialisation correcte")
    // void testAtomiqueInitialisation() {
    //     configureAvec(new DiffusionAtomique());

    //     assertEquals(NOMBRE_AFFICHEURS, observers.size(), "Le nombre d'observateurs doit être " + NOMBRE_AFFICHEURS);
    //     assertEquals(NOMBRE_AFFICHEURS, canaux.size(), "Le nombre de canaux doit être " + NOMBRE_AFFICHEURS);
    //     assertTrue(capteur.getObserverDeCapteurs().containsAll(canaux),
    //         "Tous les canaux doivent être attachés au capteur");

    //     for (ObserverDeCapteur observer : observers) {
    //         Afficheur afficheur = (Afficheur) observer;
    //         assertNotNull(afficheur.getCapteurAsync(), "Chaque afficheur doit avoir un canal configuré");
    //         assertTrue(afficheur.getValuesRead().isEmpty(), "Les valeurs lues doivent être vides à l'initialisation");
    //     }

    //     Set<Object> canauxUniques = new HashSet<>();
    //     observers.forEach(obs -> canauxUniques.add(((Afficheur) obs).getCapteurAsync()));
    //     assertEquals(NOMBRE_AFFICHEURS, canauxUniques.size(), "Chaque observateur doit avoir un canal unique");

    //     assertEquals(0, capteur.getValue(), "La valeur initiale du capteur doit être 0");
    //     assertTrue(capteur.getValueSpread().isEmpty(), "Aucune valeur ne doit avoir été diffusée à l'initialisation");

    //     assertDoesNotThrow(() -> algo.getValue(), "L'algorithme doit être configuré");
    // }

    // @Test
    // @DisplayName("Atomique: Tous les afficheurs lisent toutes les valeurs diffusées")
    // void testAtomiqueTousLesAfficheursLisentToutesLesValeurs() throws InterruptedException {
    //     configureAvec(new DiffusionAtomique());

    //     clock.start();
    //     TimeUnit.SECONDS.sleep(DUREE_TEST_SECONDS);
    //     clock.stop();
    //     TimeUnit.SECONDS.sleep(DELAI_ARRET_SECONDS);

    //     Set<Integer> valeursDiffusees = capteur.getValueSpread();
    //     assertFalse(valeursDiffusees.isEmpty(), "Le capteur doit avoir diffusé des valeurs");

    //     int counter = 1;
    //     for (ObserverDeCapteur observer : observers) {
    //         Afficheur afficheur = (Afficheur) observer;
    //         Set<Integer> valeursLues = afficheur.getValuesRead();

    //         assertFalse(valeursLues.isEmpty(), "L'afficheur " + counter + " doit avoir lu des valeurs");
    //         assertEquals(valeursDiffusees, valeursLues,
    //             "Avec la diffusion atomique, l'afficheur " + counter + " doit lire toutes les valeurs diffusées");
    //         counter++;
    //     }
    // }

    // @Test
    // @DisplayName("Atomique: Tous les afficheurs ont le même nombre de valeurs")
    // void testAtomiqueMemeNombreDeValeurs() throws InterruptedException {
    //     configureAvec(new DiffusionAtomique());

    //     clock.start();
    //     TimeUnit.SECONDS.sleep(DUREE_TEST_SECONDS);
    //     clock.stop();
    //     TimeUnit.SECONDS.sleep(DELAI_ARRET_SECONDS);

    //     Set<Integer> valeursDiffusees = capteur.getValueSpread();
    //     int nombreValeursAttendu = valeursDiffusees.size();

    //     for (ObserverDeCapteur observer : observers) {
    //         Afficheur afficheur = (Afficheur) observer;
    //         assertEquals(nombreValeursAttendu, afficheur.getValuesRead().size(),
    //             "Tous les afficheurs doivent avoir lu le même nombre de valeurs");
    //     }
    // }

    // =====================================================================
    // Tests pour DiffusionSequentielle
    // =====================================================================

    // @Test
    // @DisplayName("Séquentielle: Initialisation correcte")
    // void testSequentielleInitialisation() {
    //     configureAvec(new DiffusionSequentielle());

    //     assertEquals(NOMBRE_AFFICHEURS, observers.size(), "Le nombre d'observateurs doit être " + NOMBRE_AFFICHEURS);
    //     assertEquals(NOMBRE_AFFICHEURS, canaux.size(), "Le nombre de canaux doit être " + NOMBRE_AFFICHEURS);
    //     assertTrue(capteur.getObserverDeCapteurs().containsAll(canaux),
    //         "Tous les canaux doivent être attachés au capteur");

    //     assertDoesNotThrow(() -> algo.getValue(), "L'algorithme doit être configuré");
    // }

    // @Test
    // @DisplayName("Séquentielle: Tous les afficheurs lisent les mêmes valeurs")
    // void testSequentielleTousLesAfficheursLisentLesMemeValeurs() throws InterruptedException {
    //     configureAvec(new DiffusionSequentielle());

    //     clock.start();
    //     TimeUnit.SECONDS.sleep(DUREE_TEST_SECONDS);
    //     clock.stop();
    //     TimeUnit.SECONDS.sleep(DELAI_ARRET_SECONDS);

    //     Set<Integer> valeursDiffusees = capteur.getValueSpread();
    //     assertFalse(valeursDiffusees.isEmpty(), "Le capteur doit avoir diffusé des valeurs");

    //     Set<Integer> valeursLuesParPremier = null;
    //     for (ObserverDeCapteur observer : observers) {
    //         Afficheur afficheur = (Afficheur) observer;
    //         Set<Integer> valeursLues = afficheur.getValuesRead();

    //         if (valeursLuesParPremier == null) {
    //             valeursLuesParPremier = new HashSet<>(valeursLues);
    //         } else {
    //             assertEquals(valeursLuesParPremier, valeursLues,
    //                 "Tous les afficheurs doivent lire exactement les mêmes valeurs en séquentiel");
    //         }
    //     }
    // }

    // @Test
    // @DisplayName("Séquentielle: Des valeurs peuvent être perdues")
    // void testSequentielleValeursPertes() throws InterruptedException {
    //     configureAvec(new DiffusionSequentielle());

    //     clock.start();
    //     TimeUnit.SECONDS.sleep(DUREE_TEST_SECONDS);
    //     clock.stop();
    //     TimeUnit.SECONDS.sleep(DELAI_ARRET_SECONDS);

    //     Set<Integer> valeursDiffusees = capteur.getValueSpread();
    //     Set<Integer> valeursLues = ((Afficheur) observers.iterator().next()).getValuesRead();

    //     assertTrue(valeursLues.size() <= valeursDiffusees.size(),
    //         "En séquentiel, certaines valeurs peuvent être perdues");
    // }

    // @Test
    // @DisplayName("Séquentielle: Toutes les valeurs lues existent dans les valeurs diffusées")
    // void testSequentielleValeursLuesExistent() throws InterruptedException {
    //     configureAvec(new DiffusionSequentielle());

    //     clock.start();
    //     TimeUnit.SECONDS.sleep(DUREE_TEST_SECONDS);
    //     clock.stop();
    //     TimeUnit.SECONDS.sleep(DELAI_ARRET_SECONDS);

    //     Set<Integer> valeursDiffusees = capteur.getValueSpread();

    //     for (ObserverDeCapteur observer : observers) {
    //         Afficheur afficheur = (Afficheur) observer;
    //         Set<Integer> valeursLues = afficheur.getValuesRead();

    //         assertTrue(valeursDiffusees.containsAll(valeursLues),
    //             "Toutes les valeurs lues doivent exister dans les valeurs diffusées");
    //     }
    // }

    // =====================================================================
    // Tests pour DiffusionParEpoque
    // =====================================================================

    @Test
    @DisplayName("Époque: Initialisation correcte")
    void testEpoqueInitialisation() {
        configureAvec(new DiffusionParEpoque());

        assertEquals(NOMBRE_AFFICHEURS, observers.size(), "Le nombre d'observateurs doit être " + NOMBRE_AFFICHEURS);
        assertEquals(NOMBRE_AFFICHEURS, canaux.size(), "Le nombre de canaux doit être " + NOMBRE_AFFICHEURS);
        assertTrue(capteur.getObserverDeCapteurs().containsAll(canaux),
            "Tous les canaux doivent être attachés au capteur");

        assertDoesNotThrow(() -> algo.getValue(), "L'algorithme doit être configuré");
    }

    @Test
    @DisplayName("Époque: Chaque afficheur lit une sous-suite des valeurs diffusées")
    void testEpoqueValeursLuesSontSousSuite() throws InterruptedException {
        configureAvec(new DiffusionParEpoque());

        clock.start();
        TimeUnit.SECONDS.sleep(DUREE_TEST_SECONDS);
        clock.stop();
        TimeUnit.SECONDS.sleep(DELAI_ARRET_SECONDS);

        Set<Integer> valeursDiffusees = capteur.getValueSpread();
        assertFalse(valeursDiffusees.isEmpty(), "Le capteur doit avoir diffusé des valeurs");

        for (ObserverDeCapteur observer : observers) {
            Afficheur afficheur = (Afficheur) observer;
            Set<Integer> valeursLues = afficheur.getValuesRead();

            assertTrue(valeursDiffusees.containsAll(valeursLues),
                "Les valeurs lues doivent être une sous-suite des valeurs diffusées (L(i) ⊆ V)");
        }
    }

    // @Test
    // @DisplayName("Époque: Les afficheurs peuvent avoir des sous-suites différentes")
    // void testEpoqueAfficheursPeuventAvoirSousSuitesDifferentes() throws InterruptedException {
    //     configureAvec(new DiffusionParEpoque());

    //     clock.start();
    //     TimeUnit.SECONDS.sleep(DUREE_TEST_SECONDS);
    //     clock.stop();
    //     TimeUnit.SECONDS.sleep(DELAI_ARRET_SECONDS);

    //     Set<Integer> valeursDiffusees = capteur.getValueSpread();

    //     for (ObserverDeCapteur observer : observers) {
    //         Afficheur afficheur = (Afficheur) observer;
    //         Set<Integer> valeursLues = afficheur.getValuesRead();

    //         // Chaque afficheur lit une sous-suite (peut être égale ou différente)
    //         assertTrue(valeursDiffusees.containsAll(valeursLues),
    //             "Chaque L(i) doit être une sous-suite de V");
    //     }
    // }

    // @Test
    // @DisplayName("Époque: Les valeurs anciennes sont filtrées (estampillage)")
    // void testEpoqueValeursAnciennesFiltrees() throws InterruptedException {
    //     configureAvec(new DiffusionParEpoque());

    //     clock.start();
    //     TimeUnit.SECONDS.sleep(DUREE_TEST_SECONDS);
    //     clock.stop();
    //     TimeUnit.SECONDS.sleep(DELAI_ARRET_SECONDS);

    //     Set<Integer> valeursDiffusees = capteur.getValueSpread();

    //     for (ObserverDeCapteur observer : observers) {
    //         Afficheur afficheur = (Afficheur) observer;
    //         Set<Integer> valeursLues = afficheur.getValuesRead();

    //         // Vérifie que toutes les valeurs lues existent dans les valeurs diffusées
    //         // (pas de valeurs "inventées" ou corrompues)
    //         assertTrue(valeursDiffusees.containsAll(valeursLues),
    //             "Toutes les valeurs lues doivent exister dans les valeurs diffusées");
    //     }
    // }

    // @Test
    // @DisplayName("Époque: Le capteur n'est pas bloqué pendant la diffusion")
    // void testEpoqueCapteurNonBloque() throws InterruptedException {
    //     configureAvec(new DiffusionParEpoque());

    //     clock.start();
    //     TimeUnit.SECONDS.sleep(DUREE_TEST_SECONDS);
    //     clock.stop();
    //     TimeUnit.SECONDS.sleep(DELAI_ARRET_SECONDS);

    //     Set<Integer> valeursDiffusees = capteur.getValueSpread();

    //     // En diffusion par époque, le capteur avance sans attendre les lecteurs
    //     // donc il peut y avoir plus de valeurs diffusées que de valeurs lues
    //     for (ObserverDeCapteur observer : observers) {
    //         Afficheur afficheur = (Afficheur) observer;
    //         Set<Integer> valeursLues = afficheur.getValuesRead();

    //         assertTrue(valeursLues.size() <= valeursDiffusees.size(),
    //             "Le nombre de valeurs lues doit être <= au nombre de valeurs diffusées");
    //     }
    // }
}