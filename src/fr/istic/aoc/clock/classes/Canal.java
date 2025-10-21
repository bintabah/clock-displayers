package fr.istic.aoc.clock.classes;

import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

import fr.istic.aoc.clock.interfaces.Capteur;
import fr.istic.aoc.clock.interfaces.ObserverDeCapteur;

public class Canal implements ObserverDeCapteur, Capteur {
    
    private ObserverDeCapteur observerDeCapteur;
    private Capteur capteur;
    Random random;

    public Canal (ObserverDeCapteur observerDeCapteur, Capteur capteur){

        this.observerDeCapteur = observerDeCapteur;
        this.capteur = capteur;
    }
    @Override
    public void update(Capteur capteur){

        if (observerDeCapteur == null){
            observerDeCapteur = new Afficheur();
        }
        random = new Random();
        int random = ThreadLocalRandom.current().nextInt(1000, 5000);
        try {
            Thread.sleep(random);
        } catch (InterruptedException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        observerDeCapteur.update(capteur);
    }

    @Override
        public void attach(ObserverDeCapteur observerDeCapteur) {

      //
    }

    public void detach(ObserverDeCapteur observerDeCapteur) {

        //

    }

    @Override
    public Integer getValue() {
        
        return 0;
    }
    
    /**
     * Effectue un tick du capteur.
     */
    public void tick() {
        //
    }
}
