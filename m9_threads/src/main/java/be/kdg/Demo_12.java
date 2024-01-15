package be.kdg;

import be.kdg.data.Data;
import be.kdg.model.Spiderman;
import be.kdg.model.SpidermanFactory;
import be.kdg.model.Spidermen;
import be.kdg.threading.SpidermanRunnable;

import java.util.ArrayList;

public class Demo_12 {
    public static void main(String[] args) {
        Spidermen spidermen = new Spidermen(10000);

        //Maak een Runnable-object aan via een lambda: gebruik de factory om 5000 random basisobjecten toe te voegen aan de multiklasse
        Runnable runnableObject = () ->{
            for (int i = 0; i < 5000; i++) {
                Spiderman spiderman = SpidermanFactory.newRandomSpiderman();
                spidermen.add(spiderman);
            }
        };

        //Start 2 threads op met deze Runnable.
        Thread thread1 = new Thread(runnableObject);
        Thread thread2 = new Thread(runnableObject);

        thread1.start();
        thread2.start();

        try {
            thread1.join();
            thread2.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        //Als de threads klaar zijn, vraag je de size op van je multiklasse.
        System.out.println("Na toevoegen door 2 threads met elk 5000 objecten: dictators = " + spidermen.getSize());
    }
}
