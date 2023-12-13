package be.kdg;

import be.kdg.kollections.lists.ArrayList;
import be.kdg.kollections.Kollections;
import be.kdg.kollections.lists.LinkedList;
import be.kdg.kollections.lists.List;
import be.kdg.model.Gender;
import be.kdg.model.Spiderman;
import be.kdg.model.SpidermanFactory;

import java.time.LocalDate;
import java.time.Month;


public class PerformanceTester {

    public static List<Spiderman> randomList(int n) {
        List<Spiderman> myList = new LinkedList<>();
        for (int i = 0; i < n; i++) {
            myList.add(SpidermanFactory.newRandomSpiderman());
        }
        //TODO test spidermanlist
        Spiderman spiderman1 = SpidermanFactory.newFilledSpiderman("Peter B. Parker", "Spider-Man", 1.78d, 616, Gender.MAN, LocalDate.of(2018, Month.DECEMBER, 14));
        Spiderman spiderman2 = SpidermanFactory.newFilledSpiderman("Gwendolyn Maxine Stacy", "Spider-Gwen", 1.64d, 65, Gender.WOMAN, LocalDate.of(2014, Month.SEPTEMBER, 17));
        Spiderman spiderman3 = SpidermanFactory.newFilledSpiderman("Cindy Moon", "Silk", 1.70d, 616, Gender.WOMAN, LocalDate.of(2014, Month.APRIL, 18));
        Spiderman spiderman4 = SpidermanFactory.newFilledSpiderman("Peter Parker", "Spider-Noir", 1.78d, 90214, Gender.MAN, LocalDate.of(2008, Month.DECEMBER, 17));
        Spiderman spiderman5 = SpidermanFactory.newFilledSpiderman("Ben Reilly", "Scarlet Spider", 1.78d, 94, Gender.MAN, LocalDate.of(1975, Month.OCTOBER, 1));

        be.kdg.kollections.lists.List<Spiderman> filledSpidermanList = new be.kdg.kollections.lists.LinkedList<>();
        filledSpidermanList.add(spiderman1);
        filledSpidermanList.add(spiderman2);
        filledSpidermanList.add(spiderman3);
        filledSpidermanList.add(spiderman4);
        filledSpidermanList.add(spiderman5);
        return myList;
    }

    public static void compareArrayListAndLinkedList(int n) {
        // Measure performance for adding at the beginning
        long startTime = System.currentTimeMillis();
        List<Spiderman> arrayList = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            arrayList.add(0, SpidermanFactory.newRandomSpiderman());
        }
        long endTime = System.currentTimeMillis();
        System.out.println("Adding " + n + " to ArrayList: " + (endTime - startTime) + " ms");

        startTime = System.currentTimeMillis();
        List<Spiderman> linkedList = new LinkedList<>();
        for (int i = 0; i < n; i++) {
            linkedList.add(0, SpidermanFactory.newRandomSpiderman());
        }
        endTime = System.currentTimeMillis();
        System.out.println("Adding " + n + " to LinkedList: " + (endTime - startTime) + " ms");

        // Measure performance for getting from the end
        startTime = System.currentTimeMillis();
        for (int i = 0; i < n; i++) {
            arrayList.get(arrayList.size() - 1);
        }
        endTime = System.currentTimeMillis();
        System.out.println("Gettting " + n + " from ArrayList: " + (endTime - startTime) + " ms");

        startTime = System.currentTimeMillis();
        for (int i = 0; i < n; i++) {
            linkedList.get(linkedList.size() - 1);
        }
        endTime = System.currentTimeMillis();
        System.out.println("Gettting " + n + " from LinkedList: " + (endTime - startTime) + " ms");
    }


    public static void  testSelectionSort() {
        for (int n = 1000; n < 20000; n += 1000) {
            List<Spiderman> spidermanList = randomList(n);
            Kollections.selectionSort(spidermanList);
            System.out.println(n + ";" + Spiderman.compareCounter);
        }
    }

    public static void testMergeSort() {
        for (int n = 1000; n < 20000; n += 1000) {
            List<Spiderman> spidermanList = randomList(n);
            Kollections.mergeSort(spidermanList);
            System.out.println(n + ";" + Spiderman.compareCounter);
        }
    }
}
