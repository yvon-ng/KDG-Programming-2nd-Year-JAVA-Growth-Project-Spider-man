package be.kdg;

import be.kdg.kollections.Kollections;
import be.kdg.model.Gender;
import be.kdg.model.Spiderman;
import be.kdg.model.SpidermanFactory;

import java.time.LocalDate;
import java.time.Month;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Stream;

public class Demo_8 {
    public static void main(String[] args) {

        System.out.println("\nEmpty Spiderman:");
        Spiderman spidermanEmpty = SpidermanFactory.newEmptySpiderman();
        System.out.println(spidermanEmpty);

        System.out.println("\nFilled Spiderman:");
        Spiderman spidermanFilled = SpidermanFactory.newFilledSpiderman("Trishalyn","GagamGirl", 1.58, 40029081, Gender.WOMAN, LocalDate.of(2004,9,18));
        System.out.println(spidermanFilled);

        System.out.println("\n30 random spidermen gesorteerd op naam:");
        List<Spiderman> randomSpidermen = Stream.generate(SpidermanFactory::newRandomSpiderman)
                .limit(30).sorted(Comparator.comparing(Spiderman::getRealName)).toList();

        for (Spiderman rs : randomSpidermen) {
            System.out.println(rs);
        }

        System.out.println("\n5 Random Spidermen");
        be.kdg.kollections.lists.List<Spiderman> spidermanArrayList = PerformanceTester.randomList(5);

        for (int i = 0; i < spidermanArrayList.size(); i++) {
            System.out.println(spidermanArrayList.get(i));
        }

        System.out.println("\ncompare Arraylist - LinkedList");

        PerformanceTester.compareArrayListAndLinkedList(20000);

        be.kdg.kollections.lists.List<Spiderman> spidermanrandomList = PerformanceTester.randomList(30);

        System.out.println("\nSpidermanRandomList (not sorted)");
        for (int i = 0; i < spidermanrandomList.size(); i++) {
            System.out.println(spidermanrandomList.get(i));
        }


        System.out.println("\nselectionSorted");
        Kollections.selectionSort(spidermanrandomList);
//        Kollections.selectionSort(filledSpidermanList);
        for (int i = 0; i < spidermanrandomList.size(); i++) {
            System.out.println(spidermanrandomList.get(i));
        }

        System.out.println("\nmergeSorted");
        Kollections.mergeSort(spidermanrandomList);

        for (int i = 0; i < spidermanrandomList.size(); i++) {
            System.out.println(spidermanrandomList.get(i));
        }

        System.out.println("\nTest SelectionSort met comparecounter");

//        PerformanceTester.testSelectionSort();

        System.out.println("\nTest MergeSort met comparecounter");

//        PerformanceTester.testMergeSort();

        System.out.println("\nQuickSorted");

        Kollections.quickSort(spidermanrandomList);

        for (int i = 0; i < spidermanrandomList.size(); i++) {
            System.out.println(spidermanrandomList.get(i));
        }

        System.out.println("\nLinear And Binary Search");

        Spiderman spidermantobeFound = spidermanrandomList.get(5);
        Spiderman spiderNotInList = SpidermanFactory.newRandomSpiderman();

        System.out.printf("Index of spiderman '%s' with alias '%s': %d\n",spidermantobeFound.getRealName(), spidermantobeFound.getAlias(),Kollections.lineairSearch(spidermanrandomList, spidermantobeFound));
        System.out.printf("Index of spiderman '%s' with alias '%s': %d\n",spidermantobeFound.getRealName(), spidermantobeFound.getAlias(),Kollections.binarySearch(spidermanrandomList, spidermantobeFound));
        System.out.printf("Index of spiderman '%s' with alias '%s': %d\n",spiderNotInList.getRealName(), spiderNotInList.getAlias(),Kollections.binarySearch(spidermanrandomList, spiderNotInList));
        System.out.printf("Index of spiderman '%s' with alias '%s': %d\n",spiderNotInList.getRealName(), spiderNotInList.getAlias(),Kollections.binarySearch(spidermanrandomList, spiderNotInList));


        System.out.println("\n----------------------------------------------------------------");
        System.out.println("Groeiproject 9\n");

        PerformanceTester.compareListMapToHasMap(1000);

    }

}
