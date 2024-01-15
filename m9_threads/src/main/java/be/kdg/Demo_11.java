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
    private static final int TEST_COUNT = 100;

    public static void main(String[] args) {
        SpidermanCallable spidermanCallableVrouwen = new SpidermanCallable(spiderman -> spiderman.getGender().equals(Gender.WOMAN));
        SpidermanCallable spidermanCallableSingularEarth = new SpidermanCallable(spiderman -> spiderman.getEarth() < 10);
        SpidermanCallable spidermanCallableAliasStartingV = new SpidermanCallable(spiderman -> spiderman.getAlias().toUpperCase().startsWith("V"));

        ExecutorService pool = Executors.newFixedThreadPool(3);
        List<Future<List<Spiderman>>> futures = new ArrayList<>();

        double totalTime = 0;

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

        double averageTime = totalTime / TEST_COUNT;
//        for (Future<List<Spiderman>> spidermanFuture : list) {
//            try {
//                System.out.println(spidermanFuture.get());
//            } catch (InterruptedException | ExecutionException e) {
//                throw new RuntimeException(e);
//            }
//        }
        System.out.printf("3 Futures verzamelen elk %d dictators (gemiddelde uit %d runs): %.1f ms%n", spidermanCallableVrouwen.call().size(), TEST_COUNT, averageTime);

    }
}
