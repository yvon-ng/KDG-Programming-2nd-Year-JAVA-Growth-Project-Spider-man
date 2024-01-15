package be.kdg;

import be.kdg.kollections.lists.ArrayList;
import be.kdg.kollections.Kollections;
import be.kdg.kollections.lists.LinkedList;
import be.kdg.kollections.lists.List;
import be.kdg.kollections.maps.HashMap;
import be.kdg.kollections.maps.ListMap;
import be.kdg.kollections.maps.Map;
import be.kdg.kollections.sets.ArraySet;
import be.kdg.kollections.sets.TreeSet;
import be.kdg.model.Gender;
import be.kdg.model.Spiderman;
import be.kdg.model.SpidermanFactory;

import java.time.LocalDate;


public class PerformanceTester {

    public static List<Spiderman> randomList(int n) {
        //List<Spiderman> myList = new ArrayList<>();  //Maak een instantie van je eigen ArrayList
        List<Spiderman> myList = new LinkedList<>(); //Test implementatie uit door in de methode de ArrayList te vervangen door een LinkedList

        // vul die in een lus met n random basisobjecten
        for (int i = 0; i < n; i++) {
            myList.add(SpidermanFactory.newRandomSpiderman());
        }
        return myList;
    }

    public static void compareArrayListAndLinkedList(int n) {
        // Measure performance for adding at the beginning
        long startTime = System.currentTimeMillis();

        //Create an array list and add n random spidermen to it
        List<Spiderman> arrayList = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            arrayList.add(0, SpidermanFactory.newRandomSpiderman());
        }

        // Measure performance for adding at the end
        long endTime = System.currentTimeMillis();
        System.out.println("Adding " + n + " to ArrayList: " + (endTime - startTime) + " ms");

        startTime = System.currentTimeMillis(); //overwrite first variable with new beginning time

        //Create a linked list and add n random spidermen to it
        List<Spiderman> linkedList = new LinkedList<>();
        for (int i = 0; i < n; i++) {
            linkedList.add(0, SpidermanFactory.newRandomSpiderman());
        }

        endTime = System.currentTimeMillis(); //overwrite first variable with new end time
        System.out.println("Adding " + n + " to LinkedList: " + (endTime - startTime) + " ms");

        // Measure performance for getting from the end for the arraylist
        startTime = System.currentTimeMillis(); //overwrite first variable with new beginning time
        for (int i = 0; i < n; i++) {
            arrayList.get(arrayList.size() - 1);
        }
        endTime = System.currentTimeMillis(); //overwrite first variable with new end time
        System.out.println("Gettting " + n + " from ArrayList: " + (endTime - startTime) + " ms");

