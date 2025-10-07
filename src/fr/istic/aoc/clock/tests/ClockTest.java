package fr.istic.aoc.clock.tests;

import fr.istic.aoc.clock.classes.Afficheur;
import fr.istic.aoc.clock.classes.Canal;
import fr.istic.aoc.clock.classes.CapteurImpl;
import fr.istic.aoc.clock.classes.DiffusionAtomique;
import fr.istic.aoc.clock.interfaces.AlgoDiffusion;
import fr.istic.aoc.clock.interfaces.Capteur;
import fr.istic.aoc.clock.interfaces.ObserverDeCapteur;

public class ClockTest {

    AlgoDiffusion algo = new DiffusionAtomique();
    Capteur capteur = new CapteurImpl(algo);

    ObserverDeCapteur afficheur1 = new Afficheur();
    ObserverDeCapteur afficheur2 = new Afficheur();
    ObserverDeCapteur afficheur3 = new Afficheur();
    ObserverDeCapteur afficheur4 = new Afficheur();

    Canal canal1 = new Canal();
    Canal canal2 = new Canal();
    Canal canal3 = new Canal();
    Canal canal4 = new Canal();
}
