package be.kdg;

import be.kdg.kollections.Kollections;
import be.kdg.model.Gender;
import be.kdg.model.Spiderman;
import be.kdg.model.SpidermanFactory;

import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Stream;

public class Demo_8 {
    public static void main(String[] args) {
        //De drie factory-methoden uittesten. Gebruik o.a.
        System.out.println("\nEmpty Spiderman:");
        Spiderman spidermanEmpty = SpidermanFactory.newEmptySpiderman();
        System.out.println(spidermanEmpty);

        System.out.println("\nFilled Spiderman:");
        Spiderman spidermanFilled = SpidermanFactory.newFilledSpiderman("Trishalyn","GagamGirl", 1.58, 40029081, Gender.WOMAN, LocalDate.of(2004,9,18));
        System.out.println(spidermanFilled);

        //Stream.generate als Supplier newRandomSpiderman om 30 willekeurige objecten te genereren, te sorteren en af te drukken.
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

        //tesing compareArrayListAndLinkedList method
        System.out.println("\ncompare Arraylist - LinkedList");
        PerformanceTester.compareArrayListAndLinkedList(20000);

        be.kdg.kollections.lists.List<Spiderman> spidermanrandomList = PerformanceTester.randomList(30);

        System.out.println("\nSpidermanRandomList (not sorted)");
        for (int i = 0; i < spidermanrandomList.size(); i++) {
            System.out.println(spidermanrandomList.get(i));
        }

        //Test selectionSort door een List van 30 random basisobjecten te sorteren en af te drukken
        System.out.println("\nselectionSorted");
        Kollections.selectionSort(spidermanrandomList);
//        Kollections.selectionSort(filledSpidermanList);
        for (int i = 0; i < spidermanrandomList.size(); i++) {
            System.out.println(spidermanrandomList.get(i));
        }

        //Test mergeSort door een List van 30 random basisobjecten te sorteren en af te drukken
        System.out.println("\nmergeSorted");
        Kollections.mergeSort(spidermanrandomList);
        for (int i = 0; i < spidermanrandomList.size(); i++) {
            System.out.println(spidermanrandomList.get(i));
        }

        System.out.println("\nTest SelectionSort met comparecounter");
//        PerformanceTester.testSelectionSort(); //uitgecomment om de rest van de code te testen (remove uncomment to test "testSelectionSort")

        System.out.println("\nTest MergeSort met comparecounter");
//        PerformanceTester.testMergeSort(); //uitgecomment om de rest van de code te testen (remove uncomment to test "testMergeSort")

        //Test QuickSort door een List van 30 random basisobjecten te sorteren en af te drukken
        System.out.println("\nQuickSorted");
        Kollections.quickSort(spidermanrandomList);
        for (int i = 0; i < spidermanrandomList.size(); i++) {
            System.out.println(spidermanrandomList.get(i));
        }

        //Test uit linearSearch en binarySearch op met een bestaand en onbestaand element.
        System.out.println("\nLinear And Binary Search");
        Spiderman spidermantobeFound = spidermanrandomList.get(5); //neem een spiderman dat in de lijst voorkomt (bv index 5)
        Spiderman spiderNotInList = SpidermanFactory.newRandomSpiderman(); //creëert een nieuwe spiderman zodat het zeker is dan het niet in de lijst voorkomt

        System.out.printf("Index of spiderman '%s' with alias '%s': %d\n",spidermantobeFound.getRealName(), spidermantobeFound.getAlias(),Kollections.lineairSearch(spidermanrandomList, spidermantobeFound));
        System.out.printf("Index of spiderman '%s' with alias '%s': %d\n",spidermantobeFound.getRealName(), spidermantobeFound.getAlias(),Kollections.binarySearch(spidermanrandomList, spidermantobeFound));
        System.out.printf("Index of spiderman '%s' with alias '%s': %d\n",spiderNotInList.getRealName(), spiderNotInList.getAlias(),Kollections.binarySearch(spidermanrandomList, spiderNotInList));
        System.out.printf("Index of spiderman '%s' with alias '%s': %d\n",spiderNotInList.getRealName(), spiderNotInList.getAlias(),Kollections.binarySearch(spidermanrandomList, spiderNotInList));

        System.out.println("\n----------------------------------------------------------------");
        System.out.println("\t\tGroeiproject 9");
        System.out.println("\n----------------------------------------------------------------");

        System.out.println("Test ListMap vs HashMap");
        PerformanceTester.compareListMapToHashMap(1000);

        System.out.println("\nTest ArraySet vs TreeSet");
        PerformanceTester.compareArraySetToTreeSet(1000);
    }
}
