package fr.istic.aoc.clock.classes;

import java.lang.invoke.CallSite;
import java.util.Random;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.TimeUnit;

import fr.istic.aoc.clock.interfaces.Capteur;
import fr.istic.aoc.clock.interfaces.ObserverDeCapteur;
import fr.istic.aoc.clock.interfaces.ObserverDeCapteurAsync;

public class Canal implements ObserverDeCapteurAsync ,Capteur {
    
    private ObserverDeCapteur observerDeCapteur;
    private Capteur capteur;
    //private Random random;
    /// Est ce que on attribue à chaque canal son nombre de Thread? Pour qu'il puisse executer les update dans des thread différents
    private final ScheduledExecutorService scheduler;

    public Canal (ObserverDeCapteur observerDeCapteur, Capteur capteur, ExecutorService executorService){

        this.observerDeCapteur = observerDeCapteur;
        this.capteur = capteur;
        this.scheduler = Executors.newScheduledThreadPool(5);
    }
    @Override
    public Future<Integer> update(Capteur capteur){
        // Code proxy capteur sans Active Object

        // if (observerDeCapteur == null){
        //     observerDeCapteur = new Afficheur();
        // }
        // random = new Random();
        // int random = ThreadLocalRandom.current().nextInt(1000, 5000);
        // try {
        //     Thread.sleep(random);
        // } catch (InterruptedException e) {
        //     // TODO Auto-generated catch block
        //     e.printStackTrace();
        // }
        // observerDeCapteur.update(capteur);

        // Code avec active Object

        Callable<Integer> update = new Update(observerDeCapteur, capteur);


        int latence = ThreadLocalRandom.current().nextInt(1000, 5000);
         
        Future<Integer> future = scheduler.schedule(update, latence, TimeUnit.MILLISECONDS);

        return future;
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
