package be.kdg;

import be.kdg.data.Data;
import be.kdg.model.Spiderman;
import be.kdg.model.SpidermanFactory;
import be.kdg.model.Spidermen;

import java.util.ArrayList;

public class Demo_12 {
    public static void main(String[] args) {
        Spidermen spidermen = new Spidermen(10000);

        Runnable runnableObject = () ->{
            for (int i = 0; i < 5000; i++) {
                Spiderman spiderman = SpidermanFactory.newRandomSpiderman();
                spidermen.add(spiderman);
            }
        };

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

        System.out.println("Na toevoegen door 2 threads met elk 5000 objecten: dictators = " + spidermen.getSize());
    }
}
