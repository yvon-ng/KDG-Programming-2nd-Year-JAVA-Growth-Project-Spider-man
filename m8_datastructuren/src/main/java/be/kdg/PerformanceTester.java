package be.kdg;

import be.kdg.kollections.lists.ArrayList;
import be.kdg.kollections.Kollections;
import be.kdg.kollections.lists.LinkedList;
import be.kdg.kollections.lists.List;
import be.kdg.kollections.maps.HashMap;
import be.kdg.kollections.maps.ListMap;
import be.kdg.kollections.maps.Map;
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


    public static void testSelectionSort() {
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

    public static void compareListMapToHasMap(int size) {
        Map<Spiderman, String> hashMap = fillMap(size, true);   //true voor hashmap and false voor listmap
        Map<Spiderman, String> listMap = fillMap(size, false);    //TODO check implementation eventueel vraag mnr over sprint beschrijving

        long timebefore = System.nanoTime();
        for (int i = 0; i < size; i++) {
            String spidermanHashMap = hashMap.get(SpidermanFactory.newFilledSpiderman("Von" + i, "gagamboy", 1.78, 2135, Gender.MAN, LocalDate.of(1995,7, 13))); //TODO ->>>
        }
        long timeafter = System.nanoTime();
        long duration = timeafter - timebefore;
        System.out.printf("Hashmap: n = %d, equalscount = %d, nanosec = %d\n", size, Spiderman.equalsCounter, duration);
        Spiderman.equalsCounter = 0;

        timebefore = System.nanoTime();
        for (int i = 0; i < size; i++) {
            String spidermanListMap = listMap.get(SpidermanFactory.newFilledSpiderman("Von" + i, "gagamboy", 1.78, 2135, Gender.MAN, LocalDate.of(1995,7, 13))); //TODO ->>>
        }
        timeafter = System.nanoTime();
        duration = timeafter - timebefore;
        System.out.printf("Listmap: n = %d, equalscount = %d, nanosec = %d\n", size, Spiderman.equalsCounter, duration);
    }

    private static Map<Spiderman, String> fillMap(int size, boolean whatKindOfMap) {
        Map<Spiderman, String> map;

        if (whatKindOfMap) {
            map = new HashMap<>(size);
        } else {
            map = new ListMap<>();     //TODO check ofdat je size moet initialeren
        }

        for (int i = 0; i < size; i++) {
            Spiderman spiderman = SpidermanFactory.newFilledSpiderman("Von" + i, "Spiderman", 1.73, 61651, Gender.MAN, LocalDate.of(1994, 12, 4));
            map.put(spiderman, "Ik ben de waarde " + spiderman.getRealName());
        }
        return map;
    }
}
