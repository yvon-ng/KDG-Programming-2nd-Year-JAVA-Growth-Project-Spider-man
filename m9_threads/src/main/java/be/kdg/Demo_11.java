package be.kdg;

import be.kdg.model.Gender;
import be.kdg.model.Spiderman;
import be.kdg.threading.SpidermanCallable;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class Demo_11 {
    //global variables
    private static final int TEST_COUNT = 100;

    public static void main(String[] args) {
        //Maak drie XxxCallable objecten; elk krijgt een ander Predicate mee en zal dus een specifieke List aanmaken
        SpidermanCallable spidermanCallableVrouwen = new SpidermanCallable(spiderman -> spiderman.getGender().equals(Gender.WOMAN));
        SpidermanCallable spidermanCallableSingularEarth = new SpidermanCallable(spiderman -> spiderman.getEarth() < 10);
        SpidermanCallable spidermanCallableAliasStartingV = new SpidermanCallable(spiderman -> spiderman.getAlias().toUpperCase().startsWith("V"));

        //Maak gebruik van een fixed threadpool om alle XxxCallable threads parallel te laten uitvoeren.
        ExecutorService pool = Executors.newFixedThreadPool(3);

        //Vang de resultaten op in een Future object.
        List<Future<List<Spiderman>>> futures = new ArrayList<>();

        //Meet de tijd die de threads nodig hadden om hun job te doen
        double totalTime = 0;

        //Doe dit alles in een lus die 100 keer draait (voorzie hiervoor een globale variabele TEST_COUNT)
        for (int i = 0; i < TEST_COUNT; i++) {
            long startTime = System.currentTimeMillis();
            Future<List<Spiderman>> future1 = pool.submit(spidermanCallableVrouwen);
            Future<List<Spiderman>> future2 = pool.submit(spidermanCallableSingularEarth);
            Future<List<Spiderman>> future3 = pool.submit(spidermanCallableAliasStartingV);

            futures.add(future1);
            futures.add(future2);
            futures.add(future3);

            // Wait for all threads to finish
            try {
                for (Future<List<Spiderman>> future : futures) {
                    future.get();
                }
            } catch (InterruptedException | ExecutionException e) {
                e.printStackTrace();
            }

            double endTime = System.currentTimeMillis();
            double executionTime = endTime - startTime;
            totalTime += executionTime;
        }

        pool.shutdown();

        //Toon tenslotte de gemiddelde tijd in millisec.
        double averageTime = totalTime / TEST_COUNT;
        System.out.printf("3 Futures verzamelen elk %d dictators (gemiddelde uit %d runs): %.1f ms%n", spidermanCallableVrouwen.call().size(), TEST_COUNT, averageTime);
    }
}
