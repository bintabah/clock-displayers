package fr.istic.aoc.clock.classes;

import fr.istic.aoc.clock.interfaces.AlgoDiffusion;
import fr.istic.aoc.clock.interfaces.Capteur;

public class CapteurImpl implements Capteur {

    private AlgoDiffusion algo;

    public CapteurImpl(AlgoDiffusion algo) {
        this.algo = algo;
    }
}