        // Measure performance for getting from the end for the linkedList
        startTime = System.currentTimeMillis(); //overwrite first variable with new beginning time
        for (int i = 0; i < n; i++) {
            linkedList.get(linkedList.size() - 1);
        }
        endTime = System.currentTimeMillis(); //overwrite first variable with new end time
        System.out.println("Gettting " + n + " from LinkedList: " + (endTime - startTime) + " ms");
    }


    public static void testSelectionSort() {
        //reset counters
        Spiderman.compareCounter = 0;
        Spiderman.equalsCounter = 0;

        for (int n = 1000; n < 20000; n += 1000) {
            List<Spiderman> spidermanList = randomList(n);
            Kollections.selectionSort(spidermanList);
            System.out.println(n + ";" + Spiderman.compareCounter);
        }
    }

    public static void testMergeSort() {
        //reset counters
        Spiderman.compareCounter = 0;
        Spiderman.equalsCounter = 0;

        for (int n = 1000; n < 20000; n += 1000) {
            List<Spiderman> spidermanList = randomList(n);
            Kollections.mergeSort(spidermanList);
            System.out.println(n + ";" + Spiderman.compareCounter);
        }
    }

    public static void compareListMapToHashMap(int size) {
        //fill maps with spiderman objects
        Map<Spiderman, String> hashMap = fillMap(size, true);   //(2de paramater) true voor hashmap and false voor listmap
        Map<Spiderman, String> listMap = fillMap(size, false);

        //reset counters
        Spiderman.compareCounter = 0;
        Spiderman.equalsCounter = 0;

        //meassure hasmap gets
        long timebefore = System.nanoTime();
        //Het identificerend attribuut (zie 5.7) van je basisobject is een vaste string met als suffix een teller (realname) (Von1)
        for (int i = 0; i < size; i++) {
            String spidermanHashMap = hashMap.get(SpidermanFactory.newFilledSpiderman("Von" + i, "gagamboy", 1.78, 2135, Gender.MAN, LocalDate.of(1995,7, 13)));
        }
        long timeafter = System.nanoTime();
        long duration = timeafter - timebefore;
        System.out.printf("Hashmap: n = %d, equalscount = %d, nanosec = %d\n", size, Spiderman.equalsCounter, duration);

        //reset counters
        Spiderman.equalsCounter = 0;

        //meassure listmap gets
        timebefore = System.nanoTime();
        for (int i = 0; i < size; i++) {
            String spidermanListMap = listMap.get(SpidermanFactory.newFilledSpiderman("Von" + i, "gagamboy", 1.78, 2135, Gender.MAN, LocalDate.of(1995,7, 13)));
        }
        timeafter = System.nanoTime();
        duration = timeafter - timebefore;
        System.out.printf("Listmap: n = %d, equalscount = %d, nanosec = %d\n", size, Spiderman.equalsCounter, duration);
    }

    private static Map<Spiderman, String> fillMap(int size, boolean whatKindOfMap) {
        Map<Spiderman, String> map;

        //wile je een hashmap of een listmap opvullen?
        if (whatKindOfMap) {
            map = new HashMap<>(size);
        } else {
            map = new ListMap<>();
        }

        for (int i = 0; i < size; i++) {
            //Gebruik het basisobject als Key en geef een tekst mee als Value.  In ons voorbeeld is dat "Ik ben de waarde Von1".
            Spiderman spiderman = SpidermanFactory.newFilledSpiderman("Von" + i, "Spiderman", 1.73, 61651, Gender.MAN, LocalDate.of(1994, 12, 4));
            map.put(spiderman, "Ik ben de waarde " + spiderman.getRealName());
        }
        return map;
    }

    public static void compareArraySetToTreeSet(int n){
        ArraySet<Spiderman> spidermanArraySet = new ArraySet<>();
        TreeSet<Spiderman> spidermanTreeSet = new TreeSet<>();

        //reset counters
        Spiderman.compareCounter = 0;
        Spiderman.equalsCounter = 0;

        //Gebruik de factory om 1000 random basisobjecten in de map toe te voegen.
        long startTime = System.nanoTime();
        for (int i = 0; i < n; i++) {
            spidermanArraySet.add(SpidermanFactory.newRandomSpiderman());
        }
        long endTime = System.nanoTime();
        System.out.printf("ArraySet, n = %d: equalscount: %d", n, Spiderman.equalsCounter);
        System.out.printf("\nArraySet, n = %d: comparecount: %d", n, Spiderman.compareCounter);
        System.out.printf("\nArraySet, n = %d: nanosec: %d", n, endTime - startTime);

        startTime = System.nanoTime(); //overwrite startTime variable

        //reset counters
        Spiderman.compareCounter = 0;
        Spiderman.equalsCounter = 0;

        //Gebruik de factory om 1000 random basisobjecten in de map toe te voegen.
        for (int i = 0; i < n; i++) {
            spidermanTreeSet.add(SpidermanFactory.newRandomSpiderman());
        }
        endTime = System.nanoTime();
        System.out.printf("\nTreeSet, n = %d: equalscount: %d", n, Spiderman.equalsCounter);
        System.out.printf("\nTreeSet, n = %d: comparecount: %d", n, Spiderman.compareCounter);
        System.out.printf("\nTreeSet, n = %d: nanosec: %d", n, endTime - startTime);
    }
}
