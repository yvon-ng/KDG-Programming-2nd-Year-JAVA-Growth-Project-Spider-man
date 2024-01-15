package be.kdg;

import be.kdg.model.Gender;
import be.kdg.threading.SpidermanRunnable;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Demo_9 {
    //global variable
    private static final int TESTCOUNT = 100;

    public static void main(String[] args) {
        List<Long> executionTimes = new ArrayList<>();
        List<Thread> threads = new ArrayList<>();

        for (int i = 0; i < TESTCOUNT; i++) {

            SpidermanRunnable spidermanRunnableFilteredByGender = new SpidermanRunnable(s -> s.getGender() == Gender.WOMAN);
            SpidermanRunnable spidermanRunnableFilteredByReleaseDate = new SpidermanRunnable(s -> s.getReleaseDate().isAfter(LocalDate.of(2000, 1, 1)));
            SpidermanRunnable spidermanRunnableFilteredByHeight = new SpidermanRunnable(s -> s.getHeight() > 2);

            Thread threadGender = new Thread(spidermanRunnableFilteredByGender);
            Thread threadReleaseDate = new Thread(spidermanRunnableFilteredByReleaseDate);
            Thread threadHeight = new Thread(spidermanRunnableFilteredByHeight);

            threads.add(threadGender);
            threads.add(threadReleaseDate);
            threads.add(threadHeight);

            long startTime = System.currentTimeMillis();

            threads.forEach(Thread::start);

            for (Thread thread : threads) {
                try {
                    thread.join();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }

            long endTime = System.currentTimeMillis();
            executionTimes.add(endTime - startTime);

            System.out.println("\nSpidermen filtered by Gender");
            spidermanRunnableFilteredByGender.getSpidermanList().stream().limit(5).forEach(System.out::println);

            System.out.println("\nSpidermen filtered by Release Date");
            spidermanRunnableFilteredByReleaseDate.getSpidermanList().stream().limit(5).forEach(System.out::println);

            System.out.println("\nSpidermen filtered by Height");
            spidermanRunnableFilteredByHeight.getSpidermanList().stream().limit(5).forEach(System.out::println);

            threads.clear();
        }

        double averageTime = executionTimes.stream().mapToLong(Long::longValue).average().orElse(0);
        System.out.printf("\n3 threads verzamelen elk 1000 spidermen (gemiddelde uit %d runs): %.2f ms", TESTCOUNT, averageTime);

    }
}
