package be.kdg;

import be.kdg.data.Data;
import be.kdg.model.Gender;
import be.kdg.model.Spiderman;
import be.kdg.model.Spidermen;
import be.kdg.util.SpidermanFunctions;

import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Demo_4 {
    public static void main(String[] args) {
        Spidermen spidermen = new Spidermen();
        Data.fillData();

        //add all spidermen(Data) to the list
        for (int i = 0; i < Data.getData().size(); i++) {
            spidermen.add(Data.getData().get(i));
        }

        //print list
        System.out.println("Spidermen DataList:");
        for (Spiderman s: spidermen.getSpidermen()) {
            System.out.println(s);
        }

        //de 3 sorterings
        System.out.println();
        System.out.println("Spidermen sorted on Earth");
        for (Spiderman s: spidermen.sortedBy(Spiderman::getEarth)) {
            System.out.println(s); //print list
        }

        System.out.println();
        System.out.println("Spidermen sorted on Height");
        for (Spiderman s: spidermen.sortedBy(Spiderman::getHeight)) {
            System.out.println(s); //print list
        }

        System.out.println();
        System.out.println("Spidermen sorted on Release Date");
        for (Spiderman s: spidermen.sortedBy(Spiderman::getReleaseDate)) {
            System.out.println(s); //print list
        }

        System.out.println();
        System.out.println("Alle mannelijke Spider-man die geen 'Peter Parker' noemen en uit een wereld komen die meer dan 100 genummerd is:");
        List<Spiderman> spidermanList = SpidermanFunctions.filteredList(Data.getData(), spiderman -> spiderman.getEarth() > 100);
        spidermanList = SpidermanFunctions.filteredList(spidermanList, spiderman -> !spiderman.getRealName().equals("Peter Parker"));
        spidermanList = SpidermanFunctions.filteredList(spidermanList, spiderman -> spiderman.getGender() == Gender.MAN);
        for (Spiderman spiderman : spidermanList) {
            System.out.println(spiderman);
        }

        System.out.printf("\nAverage Spider-man Height: %.2fm\n",
                SpidermanFunctions.average (Data.getData(), Spiderman::getHeight));

        System.out.printf("\nAverage Spider-man Earth: Earth-%.0f\n", //is een double maar afgerond naar eenheden
                SpidermanFunctions.average (Data.getData(), Spiderman::getEarth));

        System.out.printf("\nAantal Spiderman die voor de jaar 2000 werden onstaan: %d\n",
                SpidermanFunctions.countIf(Data.getData(), spiderman -> spiderman.getReleaseDate().isBefore(LocalDate.of(2000, 1, 1))));

        System.out.printf("\nAantal Vrouwelijke Spiderman: %d\n",
                SpidermanFunctions.countIf(Data.getData(), spiderman -> spiderman.getGender() == Gender.WOMAN));


        /*
          STREAMS
         */

        System.out.printf("\nAantal Spider-man die in of na de jaar 2000 werd onstaan: %d\n", Data.getData().stream().filter(spiderman -> spiderman.getReleaseDate().isAfter(LocalDate.of(2000, 1, 1))).count());
        System.out.println("\nSpider-men gesorteerd op alias en dan op naam\n");
        Data.getData().stream().sorted(Comparator.comparing(Spiderman::getAlias).thenComparing(Spiderman::getRealName)).forEach(System.out::println);
        System.out.printf("RealNames omgezet naar hoofdletters de dubbels verwijderd, gesorteerd in aflopende volgorde en omgezet in één string, gescheiden door komma's. \n%s", Data.getData().stream().map(spiderman -> spiderman.getRealName().toUpperCase()).distinct().sorted((realName1, Realname2) -> Realname2.compareTo(realName1)).collect(Collectors.joining(", ")));
        System.out.println("Een willekeurig spideman met height onder de 1m70 \n");
        Data.getData().stream().filter(spiderman -> spiderman.getHeight() < 1.70).findAny().ifPresent(spiderman -> System.out.println(spiderman.getRealName() + " : " + spiderman.getHeight()));
        //TODO: 1.5 kampioen

    }
}
