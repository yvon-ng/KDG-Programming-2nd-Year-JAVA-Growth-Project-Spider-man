package be.kdg;

import be.kdg.data.Data;
import be.kdg.model.Gender;
import be.kdg.model.Spiderman;
import be.kdg.model.Spidermen;
import be.kdg.util.SpidermanFunctions;

import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class Demo_4 {
    public static void main(String[] args) {
        Spidermen spidermen = new Spidermen();
        Data.fillData();

        //add all spidermen(Data) to the list
        Data.getData().stream().forEach(spidermen::add);

        //print list
        System.out.println("Spidermen DataList:");
        Data.getData().stream().forEach(System.out::println);

        //de 3 sorterings
        System.out.println();
        System.out.println("Spidermen sorted on Earth");
        Data.getData().stream().sorted(Comparator.comparing(Spiderman::getEarth)).forEach(System.out::println);

        System.out.println();
        System.out.println("Spidermen sorted on Height");
        Data.getData().stream().sorted(Comparator.comparing(Spiderman::getHeight)).forEach(System.out::println);

        System.out.println();
        System.out.println("Spidermen sorted on Release Date");
        Data.getData().stream().sorted(Comparator.comparing(Spiderman::getReleaseDate)).forEach(System.out::println);

        System.out.println();
        System.out.println("Alle mannelijke Spider-man die geen 'Peter Parker' noemen en uit een wereld komen die meer dan 100 genummerd is:");
        Data.getData().stream()
                .filter(spiderman -> spiderman.getEarth() > 100)
                .filter(spiderman -> !spiderman.getRealName().equals("Peter Parker"))
                .filter(spiderman -> spiderman.getGender() == Gender.MAN)
                .forEach(System.out::println);
//        List<Spiderman> spidermanList = SpidermanFunctions.filteredList(Data.getData(), spiderman -> spiderman.getEarth() > 100);
//        spidermanList = SpidermanFunctions.filteredList(spidermanList, spiderman -> !spiderman.getRealName().equals("Peter Parker"));
//        spidermanList = SpidermanFunctions.filteredList(spidermanList, spiderman -> spiderman.getGender() == Gender.MAN);
//        for (Spiderman spiderman : spidermanList) {
//            System.out.println(spiderman);
//        }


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
        System.out.printf("\nRealNames omgezet naar hoofdletters de dubbels verwijderd, gesorteerd in aflopende volgorde en omgezet in één string, gescheiden door komma's. \n%s\n", Data.getData().stream().map(spiderman -> spiderman.getRealName().toUpperCase()).distinct().sorted((realName1, Realname2) -> Realname2.compareTo(realName1)).collect(Collectors.joining(", ")));
        System.out.println("\nEen willekeurig spideman met height onder de 1m70");
        Data.getData().stream().filter(spiderman -> spiderman.getHeight() < 1.70).findAny().ifPresent(spiderman -> System.out.println(spiderman.getRealName() + ": " + spiderman.getHeight()));
        Optional<Spiderman> langsteSpiderman = Data.getData().stream().max(Comparator.comparing(Spiderman::getHeight));
        System.out.printf("\nDe kampioen in lengte: %s (%s)", langsteSpiderman.map(Spiderman::getRealName).orElse("Geen Kampioen gevonden."), langsteSpiderman.map(Spiderman::getHeight).orElse(null));
        Optional<Spiderman> langsteAliasSpiderman = Data.getData().stream().max(Comparator.comparingInt(spiderman -> spiderman.getAlias().length()));
        System.out.printf("\nDe kampioen in langste Alias: %s (%s)\n", langsteAliasSpiderman.map(Spiderman::getRealName).orElse("Geen Kampioen gevonden."), langsteAliasSpiderman.map(Spiderman::getAlias).orElse(null));
        System.out.printf("\nList met gesorteerde Aliasen die beginnen met 'Sp':\n%s\n",Data.getData().stream().map(Spiderman::getAlias).filter(alias -> alias.toUpperCase().startsWith("SP")).sorted().collect(Collectors.toList()));

        Map<Boolean, List<Spiderman>> partitionedSpidermen = Data.getData().stream()
                .sorted(Comparator.comparing(Spiderman::getReleaseDate))
                .collect(Collectors.partitioningBy(dictator -> dictator.getReleaseDate().getYear() < 2010));

        System.out.println("\nSublist met dictators geboren VOOR 2010: \n");
        partitionedSpidermen.get(true).forEach(System.out::println);

        System.out.println("\nSublist met dictators geboren NA 2010: \n");
        partitionedSpidermen.get(false).forEach(System.out::println);

        // Groepeer alle dictators per alias en sorteer de namen alfabetisch binnen elke categorie
        Map<String, List<String>> groupedSpidermen = Data.getData().stream()
                .collect(Collectors.groupingBy(Spiderman::getAlias,
                        Collectors.mapping(Spiderman::getRealName, Collectors.toList())));

        // Sorteer de categorieën alfabetisch
        List<Map.Entry<String, List<String>>> sortedCategories = groupedSpidermen.entrySet().stream()
                .sorted(Map.Entry.comparingByKey()).toList();

        System.out.println("\nAlle Spidermen gegroepeerd per Alias: \n");
        sortedCategories.forEach(categoryEntry -> {
            String categoryName = categoryEntry.getKey();
            List<String> names = categoryEntry.getValue();
            System.out.printf("%s : %s\n", categoryName, String.join(", ", names));
        });


    }
}
